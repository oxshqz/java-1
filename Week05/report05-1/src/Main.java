//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner sc = new Scanner(System.in);

    System.out.print("정수 3개를 입력하세요 : ");
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();

    if (a < 0 || b < 0 || c < 0) {
        System.out.println("음수 포함");
    } else if (a > 0 && b > 0 && c > 0) {
        System.out.println("모두 양수");
    } else if (a == 0 && b == 0 && c == 0) {
        System.out.println("모두 0");
    } else {
        // 음수는 없지만 0과 양수가 섞인 경우
        System.out.println("0 포함 (음수 없음)");
    }

    sc.close();
}
