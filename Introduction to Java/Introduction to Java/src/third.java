import java.util.Scanner;

class QuarterlySales {

    private int numOfSales;
    private int [] revenues;
    private int quarterNo;

    public QuarterlySales(int numOfSales, int[] revenues, int quarterNo) {
        this.numOfSales = numOfSales;
        this.revenues = revenues;
        this.quarterNo = quarterNo;
    }
    @Override
    public String toString() {
        return "" + total();
    }
    public int total () {
        int sum  = 0;
        for (int i = 0; i < numOfSales; i++) {
            sum += revenues[i];
        }
        return sum;
    }
}

class SalesPerson {

    private String name;
    private QuarterlySales [] quarters;

    public SalesPerson(String name, QuarterlySales[] quarters) {
        this.name = name;
        this.quarters = quarters;
    }
    @Override
    public String toString() {
        return name + "   " + quarters[0].total() + "   " + quarters[1].total() + "   " +  quarters[2].total() + "   " +  quarters[3].total() + "   " +  getTotal();
    }
    public int getTotal () {
        int total = 0;
        for (int i = 0; i < 4; i++)
        {
            total += quarters[i].total();
        }
        return total;
    }
    public String getName () {
        return name;
    }
}



public class third {

    public static SalesPerson salesChampion(SalesPerson [] arr) {
        int max = 0;
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getTotal() > max) {
                max = arr[i].getTotal();
                index = i;
            }
        }
        return arr[index];
    }
    public static void table(SalesPerson [] arr)
    {
        System.out.println("SP   1   2   3   4   Total");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].toString());
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int n;
        Scanner input = new Scanner(System.in);
        n = input.nextInt();
        SalesPerson [] arr = new SalesPerson[n];
        input.nextLine();
        for (int i = 0; i < n; i++) {
            String name = input.nextLine();
            QuarterlySales[] quarters = new QuarterlySales[4];

            for (int q = 0; q < 4; q++) {
                int numOfSales = Integer.parseInt(input.nextLine());
                int[] revenues = new int[numOfSales];
                for (int j = 0; j < numOfSales; j++) {
                    revenues[j] = input.nextInt();
                }
                input.nextLine();
                quarters[q] = new QuarterlySales(numOfSales, revenues, q + 1);
            }
            arr[i] = new SalesPerson(name, quarters);
        }

        table(arr);
        System.out.println("SALES CHAMPION: " + salesChampion(arr).getName());

    }
}