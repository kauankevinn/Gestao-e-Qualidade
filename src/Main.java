import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Musica musica = new Musica("bobagens", null, 0);

        try(Scanner sc = new Scanner(System.in)){

            int resposta = sc.nextInt();

            switch (resposta) {
            case 1://add musica
                ArrayList<Object> musicas = new ArrayList<Object>();
                
                while (true) {
                    Musica musica = new Musica("bobagens", null, 0);
                    musicas.add(musica);

                }
                
                break;
            case 2://rem musica
                
                break;
            case 3://listar musica 
                
                break;
            case 4://duracao total
                
                break;
            default:
            
                break;
        
            }
        }
    }
}
