//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main(String[] args) {
    java.util.Scanner keyboard = new java.util.Scanner(System.in);
    float[] score = new float[7];
    float temp;
    float total = 0;
    float avg;
    int i = 0;

    while (i < score.length) {
        System.out.printf("%d번째 채점관 점수 : ", i + 1);
        score[i] = keyboard.nextFloat();
        if (score[i] >= 60.0f && score[i] <= 100.0f)
            i++;
        else
            System.out.println("ERROR : 60.0 ~ 100.0점 사이의 값 입력");
    }

    for (i = 0; i < score.length - 1; i++) {
        for (int j = i + 1; j < score.length; j++) {
            if (score[i] > score[j]) {
                temp = score[j];
                score[j] = score[i];
                score[i] = temp;
            }
        }
    }

    for (i = 1; i < score.length - 1; i++)
        total += score[i];
    avg = total / (score.length - 2);

    System.out.print("정렬 결과 : ");
    for (float data : score)
        System.out.print(data + " ");
    System.out.println();
    System.out.printf("최소 점수 : %.1f, 최고 점수 : %.1f%n", score[0], score[score.length - 1]);
    System.out.printf("지현우 선수의 최종 점수 : %.2f점%n", avg);
}