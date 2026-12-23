package com.ai.graph;

import java.util.Optional;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        GraphComponents graphEngine = new GraphComponents();
        Scanner scanner = new Scanner(System.in);
        
        GraphState currentState = null;
        boolean exit = false;

        System.out.println("=================================================");
        System.out.println("   STS AI ORCHESTRATION ENVIRONMENT ACTIVE       ");
        System.out.println("=================================================");

        while (!exit) {
            System.out.println("\n--- ENGINE OPERATIONS ---");
            System.out.println("1. Create Query & Initialize State Context");
            System.out.println("2. Run Router Node (Determine System Path)");
            System.out.println("3. Run Edge Split Routing (Execute Specialist Node)");
            System.out.println("4. Run Evaluation Node (Verify Output State)");
            System.out.println("5. Inspect Active State Memory Log");
            System.out.println("6. Run Complete Pipeline Automatically");
            System.out.println("7. Terminate Graph Engine");
            System.out.print("Select Menu Command (1-7): ");
            
            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume remaining buffer newline
            } else {
                System.out.println("[STS Warning] Invalid structural value. Enter an integer.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("\nEnter context string prompt (Include 'urgent' to trigger Route A): ");
                    String userQuery = scanner.nextLine();
                    currentState = new GraphState(userQuery, Optional.empty(), Optional.empty(), false);
                    System.out.println("[Log] Graph state initialized with baseline memory vector.");
                }
                
                case 2 -> {
                    if (currentState == null) {
                        System.out.println("[Error] Graph state empty. Run Option 1.");
                        break;
                    }
                    currentState = graphEngine.routerNode(currentState);
                    System.out.println("[Node Router Action] Destination Key Set -> " + currentState.route().orElse("NULL").toUpperCase());
                }
                
                case 3 -> {
                    if (currentState == null || currentState.route().isEmpty()) {
                        System.out.println("[Error] State routing matrix is missing evaluation metadata. Run Option 2.");
                        break;
                    }
                    String path = currentState.route().get();
                    currentState = switch (path) {
                        case "a" -> graphEngine.specialistANode(currentState);
                        case "b" -> graphEngine.specialistBNode(currentState);
                        default  -> throw new IllegalStateException("Faulty edge topology tracking: " + path);
                    };
                    System.out.println("[Node Specialist Action] Worker node task execution succeeded.");
                }
                
                case 4 -> {
                    if (currentState == null || currentState.draft().isEmpty()) {
                        System.out.println("[Error] Verification target data missing. Run Option 3.");
                        break;
                    }
                    currentState = graphEngine.verifierNode(currentState);
                    System.out.println("[Node Verifier Action] Analysis pass status: " + currentState.verified());
                }
                
                case 5 -> {
                    if (currentState == null) {
                        System.out.println("[System Summary] No active running topology context in heap space.");
                        break;
                    }
                    System.out.println("\n----- RAW STATE METRICS MAP -----");
                    System.out.println("Payload Input Query : " + currentState.query());
                    System.out.println("Edge Routing Value  : " + currentState.route().orElse("UNRESOLVED"));
                    System.out.println("Node Output String  : " + currentState.draft().orElse("EMPTY"));
                    System.out.println("System Pass Flag    : " + currentState.verified());
                    System.out.println("---------------------------------");
                }
                
                case 6 -> {
                    System.out.print("\nEnter automated target prompt: ");
                    String autoQuery = scanner.nextLine();
                    
                    // Automated linear thread tracking execution path
                    GraphState pipelineState = new GraphState(autoQuery, Optional.empty(), Optional.empty(), false);
                    pipelineState = graphEngine.routerNode(pipelineState);
                    
                    String routeKey = pipelineState.route().orElse("b");
                    pipelineState = routeKey.equals("a") ? graphEngine.specialistANode(pipelineState) : graphEngine.specialistBNode(pipelineState);
                    pipelineState = graphEngine.verifierNode(pipelineState);
                    
                    System.out.println("\n----- END-TO-END EXECUTION COMPLETE -----");
                    System.out.println("Route Path Selected : " + routeKey.toUpperCase());
                    System.out.println("Generation Payload  : " + pipelineState.draft().orElse("None"));
                    System.out.println("Verification Status : " + pipelineState.verified());
                }
                
                case 7 -> {
                    exit = true;
                    System.out.println("[System Process] Halting STS execution loop console hook.");
                }
                
                default -> System.out.println("[STS Warning] Index option out of functional bounds.");
            }
        }
        scanner.close();
    }
}
