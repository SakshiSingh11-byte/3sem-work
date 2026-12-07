class Q1 {
    public static void main(String[] args) {
        for (int i = 3; i >= 0; i--) {
            try {
                System.out.println(10 / i);
            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero");
            }
        }
    }
}

