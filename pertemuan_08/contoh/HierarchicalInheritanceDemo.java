public class HierarchicalInheritanceDemo {
    static class PBO {
        public void printPbo() {
            System.out.println("Class PBO");
        }
    }

    static class ControlStatement extends PBO {
        public void printControlStatement() {
            System.out.println("Class ControlStatement");
        }
    }

    static class Encapsulation extends PBO {
        public void printEncapsulation() {
            System.out.println("Class Encapsulation");
        }
    }

    static class Inheritance extends PBO {
        public void printInheritance() {
            System.out.println("Class Inheritance");
        }
    }

    public static void main(String[] args) {
        ControlStatement objControl = new ControlStatement();
        objControl.printPbo();
        objControl.printControlStatement();

        Encapsulation objEncapsulation = new Encapsulation();
        objEncapsulation.printPbo();
        objEncapsulation.printEncapsulation();

        Inheritance objInheritance = new Inheritance();
        objInheritance.printPbo();
        objInheritance.printInheritance();
    }
}
