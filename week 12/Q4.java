class Q4 {
    static void check(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age is below 18");
        }
        System.out.println("Age is valid");
    }

    public static void main(String[] args) {
        try {
            check(20);
            check(15);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}