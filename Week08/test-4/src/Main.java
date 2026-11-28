//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner keyboard = new Scanner(System.in);
    int a, b, c;

    System.out.print("첫 번째 변 a : ");
    a = keyboard.nextInt();
    System.out.print("두 번째 변 b : ");
    b = keyboard.nextInt();
    System.out.print("세 번째 변 c : ");
    c = keyboard.nextInt();

    // 삼각형 성립 조건
    boolean isTriangle = (a + b > c) && (a + c > b) && (b + c > a);

    // 삼각형 종류
    boolean equilateral = (a == b) && (b == c);
    boolean isosceles = (a == b) || (b == c) || (a == c);
    boolean right = !equilateral && ((a * a + b * b == c * c)
            || (a * a + c * c == b * b) || (b * b + c * c == a * a));

    String kind = equilateral ? "정 삼각형" : isosceles ? "이등변 삼각형" : "일반 삼각형";
    kind = kind + (right ? " (직각 삼각형)" : "");

    double s = (a + b + c) / 2.0;
    double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

    String result = isTriangle
            ? "삼각형이 성립합니다.\n"
            + "삼각형의 종류 : " + kind + "\n"
            + String.format("삼각형의 면적 : %.2f ㎠", area)
            : "삼각형 아님";

    System.out.println(result);
}
