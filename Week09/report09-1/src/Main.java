//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("초기 높이 X(m)를 입력하세요: ");
    double height = sc.nextDouble();
    double total = 0;

    for (int i = 1; i <= 10; i++) {
        System.out.printf("공의 %d번째 낙하 높이: %.4f m%n", i, height);
        total += height;              // 떨어진 거리
        height = height * 2 / 3;      // 튀어 오르는 높이
        if (i < 10) {
            total += height;          // 다시 튀어 오른 거리 (10번째엔 멈춤)
        }
    }
    System.out.printf("총 이동 거리: %.4f m%n", total);
    sc.close();
}

