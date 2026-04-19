public class PowerDC {
    int power (int x, int n) {
        if (n == 0) {
            return 1;
        } else if (n % 2 == 0) {
            int r;
            r = power(x,(n / 2));
            return r*r;
        } else {
            int r;
            r = power(x,(n / 2));
            return r*r*x;
        }
    }
    public static void main(String[] args) {
        PowerDC p = new PowerDC();

        System.out.println (p.power (2,10));
    }
}