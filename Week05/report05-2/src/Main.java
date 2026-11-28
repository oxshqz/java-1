//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner sc = new Scanner(System.in);

    System.out.print("당신의 JAVA 점수 입력 : ");
    int score = sc.nextInt();

    if (score < 0 || score > 100) {
        System.out.println("점수는 0 ~ 100 사이로 입력하세요.");
    } else {
        String grade;

        if (score < 60) {
            grade = "F";
        } else {
            // 5점 단위로 나눈 몫 (100점은 19로 맞춰 95~100을 A+로 처리)
            int q = Math.min(score / 5, 19);

            // 'A'의 ASCII 코드(65)에 0~3을 더하면 A, B, C, D
            char letter = (char) ('A' + (19 - q) / 2);

            // 몫이 홀수면 '+', 짝수면 '0'
            String sign = (q % 2 == 1) ? "+" : "0";

            grade = letter + sign;
        }

        System.out.println("입력 점수 : " + score);
        System.out.println("학점 : " + grade);
    }

    sc.close();
}