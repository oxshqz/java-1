//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner keyboard = new Scanner(System.in);
    int expense, saving, food;
    double engel;
    String grade;

    System.out.println("**** 엥겔 지수 계산 ****");
    System.out.print("\t\t지출액 : ");
    expense = keyboard.nextInt();
    System.out.print("\t\t저축액 : ");
    saving = keyboard.nextInt();

    food = expense - saving;                    // 식 생활비
    engel = (double) food / expense * 100;      // 엥겔 지수

    grade = ((int) engel <= 30) ? "상류층" : ((int) engel <= 50) ? "중산층" : "하류층";

    System.out.printf("\t\t식 생활비 : %,d원\n", food);
    System.out.printf("\t\t엥겔 지수 : %.2f\n", engel);
    System.out.printf("\t\t판정 : %s\n", grade);
}
