//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner keyboard = new Scanner(System.in);
    final double TAX_RATE = 0.1;    // 세율 10%
    final double PROFIT = 0.3;      // 이익율 30%
    int cost;
    double price, salesTax, buyTax, payTax;

    System.out.println("**** 납부 세액 계산 ****");
    System.out.print("\t\t매입원가 : ");
    cost = keyboard.nextInt();

    price = cost * (1 + PROFIT);        // 정가
    salesTax = price * TAX_RATE;        // 매출 세액
    buyTax = cost * TAX_RATE;           // 매입 세액
    payTax = salesTax - buyTax;         // 납부 세액

    System.out.printf("\t\t정가 : %,.0f원\n", price);
    System.out.printf("\t\t매출 세액 : %,.0f원\n", salesTax);
    System.out.printf("\t\t매입 세액 : %,.0f원\n", buyTax);
    System.out.printf("\t\t납부 세액 : %,.0f원\n", payTax);
}