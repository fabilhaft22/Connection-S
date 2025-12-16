import utils.*;
public class Main {


    public static void main(String[] args){


        String url = "time-b.timefreq.bldrdoc.gov";
        Connection c = new Connection(url, 13);

        String response = serverNachrichtAusgeben(c);

        System.out.println("Testing server: " + url + "\nResponse: " + response);

        c.close();

    }

    public static String serverNachrichtAusgeben(Connection c){
        String response = c.receive() + c.receive();
        return response;
    }
}