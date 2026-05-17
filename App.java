import java.util.Scanner;
import java.util.Random;

public class App {
    static Scanner s = new Scanner(System.in);
    static Random r = new Random();

    static int maxAlphabet = 256; // 128 OR 256 

    public static void main(String[] args) throws Exception {
        System.out.print("Input Password: ");
        String text = s.nextLine();
        int[][] encrypted = getEncrypted(text);
        printHex(encrypted);
    }

    public static void printHex(int[][] encrypted){
        System.out.println("Encrypted (HEX): ");
        for (int[] item : encrypted) {
            for (int item2 : item) {
                System.out.printf("%02X ", item2);
            }
            System.out.println();
        }
    }

    public static int[][] getEncrypted(String text){
        int[][] key = generateKey();
        int[][] casting;
        char[] textChars = text.toCharArray();
        int length = (text.length() % 3 == 0) ? (text.length() / 3) : ((text.length() / 3) + 1);
        casting = new int[length][3];
        int step = 0;
        boolean flag = false;
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < 3; j++) {
                if (step < textChars.length) {
                    casting[i][j] = (int) textChars[step];
                    step++;
                } else {
                    casting[i][j] = 65; // 'A'
                    flag = true;
                }
            }
            if (flag) {
                break;
            }
        }
        return matrisMult(key, casting);
    }

    public static int[][] matrisMult(int[][] key, int[][] casting) {
        int encrypted[][] = new int[casting.length][3];
        for (int i = 0; i < casting.length; i++) {
            for (int j = 0; j < 3; j++) {
                int temp = 0;
                for (int x = 0; x < 3; x++) {
                    temp += key[j][x] * casting[i][x];
                }
                encrypted[i][j] = temp % maxAlphabet;
            }
        }
        return encrypted;
    }

    public static int[][] generateKey(){ // Sarrus Rule used
        int determinant;
        int[][] key = new int[3][3];
        do{
            for(int i = 0; i < 3; i++){
                for(int j = 0; j < 3; j++){
                    key[i][j] = r.nextInt(1, maxAlphabet);
                }
            }
            int[][] detCalc = new int[5][3];
            for(int i = 0; i < 5; i++){
                if(i < 3){
                    for(int j = 0; j < 3; j++){
                        detCalc[i][j] = key[i][j];
                    }
                }else{
                    for(int j = 0; j < 3; j++){
                        detCalc[i][j] = key[i-3][j];
                    }
                }
            }
            int d1 = 0;
            int d2 = 0;
            for(int i = 0; i < 3; i++){
                int temp = 1;
                for(int j = 0; j < 3; j++){
                    temp *= detCalc[i+j][j];
                }
                d1 += temp;
            }
            for(int i = 0; i < 3; i++){
                int x = i;
                int temp = 1;
                for(int j = 2; j >= 0; j--){
                    temp *= detCalc[x][j];
                    x++;
                }
                d2 += temp;
            }
            determinant = d1 - d2;
        }while(determinant == 0 || determinant % 2 == 0);
        printKey(key);
        return key;
    }
    private static void printKey(int[][] key){
        System.out.println("Key: ");
        for(int[] item : key){
            for(int item2 : item){
                System.out.print(item2 + "\t");
            }
            System.out.println();
        }
    }
}