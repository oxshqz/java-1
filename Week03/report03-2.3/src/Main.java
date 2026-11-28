//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner keyboard = new Scanner(System.in);
    String schoolIn;
    String nameIn;
    int ageIn;
    char genderIn;
    double heightIn;
    double weightIn;

    System.out.print("학교 입력 : ");
    schoolIn = keyboard.next();

    System.out.print("이름 입력 : ");
    nameIn = keyboard.next();

    System.out.print("나이 입력 : ");
    ageIn = keyboard.nextInt();

    System.out.print("성별 입력(한 글자) : ");
    genderIn = keyboard.next().charAt(0);

    System.out.print("신장 입력(Cm) : ");
    heightIn = keyboard.nextDouble();

    System.out.print("체중 입력(Kg) : ");
    weightIn = keyboard.nextDouble();

    System.out.printf("*********************\n");
    System.out.printf("학교 : %s\n", schoolIn);
    System.out.printf("이름 : %s\n", nameIn);
    System.out.printf("나이 : %d\n", ageIn);
    System.out.printf("성별 : %c\n", genderIn);
    System.out.printf("신장 : %,2f Cm\n", heightIn);
    System.out.printf("체중 : %,2f Kg\n", weightIn);
    System.out.printf("*********************\n");
}
