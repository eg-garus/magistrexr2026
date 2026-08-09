package firstexr;

public class main {
    private static int findElements(int[] arr) {
            if(arr == null || arr.length < 2) {
                return -1;
            }
            int count = 1;
            int ind = 0;
            int record = Integer.MAX_VALUE;
            int resInd = 0;

            for(int i = 0; i < arr.length-1; i++){
                if (arr[i] == arr[i+1]) {
                    count++;
                } else {
                    if ((record > count) && (count >= 2)){
                        record = count;
                        resInd = ind;
                        if (count == 2) return resInd;
                    }
                    ind = i+1;
                    count = 1;
                }
            }
            if ((record > count) && (count >= 2)){ 
                record = count;
                resInd = ind;
            }
            if (record == Integer.MAX_VALUE) return -1;
            return resInd;
    }

    public static void main(String[] args) {
        int[] arr  = {1, 2, 3, 3, 3, 4, 5, 5};
        System.out.println(main.findElements(arr));
    }
}
