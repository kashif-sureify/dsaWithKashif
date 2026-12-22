package pattern;

public class pattern {
    public static void main(String[] args) {
        // print_pattern1(5);
        // print_pattern2(5);
        // print_pattern3(5);
        // print_pattern4(5);
        // print_pattern5(5);
        // print_pattern6(5);
        // print_pattern7(5);
        // print_pattern8(5);
        // print_pattern9(5);
        // print_pattern10(5);
        // print_pattern11(5);
        // print_pattern11_1(5);
        // print_pattern12(5);
        // print_pattern13(5);
        // print_pattern14(5);
        // print_pattern15(5);
        // print_pattern16(5);
        // print_pattern17(5);
        print_pattern18(5);









    }

    public static void print_pattern1(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void print_pattern2(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.err.print("*  ");

            }
            System.out.println();

        }
    }

    public static void print_pattern3(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.err.print(j + 1 + "  ");

            }
            System.out.println();

        }
    }

    public static void print_pattern4(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.err.print(i + 1 + "  ");

            }
            System.out.println();

        }
    }

    public static void print_pattern5(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.err.print("*  ");

            }
            System.out.println();

        }
    }

    public static void print_pattern6(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.err.print(j + 1 + "  ");

            }
            System.out.println();

        }
    }

    public static void print_pattern7(int n) {
        for (int row = 0; row < n; row++) {
            for (int space = 0; space < n - row - 1; space++) {
                System.err.print("  ");
            }

            for (int star = 0; star < (2 * row + 1); star++) {
                System.out.print("* ");

            }
            System.out.println();

        }
    }

    public static void print_pattern8(int n) {
        for (int row = n; row > 0; row--) {
            for (int space = 0; space < n - row; space++) {
                System.err.print("  ");
            }

            for (int star = 0; star < (2 * row - 1); star++) {
                System.out.print("* ");

            }
            System.out.println();

        }
    }

    public static void print_pattern9(int n) {
        for (int row = 0; row < n; row++) {
            for (int space = 0; space < n - row - 1; space++) {
                System.err.print("  ");
            }

            for (int star = 0; star < (2 * row + 1); star++) {
                System.out.print("* ");

            }
            System.out.println();

        }
        for (int row = n; row > 0; row--) {
            for (int space = 0; space < n - row; space++) {
                System.err.print("  ");
            }

            for (int star = 0; star < (2 * row - 1); star++) {
                System.out.print("* ");

            }
            System.out.println();

        }
    }

    public static void print_pattern10(int n) {
        for (int i = 1; i < 2 * n; i++) {
            int star = i <= n ? i : 2 * n - i;

            for (int j = 1; j <= star; j++) {
                System.out.print("* ");

            }

            System.out.println();

        }
    }

    public static void print_pattern11(int n) {
        for (int i = 1; i <= n; i++) {
            boolean isEvenRow = i%2 == 0;
            for (int j = 1; j <=i; j++) {
                System.out.print(isEvenRow? "0 ": "1 ");
                isEvenRow= isEvenRow? false: true;
            }
            System.out.println();
            
        }
    }

    public static void print_pattern11_1(int n) {
        for (int i = 1; i <= n; i++) {
            int start = i%2==0 ? 0 : 1;
            for (int j = 1; j <=i; j++) {
                System.out.print(start+ " ");
                start = 1 - start;
            }
            System.out.println();  
        }
    }

    public static void print_pattern12(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j+" ");   
            }

            for (int space = 1; space <=(2 * (n-i)); space++) {
                System.out.print("  ");
            }

            for (int j = i; j >= 1; j--) {
                System.out.print(j+" ");
                
            }

            System.out.println();
            
        }
    }

    public static void print_pattern13(int n) {
        int counter = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(counter++ + " ");
                
            }
            System.out.println();
            
        }
    }

    public static void print_pattern14(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                char letter = (char) (65 + j);

                System.out.print(letter + " ");
                
            }
            System.out.println();
            
        }
    }

    public static void print_pattern15(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i; j++) {
                char letter = (char) (65 + j);

                System.out.print(letter + " ");
                
            }
            System.out.println();
            
        }
    }

    public static void print_pattern16(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                char letter = (char) (64 + i);

                System.out.print(letter + " ");
                
            }
            System.out.println();
            
        }
    }

    public static void print_pattern17(int n) {
        for (int row = 1; row <= n; row++) {
            // Space
            for (int space = 1; space <= n-row; space++) {
                System.out.print("  ");
            }

            for (int cc = 1; cc <= row ; cc++) {
                char letter = (char) (64+cc);
                System.out.print(letter+" ");
            }

            for (int cc = row-1; cc >= 1; cc--) {
                char letter = (char) (64+cc);
                System.out.print(letter+" ");
            }

            System.out.println();
            
        }
    }

    public static void print_pattern18(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = n-i; j <= n ; j++) {
                char letter = (char) (64+j);
                System.out.print(letter+" ");
                
            }
            System.out.println();
            
        }
    }

    

}
