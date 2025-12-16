package com.klu.ucdc.interpreter;
import java.util.HashMap;
import java.util.*;
public class DimensionInterpreter {

    private HashMap<String, String> dimMap = new HashMap<>();

    public DimensionInterpreter() {

        // Basic dimensions
        dimMap.put("m", "length");
        dimMap.put("cm", "length");
        dimMap.put("km", "length");

        dimMap.put("kg", "mass");
        dimMap.put("g", "mass");

        dimMap.put("s", "time");
    }

    // ----------------------------------------
    // INTERPRETER PATTERN (super simple)
    // ----------------------------------------
    public String interpret(String expression) {

        expression = expression.replace(" ", "");

        Stack<String> stack = new Stack<>();

        // Split by operators
        String[] tokens = expression.split("(?=[*/])|(?<=[*/])");

        for (String t : tokens) {

            if (t.equals("*") || t.equals("/")) {
                stack.push(t);
            } else {
                if (!dimMap.containsKey(t))
                    return "Unknown unit: " + t;

                stack.push(dimMap.get(t));
            }
        }

        // Now check consistency
        String base = stack.get(0);

        for (int i = 2; i < stack.size(); i += 2) {

            String next = stack.get(i);

            if (!base.equals(next)) {
                return "NOT CONSISTENT → " + base + " vs " + next;
            }
        }

        return "VALID (" + base + ")";
    }
}