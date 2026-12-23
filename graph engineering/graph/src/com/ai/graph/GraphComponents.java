package com.ai.graph;

import java.util.Optional;

class GraphState {
    private final String query;
    private final Optional<String> route;
    private final Optional<String> draft;
    private final boolean verified;

    public GraphState(String query, Optional<String> route, Optional<String> draft, boolean verified) {
        this.query = query;
        this.route = route;
        this.draft = draft;
        this.verified = verified;
    }

    public String query() { return query; }
    public Optional<String> route() { return route; }
    public Optional<String> draft() { return draft; }
    public boolean verified() { return verified; }

    public GraphState withRoute(String newRoute) { 
        return new GraphState(this.query, Optional.of(newRoute), this.draft, this.verified); 
    }
    public GraphState withDraft(String newDraft) { 
        return new GraphState(this.query, this.route, Optional.of(newDraft), this.verified); 
    }
    public GraphState withVerified(boolean isVerified) { 
        return new GraphState(this.query, this.route, this.draft, isVerified); 
    }

    @Override
    public String toString() {
        return "GraphState [query=" + query + ", route=" + (route.isPresent() ? route.get() : "None") 
                + ", draft=" + (draft.isPresent() ? draft.get() : "None") + ", verified=" + verified + "]";
    }
}

class MockLLM {
    public static String classify(String query) {
        return query.toLowerCase().contains("urgent") ? "a" : "b";
    }
    
    public static String handleA(String query) { 
        return "[Specialist A - Critical Path] Handled high-priority request: " + query; 
    }
    
    public static String handleB(String query) { 
        return "[Specialist B - Standard Path] Handled general request: " + query; 
    }
    
    public static boolean check(String draft) { 
        return draft != null && !draft.isEmpty(); 
    }
}


public class GraphComponents {

    public GraphState routerNode(GraphState state) {
        String targetRoute = MockLLM.classify(state.query());
        return state.withRoute(targetRoute);
    }

    public GraphState specialistANode(GraphState state) {
        String payload = MockLLM.handleA(state.query());
        return state.withDraft(payload);
    }

    public GraphState specialistBNode(GraphState state) {
        String payload = MockLLM.handleB(state.query());
        return state.withDraft(payload);
    }

    public GraphState verifierNode(GraphState state) {
        String currentDraft = state.draft().orElse("");
        boolean isValid = MockLLM.check(currentDraft);
        return state.withVerified(isValid);
    }
}
