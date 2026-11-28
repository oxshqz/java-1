//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    // ---------------------------------------------------
    // 1) Data 개념 없이 바로 출력
    // ---------------------------------------------------
    System.out.printf("*********************\n");
    System.out.printf("학교 : %s\n", "경복대학교");
    System.out.printf("이름 : %s\n", "홍 길동");
    System.out.printf("나이 : %d\n", 20);
    System.out.printf("성별 : %c\n", '남');
    System.out.printf("신장 : %,2f Cm\n", 170.6);
    System.out.printf("체중 : %,2f Kg\n", 65.4);
    System.out.printf("*********************\n\n");


    // ---------------------------------------------------
    // 2) 상수(final)를 이용하여 작성
    // ---------------------------------------------------
    final String SCHOOL = "경복대학교";
    final String NAME = "홍 길동";
    final int AGE = 20;
    final char GENDER = '남';
    final double HEIGHT = 170.6;
    final double WEIGHT = 65.4;

    System.out.printf("*********************\n");
    System.out.printf("학교 : %s\n", SCHOOL);
    System.out.printf("이름 : %s\n", NAME);
    System.out.printf("나이 : %d\n", AGE);
    System.out.printf("성별 : %c\n", GENDER);
    System.out.printf("신장 : %,2f Cm\n", HEIGHT);
    System.out.printf("체중 : %,2f Kg\n", WEIGHT);
    System.out.printf("*********************\n\n");


    // ---------------------------------------------------
    // 3) 변수에 Data를 저장하여 작성
    //    (신장, 체중을 float로 하려면 숫자 뒤에 f를 붙임)
    // ---------------------------------------------------
    String school;
    String name;
    int age;
    char gender;
    float height;
    float weight;

    school = "경복대학교";
    name = "홍 길동";
    age = 20;
    gender = '남';
    height = 170.6f;
    weight = 65.4f;

    System.out.printf("*********************\n");
    System.out.printf("학교 : %s\n", school);
    System.out.printf("이름 : %s\n", name);
    System.out.printf("나이 : %d\n", age);
    System.out.printf("성별 : %c\n", gender);
    System.out.printf("신장 : %,2f Cm\n", height);
    System.out.printf("체중 : %,2f Kg\n", weight);
    System.out.printf("*********************\n\n");


    // ---------------------------------------------------
    // 4) 외부(Keyboard)에서 Data를 입력받아 작성
    // ---------------------------------------------------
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
}