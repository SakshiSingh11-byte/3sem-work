class Q2 {
    static void third() throws Exception {
        throw new Exception("Error in third function");
    }

    static void second() throws Exception {
        third();
    }

    static void first() {
        try {
            second();
        } catch (Exception e) {
            System.out.println("Caught in first: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        first();
    }
}

class InsufficientFundsException extends Exception {
    InsufficientFundsException(String msg) {
        super(msg);
    }
}



