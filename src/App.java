public class App {
    public static void main(String[] args) throws Exception {
        for (int i = 1; i <= 10; i++) {
            int longitud = (int) (Math.random() * 40 + 1);
            int carcter = (int) (Math.random() * 6 + 1);
            switch (carcter) {
                case 1:
                    for (int j = 1; j < longitud; j++) {
                        System.out.print("@");
                    }
                    break;
                case 2:
                    for (int j = 1; j < longitud; j++) {
                        System.out.print("-");
                    }
                    break;
                case 3:
                    for (int j = 1; j < longitud; j++) {
                        System.out.print("=");
                    }
                    break;
                case 4:
                    for (int j = 1; j < longitud; j++) {
                        System.out.print(".");
                    }
                    break;
                case 5:
                    for (int j = 1; j < longitud; j++) {
                        System.out.print("|");
                    }
                    break;
                case 6:
                    for (int j = 1; j < longitud; j++) {
                        System.out.print("@");
                    }
                    break;
            }
            System.out.println();
        }
    }
}
