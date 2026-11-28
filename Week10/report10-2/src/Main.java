//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main(String[] args) {
    java.util.Scanner keyboard = new java.util.Scanner(System.in);
    String[] name = new String[10];
    float[] weight = new float[10];
    String s_temp;
    float f_temp;
    float total = 0;
    float avg;
    float rate;
    int count = 0;
    int i = 0;

    while (i < name.length) {
        System.out.printf("%d번째 학생 이름 : ", i + 1);
        name[i] = keyboard.next();
        System.out.printf("%s님의 몸무게(소수점 1자리) : ", name[i]);
        weight[i] = keyboard.nextFloat();
        if (weight[i] >= 30.0f && weight[i] <= 120.0f)
            i++;
        else
            System.out.println("ERROR : 30.0 ~ 120.0Kg 사이의 값 입력");
    }

    for (float data : weight)
        total += data;
    avg = total / weight.length;

    for (i = 0; i < weight.length; i++) {
        if (weight[i] >= avg)
            count++;
    }
    rate = (float) count / weight.length * 100;

    for (i = 0; i < weight.length - 1; i++) {
        for (int j = i + 1; j < weight.length; j++) {
            if (weight[i] < weight[j]) {
                f_temp = weight[j];
                weight[j] = weight[i];
                weight[i] = f_temp;

                s_temp = name[j];
                name[j] = name[i];
                name[i] = s_temp;
            }
        }
    }

    System.out.println("=============================");
    System.out.printf("평균 몸무게 : %.1fKg%n", avg);
    System.out.printf("평균 이상자 비율 : %.1f%% (%d명)%n", rate, count);
    System.out.println("[몸무게 상위 2명]");
    System.out.printf(" 1. %s : %.1fKg%n", name[0], weight[0]);
    System.out.printf(" 2. %s : %.1fKg%n", name[1], weight[1]);
    System.out.println("[몸무게 하위 2명]");
    System.out.printf(" 1. %s : %.1fKg%n", name[9], weight[9]);
    System.out.printf(" 2. %s : %.1fKg%n", name[8], weight[8]);
}
