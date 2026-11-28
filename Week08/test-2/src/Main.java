//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner keyboard = new Scanner(System.in);
    int age, fee;
    String type;

    System.out.println("**** 시내 버스 요금 계산 ****");
    System.out.print("\t\t나이 : ");
    age = keyboard.nextInt();

    fee = (age < 7) ? 0 : (age <= 18) ? 1000 : (age <= 64) ? 1500 : 0;
    type = (age < 7) ? "어린이" : (age <= 18) ? "청소년" : (age <= 64) ? "성인" : "경로 우대";

    System.out.printf("\t\t구분 : %s\n", type);
    System.out.printf("\t\t요금 : %,d원\n", fee);
}
