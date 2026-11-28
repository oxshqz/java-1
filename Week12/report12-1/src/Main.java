void main(String[] args) {
    java.util.Scanner keyboard = new java.util.Scanner(System.in);
    final int SUM = 0;          // result의 세 번째 Index : 총점
    final int CLASS_RANK = 1;   // 학급 등수
    final int GRADE_RANK = 2;   // 학년 등수

    // 반별 {학번, 이름} 2차원 배열
    String[][] class1 = {
            {"0501003", "김민준"}, {"0501007", "이서윤"}, {"0501013", "박도윤"},
            {"0501024", "최하은"}, {"0501026", "정시우"}};
    String[][] class2 = {
            {"0502003", "강지호"}, {"0502007", "윤서아"}, {"0502013", "장예준"},
            {"0502024", "임수아"}, {"0502026", "한지안"}};
    String[][][] grade = {class1, class2};          // grade[반][학생][학번/이름]
    String[] subject = {"국어", "영어", "수학"};

    // 가장 큰 반의 인원수로 배열 크기를 잡음 (반별 인원이 달라도 오류 없음)
    int max = 0;
    for (int c = 0; c < grade.length; c++)
        if (grade[c].length > max)
            max = grade[c].length;

    int[][][] score = new int[grade.length][max][subject.length];   // score[반][학생][과목]
    int[][][] result = new int[grade.length][max][3];               // result[반][학생][총점/반등수/학년등수]
    float[][] avg = new float[grade.length][max];                   // avg[반][학생]

    // 1) 성적 입력 (0 ~ 100점만 저장)
    for (int c = 0; c < grade.length; c++) {
        for (int s = 0; s < grade[c].length; s++) {
            int k = 0;
            while (k < subject.length) {
                System.out.printf("[%d반] %s 학생의 %s 성적 : ",
                        c + 1, grade[c][s][1], subject[k]);
                score[c][s][k] = keyboard.nextInt();
                if (score[c][s][k] >= 0 && score[c][s][k] <= 100)
                    k++;
                else
                    System.out.println("ERROR : 성적은 0점에서 100점 사이의 값");
            }
            System.out.println();
        }
    }

    // 2) 총점과 평균
    for (int c = 0; c < grade.length; c++) {
        for (int s = 0; s < grade[c].length; s++) {
            for (int k = 0; k < subject.length; k++)
                result[c][s][SUM] += score[c][s][k];
            avg[c][s] = result[c][s][SUM] / (float) subject.length;
        }
    }

    // 3) 학급 등수와 학년 등수 (정렬 없이 나보다 총점이 높은 학생 수 + 1)
    for (int c = 0; c < grade.length; c++) {
        for (int s = 0; s < grade[c].length; s++) {
            result[c][s][CLASS_RANK] = 1;
            result[c][s][GRADE_RANK] = 1;
            for (int c2 = 0; c2 < grade.length; c2++) {
                for (int s2 = 0; s2 < grade[c2].length; s2++) {
                    if (result[c][s][SUM] < result[c2][s2][SUM]) {
                        result[c][s][GRADE_RANK]++;
                        if (c == c2)
                            result[c][s][CLASS_RANK]++;
                    }
                }
            }
        }
    }

    // 4) 반마다 학급 등수 순으로 정렬 (같은 Index의 행을 함께 교환)
    for (int c = 0; c < grade.length; c++) {
        for (int i = 0; i < grade[c].length - 1; i++) {
            for (int j = i + 1; j < grade[c].length; j++) {
                if (result[c][i][CLASS_RANK] > result[c][j][CLASS_RANK]) {
                    String[] s_temp = grade[c][i];
                    grade[c][i] = grade[c][j];
                    grade[c][j] = s_temp;

                    int[] i_temp = score[c][i];
                    score[c][i] = score[c][j];
                    score[c][j] = i_temp;

                    i_temp = result[c][i];
                    result[c][i] = result[c][j];
                    result[c][j] = i_temp;

                    float f_temp = avg[c][i];
                    avg[c][i] = avg[c][j];
                    avg[c][j] = f_temp;
                }
            }
        }
    }

    // 5) 출력
    for (int c = 0; c < grade.length; c++) {
        float total = 0;
        System.out.println((c + 1) + "반");
        System.out.println("**************************************************************");
        System.out.println("   학번     이름   국어 영어 수학  총점   평균  반석차 학년석차");
        System.out.println("**************************************************************");
        for (int s = 0; s < grade[c].length; s++) {
            System.out.printf("%s  %s  %3d  %3d  %3d  %4d  %6.2f  %4d  %6d\n",
                    grade[c][s][0], grade[c][s][1],
                    score[c][s][0], score[c][s][1], score[c][s][2],
                    result[c][s][SUM], avg[c][s],
                    result[c][s][CLASS_RANK], result[c][s][GRADE_RANK]);
            total += avg[c][s];
        }
        System.out.println("**************************************************************");
        System.out.println("                 학급 평균 : " + total / grade[c].length);
        System.out.println();
    }
}