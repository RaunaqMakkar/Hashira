import java.math.BigInteger;
import java.util.*;

public class ShamirSecretSharing {
    
    public static void main(String[] args) {
        // Test case 1: Hardcoded data for immediate execution
        System.out.println("=== Test Case 1 ===");
        List<Point> testCase1Points = Arrays.asList(
            new Point(1, convertToDecimal("4", 10)),      // (1, 4)
            new Point(2, convertToDecimal("111", 2)),     // (2, 7)
            new Point(3, convertToDecimal("12", 10)),     // (3, 12)
            new Point(6, convertToDecimal("213", 4))      // (6, 39)
        );
        int k1 = 3;
        BigInteger secret1 = findSecret(testCase1Points, k1);
        System.out.println("Test Case 1 Secret: " + secret1);
        
        // Test case 2: Hardcoded data for immediate execution
        System.out.println("\n=== Test Case 2 ===");
        List<Point> testCase2Points = Arrays.asList(
            new Point(1, convertToDecimal("13444211440455345511", 6)),
            new Point(2, convertToDecimal("aed7015a346d635", 15)),
            new Point(3, convertToDecimal("6aeeb69631c227c", 15)),
            new Point(4, convertToDecimal("e1b5e05623d881f", 16)),
            new Point(5, convertToDecimal("316034514573652620673", 8)),
            new Point(6, convertToDecimal("2122212201122002221120200210011020220200", 3)),
            new Point(7, convertToDecimal("20120221122211000100210021102001201112121", 3)),
            new Point(8, convertToDecimal("20220554335330240002224253", 6)),
            new Point(9, convertToDecimal("45153788322a1255483", 12)),
            new Point(10, convertToDecimal("1101613130313526312514143", 7))
        );
        int k2 = 7;
        BigInteger secret2 = findSecret(testCase2Points, k2);
        System.out.println("Test Case 2 Secret: " + secret2);
    }
    
    public static BigInteger findSecret(List<Point> allPoints, int k) {
        // Sort points by x value for consistency
        allPoints.sort(Comparator.comparingInt(p -> p.x));
        
        // Use first k points for interpolation
        List<Point> selectedPoints = allPoints.subList(0, k);
        
        System.out.println("Using points: " + selectedPoints);
        
        // Calculate secret using Lagrange interpolation at x = 0
        return lagrangeInterpolation(selectedPoints, 0);
    }
    
    private static BigInteger convertToDecimal(String value, int base) {
        BigInteger result = BigInteger.ZERO;
        BigInteger baseValue = BigInteger.valueOf(base);
        
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            int digit;
            
            if (Character.isDigit(c)) {
                digit = c - '0';
            } else {
                // For bases > 10, handle a-z or A-Z
                digit = Character.toLowerCase(c) - 'a' + 10;
            }
            
            if (digit >= base) {
                throw new IllegalArgumentException("Invalid digit '" + c + "' for base " + base);
            }
            
            result = result.multiply(baseValue).add(BigInteger.valueOf(digit));
        }
        
        return result;
    }
    
    private static BigInteger lagrangeInterpolation(List<Point> points, int x) {
        BigInteger result = BigInteger.ZERO;
        int n = points.size();
        
        for (int i = 0; i < n; i++) {
            BigInteger term = points.get(i).y;
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;
            
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    numerator = numerator.multiply(BigInteger.valueOf(x - points.get(j).x));
                    denominator = denominator.multiply(BigInteger.valueOf(points.get(i).x - points.get(j).x));
                }
            }
            
            // Calculate term * numerator / denominator
            term = term.multiply(numerator).divide(denominator);
            result = result.add(term);
        }
        
        return result;
    }
    
    static class Point {
        int x;
        BigInteger y;
        
        Point(int x, BigInteger y) {
            this.x = x;
            this.y = y;
        }
        
        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }
}