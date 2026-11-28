//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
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
}
