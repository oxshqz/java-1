//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.

void main() {
    Scanner keyboard = new Scanner(System.in);
    int attend, report;
    boolean cheating, exam;

    System.out.println("**** 온라인 시험 응시 자격 검사 ****");
    System.out.print("\t\t출석률(%) : ");
    attend = keyboard.nextInt();
    System.out.print("\t\t과제 제출율(%) : ");
    report = keyboard.nextInt();
    System.out.print("\t\t부정행위 기록 (있음 = Y, 없음 = N) : ");
    cheating = (keyboard.next().charAt(0) == 'Y');

    exam = attend >= 80 && report >= 70 && !cheating;

    System.out.printf("\t\t온라인 시험 응시 가능 : %b\n", exam);
}