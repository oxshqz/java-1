//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main(String[] args) {
    int[] data = {1, 7, 8, 2, 3, 4, 5, 6, 9};
    int[][] result = separate(data);

    printArray("원본 배열", data);
    printArray("짝수 배열", result[0]);
    printArray("홀수 배열", result[1]);
}

/* 짝수와 홀수를 나누어 2차원 배열로 반환 */
int[][] separate(int[] data) {
    int evenCount = 0;
    for (int i = 0; i < data.length; i++)          // 짝수 개수 세기
        if (data[i] % 2 == 0)
            evenCount++;

    int[] even = new int[evenCount];                // 짝수 배열
    int[] odd = new int[data.length - evenCount];   // 홀수 배열
    int e = 0, o = 0;
    for (int i = 0; i < data.length; i++) {
        if (data[i] % 2 == 0)
            even[e++] = data[i];
        else
            odd[o++] = data[i];
    }

    int[][] result = {even, odd};                   // result[0] 짝수, result[1] 홀수
    return result;
}

/* 배열 출력 */
void printArray(String message, int[] array) {
    System.out.printf("%s : [", message);
    for (int i = 0; i < array.length; i++) {
        System.out.print(array[i]);
        if (i < array.length - 1)
            System.out.print(", ");
    }
    System.out.println("]");
}