//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main(String[] args) {
    int[][][] data;

    // 1) 매개 변수로 개별 원소를 전달하는 방법 (Call By Value)
    data = makeData();
    display("Source data", data);
    for (int i = 0; i < data.length; i++)
        for (int j = 0; j < data[i].length; j++)
            for (int k = 0; k < data[i][j].length; k++)
                data[i][j][k] = triple(data[i][j][k]);
    display("Triple data (1) 개별 원소 전달", data);

    // 2) 매개 변수로 1차원 배열씩 부분적으로 전달하는 방법
    data = makeData();
    for (int i = 0; i < data.length; i++)
        for (int j = 0; j < data[i].length; j++)
            triple(data[i][j]);
    display("Triple data (2) 1차원 배열 전달", data);

    // 3) 매개 변수로 2차원 배열씩 부분적으로 전달하는 방법
    data = makeData();
    for (int i = 0; i < data.length; i++)
        triple(data[i]);
    display("Triple data (3) 2차원 배열 전달", data);

    // 4) 매개 변수로 3차원 배열 전체를 전달하는 방법
    data = makeData();
    triple(data);
    display("Triple data (4) 3차원 배열 전달", data);
}

/* 원본 3차원 배열을 새로 만들어 반환 */
int[][][] makeData() {
    int[][][] temp = {{{2, 4, 5}, {8, 7, 6}},
            {{3, 5, 6}, {9, 12, 10}}};
    return temp;
}

/* 1) 원소 하나를 3배 해서 반환 */
int triple(int value) {
    return value * 3;
}

/* 2) 1차원 배열의 원소를 3배 */
void triple(int[] array) {
    for (int i = 0; i < array.length; i++)
        array[i] *= 3;
}

/* 3) 2차원 배열의 원소를 3배 */
void triple(int[][] array) {
    for (int i = 0; i < array.length; i++)
        for (int j = 0; j < array[i].length; j++)
            array[i][j] *= 3;
}

/* 4) 3차원 배열의 원소를 3배 */
void triple(int[][][] array) {
    for (int i = 0; i < array.length; i++)
        for (int j = 0; j < array[i].length; j++)
            for (int k = 0; k < array[i][j].length; k++)
                array[i][j][k] *= 3;
}

/* 3차원 배열 출력 */
void display(String message, int[][][] array) {
    System.out.printf("******* %s *******\n", message);
    for (int i = 0; i < array.length; i++) {
        for (int j = 0; j < array[i].length; j++) {
            for (int k = 0; k < array[i][j].length; k++)
                System.out.printf("%4d", array[i][j][k]);
            System.out.println();
        }
    }
    System.out.println();
}
