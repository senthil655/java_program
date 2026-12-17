class Inverse {
    public static void main(String[] args) {
        int a[][] = {
            {1, 2},
            {3, 4}
        };
        int d = a[0][0]*a[1][1] - a[0][1]*a[1][0];

        if(d != 0) {
            System.out.println("Inverse Matrix:");
            System.out.println(a[1][1]/(double)d + " " + -a[0][1]/(double)d);
            System.out.println(-a[1][0]/(double)d + " " + a[0][0]/(double)d);
        }
        else {
            System.out.println("Not Possible");
        }
    }
}
