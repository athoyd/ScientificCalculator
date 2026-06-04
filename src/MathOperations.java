import java.util.Stack;
import java.util.regex.Pattern;

public class MathOperations {

      // Unified Expression Evaluator
    public static String evaluateExpression(String expression) throws Exception {
        if (isBasicCalculation(expression)) {
            return calculateBasicExpression(expression);
        } else if (isAdvancedCalculation(expression)) {
            return String.valueOf(evaluateAdvanced(expression));
        } else if (isPermutationCombination(expression)) {
            return String.valueOf(evaluatePermutationCombination(expression));
        } else if (isNumberConversion(expression)) {
            return String.valueOf(evaluateNumberConversion(expression));
        } else if (isVectorOperation(expression)) {
            return evaluateVectorOperation(expression);
        } else {
        throw new IllegalArgumentException("Unsupported expression type: " + expression);
        }
    }

        // Evaluate Number Conversions
    private static String evaluateNumberConversion(String expression) {
        try {
            // Extract the conversion type from the expression
            String conversionType = extractConversionType(expression);
    
            // Extract the number to be converted
            String[] parts = expression.split(conversionType);
            if (parts.length == 0 || parts[0].trim().isEmpty()) {
                throw new IllegalArgumentException("Missing number for number conversion: " + expression);
            }
            String inputNumber = parts[0].trim();
    
            // Perform the specific conversion
            switch (conversionType.trim()) {
                case "Binary to Decimal":
                    return String.valueOf(binaryToDecimal(inputNumber));
                case "Decimal to Binary":
                    return decimalToBinary(Integer.parseInt(inputNumber));
                case "Decimal to Hexadecimal":
                    return decimalToHexadecimal(Integer.parseInt(inputNumber));
                case "Binary to Hexadecimal":
                    return decimalToHexadecimal(binaryToDecimal(inputNumber));
                default:
                    throw new UnsupportedOperationException("Unsupported number conversion: " + conversionType);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid input for number conversion: " + expression);
        }
    }
    
    // Helper method to extract the conversion type from the expression
    private static String extractConversionType(String expression) {
        Pattern pattern = Pattern.compile("(Binary to Decimal|Decimal to Binary|Decimal to Hexadecimal|Binary to Hexadecimal)");
        java.util.regex.Matcher matcher = pattern.matcher(expression);
        if (matcher.find()) {
            return matcher.group(0);
        } else {
            throw new IllegalArgumentException("No valid conversion type found in: " + expression);
        }
    }
    
    // Conversion Methods
    public static int binaryToDecimal(String binary) {
        return Integer.parseInt(binary, 2);
    }
    
    public static String decimalToBinary(int decimal) {
        return Integer.toBinaryString(decimal);
    }
    
    public static String decimalToHexadecimal(int decimal) {
        return Integer.toHexString(decimal).toUpperCase();
    }
    
    // Placeholder methods for other operations to ensure completeness
      // --- Expression Type Checkers ---
    private static boolean isBasicCalculation(String expression) {
        return Pattern.matches("^[\\d\\+\\-\\*/\\^\\(\\)\\.]+$", expression.trim());
    }

    // Enhanced detection for advanced calculations
    private static boolean isAdvancedCalculation(String expression) {
        // Match a dvanced operators: sin, cos, tan, log, √, ^, π
        return Pattern.matches(".(sin|cos|tan|log|√|\\^|π).", expression.trim());
    }

    private static boolean isPermutationCombination(String expression) {
        return Pattern.matches(".[PC].", expression.trim());
    }

    // Check if the expression matches a number conversion operation
    private static boolean isNumberConversion(String expression) {
        return Pattern.matches(".(Binary to Decimal|Decimal to Binary|Decimal to Hexadecimal|Binary to Hexadecimal).", expression.trim());
    }

    private static boolean isVectorOperation(String expression) {
        // Match valid vector operations
        return Pattern.matches(".(Vector Addition|Vector Subtraction|Dot Product|Cross Product|Magnitude).", expression.trim());
    }

     // --- Basic Arithmetic ---
    public static String calculateBasicExpression(String expression) {
        try {
            double result = evaluateArithmeticExpression(expression);
            return String.valueOf(result);
        } catch (Exception e) {
            return "Error: Invalid Expression";
        }
    }

    private static double evaluateArithmeticExpression(String expression) {
        String postfix = infixToPostfix(expression);
        return evaluatePostfix(postfix);
    }

    private static String infixToPostfix(String expression) {
        StringBuilder postfix = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        char[] tokens = expression.toCharArray();

        for (char token : tokens) {
            if (Character.isDigit(token) || token == '.') {
                postfix.append(token);
            } else if (token == '(') {
                stack.push(token);
            } else if (token == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(' ').append(stack.pop());
                }
                stack.pop();
            } else if (isOperator(token)) {
                postfix.append(' ');
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(token)) {
                    postfix.append(stack.pop()).append(' ');
                }
                stack.push(token);
            }
        }

        while (!stack.isEmpty()) {
            postfix.append(' ').append(stack.pop());
        }

        return postfix.toString();
    }

    private static double evaluatePostfix(String postfix) {
        Stack<Double> stack = new Stack<>();
        String[] tokens = postfix.trim().split("\\s+");

        for (String token : tokens) {
            if (isNumber(token)) {
                stack.push(Double.parseDouble(token));
            } else {
                double b = stack.pop();
                double a = stack.pop();
                stack.push(applyOperator(a, b, token.charAt(0)));
            }
        }

        return stack.pop();
    }

    private static double applyOperator(double a, double b, char operator) {
        switch (operator) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': if (b == 0) throw new ArithmeticException("Division by zero"); return a / b;
            case '^': return Math.pow(a, b);
            default: throw new UnsupportedOperationException("Unknown operator: " + operator);
        }
    }

    private static boolean isOperator(char token) {
        return token == '+' || token == '-' || token == '*' || token == '/' || token == '^';
    }

    private static boolean isNumber(String token) {
        try {
            Double.parseDouble(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static int precedence(char operator) {
        switch (operator) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 3;
            default: return -1;
        }
    }

    // --- Advanced Functions ---
    // --- Update evaluateAdvanced method ---
    private static double evaluateAdvanced(String expression) {
    try {
        if (expression.trim().equals("π")) {
            return Math.PI; // Return the constant π
        }if (expression.contains("arcsin")) {
            return arcsin(extractNumber(expression, "arcsin"));
        }
        if (expression.contains("arccos")) {
            return arccos(extractNumber(expression, "arccos"));
        }
        if (expression.contains("arctan")) {
            return arctan(extractNumber(expression, "arctan"));
        }
        if (expression.contains("sin")) {
            return sine(extractNumber(expression, "sin"));
        }
        if (expression.contains("cos")) {
            return cosine(extractNumber(expression, "cos"));
        }
        if (expression.contains("tan")) {
            return tangent(extractNumber(expression, "tan"));
        }
        if (expression.contains("log")) {
            return logBase10(extractNumber(expression, "log"));
        }
        if (expression.contains("√")) {
            return squareRoot(extractNumber(expression, "√"));
        }
        if (expression.contains("^")) {
            return powerOperation(expression); // Evaluate power
        }
        throw new UnsupportedOperationException("Unsupported advanced operation in: " + expression);
    } catch (Exception e) {
        throw new IllegalArgumentException("Error in advanced calculation: " + e.getMessage());
    }
}


    // --- Trigonometric and logarithmic functions ---
    public static double sine(double angle) { return Math.sin(Math.toRadians(angle)); }
    public static double cosine(double angle) { return Math.cos(Math.toRadians(angle)); }
    public static double tangent(double angle) { return Math.tan(Math.toRadians(angle)); }
    public static double logBase10(double number) { return Math.log10(number); }
    public static double squareRoot(double number) {
        if (number < 0) throw new ArithmeticException("Square root of negative number");
        return Math.sqrt(number);
    }
    // --- Inverse Trigonometric Functions ---
    // --- Add methods for inverse trigonometric functions ---
    public static double arcsin(double value) {
        if (value < -1 || value > 1) {
            throw new IllegalArgumentException("Invalid input for arcsin: value must be in range [-1, 1]");
        }
        return Math.toDegrees(Math.asin(value));
    }
    
    public static double arccos(double value) {
        if (value < -1 || value > 1) {
            throw new IllegalArgumentException("Invalid input for arccos: value must be in range [-1, 1]");
        }
        return Math.toDegrees(Math.acos(value));
    }
    
    public static double arctan(double value) {
        return Math.toDegrees(Math.atan(value));
    }
    
    // --- Power Operation ---
    private static double powerOperation(String expression) {
        // Split the expression into base and exponent
        String[] parts = expression.split("\\^");
        if (parts.length != 2) throw new IllegalArgumentException("Invalid power operation: " + expression);
        double base = Double.parseDouble(parts[0].trim());
        double exponent = Double.parseDouble(parts[1].trim());
        return Math.pow(base, exponent);
    }
    
    // --- Extract numbers ---
    private static double extractNumber(String expression, String operation) {
    try {
        // Remove the function name and parentheses
        String numberPart = expression.replace(operation, "").replace("(", "").replace(")", "").trim();
        return Double.parseDouble(numberPart);
    } catch (Exception e) {
        throw new IllegalArgumentException("Invalid number format in: " + expression);
    }
}

 
    // --- Permutations and Combinations ---
    private static double evaluatePermutationCombination(String expression) {
        String[] parts = expression.split("[PC]");
        int n = Integer.parseInt(parts[0].trim());
        int r = Integer.parseInt(parts[1].trim());
        return expression.contains("P") ? nPr(n, r) : nCr(n, r);
    }

    public static double nPr(int n, int r) { return factorial(n) / factorial(n - r); }
    public static double nCr(int n, int r) { return factorial(n) / (factorial(r) * factorial(n - r)); }

    private static double factorial(int num) {
        double result = 1;
        for (int i = 1; i <= num; i++) result *= i;
        return result;
    }

      // --- Vector Operations ---
    private static String evaluateVectorOperation(String expression) {
        try {
            // Match supported vector operations
            String operation = extractVectorOperation(expression);

            // Handle Magnitude separately as it operates on a single vector
            if (operation.equals("Magnitude")) {
                double[] vector = parseVector(expression.replace("Magnitude", "").trim());
                return String.valueOf(magnitude(vector));
            }

            // Split the expression into two vectors for other operations
            String[] parts = expression.split(operation);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid vector input. Must provide two vectors.");
            }

            double[] vector1 = parseVector(parts[0].trim());
            double[] vector2 = parseVector(parts[1].trim());

            // Evaluate based on operation
            switch (operation) {
                case "Vector Addition":
                    return formatVector(addVectors(vector1, vector2));
                case "Vector Subtraction":
                    return formatVector(subtractVectors(vector1, vector2));
                default:
                    throw new UnsupportedOperationException("Unsupported vector operation");
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Error in vector operation: " + e.getMessage());
        }
    }

    private static String extractVectorOperation(String expression) {
        // Match vector operation keywords excluding Dot Product and Cross Product
        Pattern pattern = Pattern.compile("(Vector Addition|Vector Subtraction|Magnitude)");
        java.util.regex.Matcher matcher = pattern.matcher(expression);
        if (matcher.find()) {
            return matcher.group(0);
        } else {
            throw new IllegalArgumentException("No valid vector operation found in: " + expression);
        }
    }


    // Vector addition
    public static double[] addVectors(double[] v1, double[] v2) {
        return new double[]{v1[0] + v2[0], v1[1] + v2[1], v1[2] + v2[2]};
    }

    // Vector subtraction
    public static double[] subtractVectors(double[] v1, double[] v2) {
        return new double[]{v1[0] - v2[0], v1[1] - v2[1], v1[2] - v2[2]};
    }

    // Magnitude
    public static double magnitude(double[] vector) {
        return Math.sqrt(vector[0] * vector[0] + vector[1] * vector[1] + vector[2] * vector[2]);
    }

    // Helper to format vector as a string
    private static String formatVector(double[] vector) {
        return String.format("[%f, %f, %f]", vector[0], vector[1], vector[2]);
    }

    // Parse a vector from a comma-separated string
    private static double[] parseVector(String vector) {
        String[] components = vector.split(",");
        if (components.length != 3) throw new IllegalArgumentException("Vector must have exactly three components");
        return new double[]{
                Double.parseDouble(components[0].trim()),
                Double.parseDouble(components[1].trim()),
                Double.parseDouble(components[2].trim())
        };
    }


    // --- Helper Methods ---
    private static String extractText(String expression, String operation) {
        return expression.replace(operation, "").trim();
    }

}