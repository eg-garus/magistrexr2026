package firstexr;

public class main {
    private static int findElements(int[] arr) {
            if(arr == null || arr.length < 2) {
                return -1;
            }
            int count = 1;
            int ind = -1;
            int record = Integer.MAX_VALUE;
            int resInd = 0;

            for(int i =0; i < arr.length; i++){
                if ((i < arr.length - 1) && (arr[i] == arr[i+1])) {
                    if (count == 1) {
                        ind = i;
                    }
                    count++;
                } else {
                    if ((record > count) && (count >= 2)){
                    record = count;
                        resInd = ind;
                    }
                    ind = -1;
                    count = 1;
                }
            }
            return (resInd == -1) ? -1: resInd;
    }

    public static void main(String[] args) {
        int[] arr  = {1, 2, 3};
        System.out.println(main.findElements(arr));
    }
}
