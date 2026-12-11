public class MultipleInheritanceDemo {
    interface Backend {
        void connectServer();
    }

    static class Frontend {
        public void responsive(String name) {
            System.out.println(name + " can also be used as frontend.");
        }
    }

    static class Language extends Frontend implements Backend {
        String language = "Java";

        @Override
        public void connectServer() {
            System.out.println(language + " can be used as backend language.");
        }
    }

    public static void main(String[] args) {
        Language java = new Language();
        java.connectServer();
        java.responsive(java.language);
    }
}
