package com.ai.graph;

import java.util.Optional;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
    	GraphComponents graphEngine = new GraphComponents();
        Scanner scanner = new Scanner(System.in);
        
        GraphState currentState = null;
        boolean exit = false;

        while (!exit) {
            System.out.println("ENGINE OPERATIONS ");
            System.out.println("1. Create Query & Initialize State Context");
            System.out.println("2. Run Router Node (Determine System Path)");
            System.out.println("3. Run Edge Split Routing (Execute Specialist Node)");
            System.out.println("4. Run Evaluation Node (Verify Output State)");
            System.out.println("5. Inspect Active State Memory Log");
            System.out.println("6. Run Complete Pipeline Automatically");
            System.out.println("7. Terminate Graph Engine");
            System.out.print("Enter a choices : ");
            
            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); 
            } else {
                System.out.println("[STS Warning] Invalid structural value. Enter an integer.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1: {
                    System.out.print("\nEnter context string prompt (Include 'urgent' to trigger Route A): ");
                    String userQuery = scanner.nextLine();
                    currentState = new GraphState(userQuery, Optional.empty(), Optional.empty(), false);
                    System.out.println("[Log] Graph state initialized with baseline memory vector.");
                    break;
                }
                
                case 2: {
                    if (currentState == null) {
                        System.out.println("[Error] Graph state empty. Run Option 1.");
                        break;
                    }
                    currentState = graphEngine.routerNode(currentState);
                    System.out.println("[Node Router Action] Destination Key Set -> " + currentState.route().orElse("NULL").toUpperCase());
                    break;
                }
                
                case 3: {
                    if (currentState == null || !currentState.route().isPresent()) {
                        System.out.println("[Error] State routing matrix is missing evaluation metadata. Run Option 2.");
                        break;
                    }
                    String path = currentState.route().get();
                    
                    
                    switch (path) {
                        case "a":
                            currentState = graphEngine.specialistANode(currentState);
                            break;
                        case "b":
                            currentState = graphEngine.specialistBNode(currentState);
                            break;
                        default:
                            throw new IllegalStateException("Faulty edge topology tracking: " + path);
                    }
                    System.out.println("[Node Specialist Action] Worker node task execution succeeded.");
                    break; 
                }
                
                case 4: {
                    if (currentState == null || !currentState.draft().isPresent()) {
                        System.out.println("[Error] Verification target data missing. Run Option 3.");
                        break;
                    }
                    currentState = graphEngine.verifierNode(currentState);
                    System.out.println("[Node Verifier Action] Analysis pass status: " + currentState.verified());
                    break;
                }
                
                case 5: {
                    if (currentState == null) {
                        System.out.println("[System Summary] No active running topology context in heap space.");
                        break;
                    }
                    System.out.println("Payload Input Query : " + currentState.query());
                    System.out.println("Edge Routing Value  : " + currentState.route().orElse("UNRESOLVED"));
                    System.out.println("Node Output String  : " + currentState.draft().orElse("EMPTY"));
                    System.out.println("System Pass Flag    : " + currentState.verified());
                    break; 
                }
                
                case 6: {
                    System.out.print("\nEnter automated target prompt: ");
                    String autoQuery = scanner.nextLine();
                    
                    GraphState pipelineState = new GraphState(autoQuery, Optional.empty(), Optional.empty(), false);
                    pipelineState = graphEngine.routerNode(pipelineState);
                    
                    String routeKey = pipelineState.route().orElse("b");
                    pipelineState = routeKey.equals("a") ? graphEngine.specialistANode(pipelineState) : graphEngine.specialistBNode(pipelineState);
                    pipelineState = graphEngine.verifierNode(pipelineState);
                    
                    System.out.println("END-TO-END EXECUTION COMPLETE");
                    System.out.println("Route Path Selected : " + routeKey.toUpperCase());
                    System.out.println("Generation Payload  : " + pipelineState.draft().orElse("None"));
                    System.out.println("Verification Status : " + pipelineState.verified());
                    break; 
                }
                
                case 7: {
                    exit = true;
                    System.out.println("[System Process] Halting STS execution loop console hook.");
                    break; 
                }
                
                default: 
                    System.out.println("[STS Warning] Index option out of functional bounds.");
                    break;
            }
        }
        scanner.close();
    }
}
