import java.util.Arrays;

public class CoreNumberBase {

    private long baseNumber;
    private String[] baseArr;

    public CoreNumberBase(long num) {
        this.baseNumber = num;
        long hold = num;
        int digits = 0;
        while (hold > 0) {
            digits += 1;
            hold /= 10;
        }
        this.baseArr = new String[digits + 3];
        Arrays.fill(this.baseArr, " ");
        hold = this.baseNumber;
        for (int i = this.baseArr.length - 1; i >= 0; --i) {
            if(i == 1 || i == 3 || i == 5)
                this.baseArr[i] = " ";
            else {
                this.baseArr[i] = String.valueOf(hold % 10);
                hold /= 10;
            }
        }
        System.out.println(baseNumber + " has " + baseArr.length + " digits. Array layout: " + Arrays.toString(this.baseArr));
    }

    public String printAllNums() {
        if (baseNumber < 1000) {
            return "Invalid number.";
        }
        return "lul";
    }
}
