import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int convoN, photoN;
        Scanner scanner = new Scanner(System.in);
        convoN = scanner.nextInt();
        photoN = scanner.nextInt();
        float[][] convo = new float[convoN][convoN];
        float[][] photo = new float[32][32];
        for(int i=0;i<32;i++){
            for(int j=0;j<32;j++){
                photo[i][j] = 0;
            }
        }
        for(int i=0;i<convoN;i++){
            for(int j=0;j<convoN;j++){
                convo[i][j] = scanner.nextFloat();
            }
        }
        for(int i=0;i<photoN;i++){
            for(int j=0;j<photoN;j++){
                photo[i][j] = scanner.nextFloat();
            }
        }
        int x,y;
        x = scanner.nextInt();
        y = scanner.nextInt();
        int startX = x - convoN/2;
        int startY = y - convoN/2;
        int saveX = startX;
        int saveY = startY;
        float sum = 0;
        while(startX <= (x + convoN/2)){
            startY = saveY;
            while (startY <= (y + convoN/2)){
                if(startX >= 0 && startY >= 0){
                    sum = sum + photo[startX][saveY] * convo[startX - saveX][saveY - saveY];
                }
                startY++;
            }
            startX++;
        }
        photo[x][y] = sum;
        for(int i=0;i<photoN;i++){
            for(int j=0;j<photoN;j++){
                System.out.println(photo[i][j]);
            }
        }
    }
}