package dsa;

public class Pattern {
    public static void main(String args[]) {
        int n = 5;
        pattern1(n);
        pattern2(n);
        pattern3(n);
        pattern4(n);
        pattern5(n);
        pattern6(n);
        pattern7(n);
    }

    static void pattern1(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern2(int n) {
        System.out.println("PATTERN 2");
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern3(int n) {
        System.out.println("PATTERN 3");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern4(int n) {
        System.out.println("PATTERN 4");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    static void pattern5(int n) {
        System.out.println("\nPATTERN 5");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern6(int n) {
        System.out.println("PATTERN 6");
        for (int i = 0; i < n; i++) {
            int c = 0;
            for (int j = 1; j <= n; j++) {
                if (j < n - i)
                    System.out.print(" ");
                else {
                    if (c % 2 == 0)
                        System.out.print("*");
                    else
                        System.out.print(" ");
                    c++;
                }
            }
            for (int j = 1; j <= i; j++) {
                if (c % 2 == 0)
                    System.out.print("*");
                else
                    System.out.print(" ");
                c++;
            }
            System.out.println();
        }
        for (int i = 1; i < n ; i++) {
            int c = 0;
            for (int j = 1; j <= n; j++) {
                if (j <=i)
                    System.out.print(" ");
                else {
                    if (c % 2 == 0)
                        System.out.print("*");
                    else
                        System.out.print(" ");
                    c++;
                }
            }
            for (int j = i; j < n; j++) {
                if (c % 2 == 0)
                    System.out.print("*");
                else
                    System.out.print(" ");
                c++;
            }
            System.out.println();
        }
    }
    static void pattern7(int n) {
        System.out.println("PATTERN 6");
        for(int i=1;i<8;i++){
            for(int j=1;j<8;j++){
                if(i==1||j==1||i==7||j==7)
                    System.out.print("4 ");
                else if(i==2||j==2||i==6||j==6)
                    System.out.print("3 ");
                else if(i==3||j==3||i==5||j==5)
                    System.out.print("2 ");
                else
                    System.out.print("1 ");
            }
            System.out.println();
        }
    }
}
