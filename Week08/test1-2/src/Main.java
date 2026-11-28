//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner keyboard = new Scanner(System.in);
    int age, salary;
    boolean debt, result;

    System.out.println("**** 나이, 연봉, 빚 조건 검사 ****");
    System.out.print("\t\t나이 : ");
    age = keyboard.nextInt();
    System.out.print("\t\t연봉(만원) : ");
    salary = keyboard.nextInt();
    System.out.print("\t\t빚 (있음 = Y, 없음 = N) : ");
    debt = (keyboard.next().charAt(0) == 'Y');

    result = age >= 25 && age < 40 && salary >= 5000 && debt;

    System.out.printf("\t\t조건 만족 : %b\n", result);
}
