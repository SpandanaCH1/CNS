import java.util.Scanner;
public class HillCipher {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the 2X2 key matrix (space-separated):");
        int[][] keyMatrix = new int[2][2];
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                keyMatrix[i][j]=scanner.nextInt();
            }
        }
        System.out.println("Enter plaintext (in uppercase, no spaces):");
        String plaintext = scanner.next();

        if(plaintext.length()%2!=0){
            plaintext += "X";
        }
        int[] plainTextVector = new int[plaintext.length()];
        for(int i=0;i<plaintext.length();i++){
            plainTextVector[i] = plaintext.charAt(i) - 'A';
        }
        StringBuilder ciphertext = new StringBuilder();
        for(int i=0;i<plainTextVector.length;i+=2){
            int[] cipherVector = new int[2];
            for(int j=0;j<2;j++){
                cipherVector[j]=(keyMatrix[j][0]*plainTextVector[i]+keyMatrix[j][1]*plainTextVector[i+1])%26;
            }
            for(int val:cipherVector){
                ciphertext.append((char)(val+'A'));
            }
        }
        System.out.println("Ciphertext: "+ciphertext);
        scanner.close();
    }
}
