//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
java.util.Scanner keyboard = new java.util.Scanner(System.in);

void main(String[] args) {
    String[] names = {"김민준", "이서윤", "박도윤", "최하은", "정시우"};
    int[] scores;

    scores = readData(names);
    printStudentScores(names, scores);              // 학생별 점수 출력

    double avg = calculateAverage(scores);
    System.out.printf("\n전체 평균 점수 : %.2f\n", avg);

    int maxIdx = getMaxScoreIndex(scores);
    System.out.println("최고 점수 : " + scores[maxIdx] +
            " (" + names[maxIdx] + ")");
}

/* 학생 수만큼 점수를 입력받아 배열로 반환 */
int[] readData(String[] names) {
    int[] temp = new int[names.length];
    int i = 0;
    while (i < names.length) {
        System.out.printf("%s 학생의 점수 입력 : ", names[i]);
        temp[i] = keyboard.nextInt();
        if (temp[i] >= 0 && temp[i] <= 100)
            i++;
        else
            System.out.println("ERROR : 0 ~ 100점 사이의 값 입력");
    }
    return temp;
}

/* 학생별 점수 출력 */
void printStudentScores(String[] names, int[] scores) {
    System.out.println("\n===== 학생별 점수 =====");
    for (int i = 0; i < names.length; i++)
        System.out.printf("%s : %3d점\n", names[i], scores[i]);
}

/* 평균 계산 */
double calculateAverage(int[] scores) {
    int sum = 0;
    for (int data : scores)
        sum += data;
    return sum / (double) scores.length;
}

/* 최고 점수의 Index 반환 */
int getMaxScoreIndex(int[] scores) {
    int maxIdx = 0;
    for (int i = 1; i < scores.length; i++)
        if (scores[i] > scores[maxIdx])
            maxIdx = i;
    return maxIdx;
}
