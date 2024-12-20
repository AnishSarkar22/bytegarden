// This program extracts username and domain from an email address (programmer@gmail.com), splits the string at the @ symbol, and checks if it's a Gmail address, outputting: username (programmer), domain (gmail.com), and boolean result (true) for Gmail verification.
package introduction;

public class String2 {
    public static void main(String[] args) 
    {
      String str="programmer@gmail.com";
      //String str="programmer@hotmail.com";
      
      int i=str.indexOf("@");
      String uname=str.substring(0,i);
      String domain=str.substring(i+1, str.length());
      
      System.out.println("Username :"+uname);
      System.out.println("Domain :"+domain);
      
      int j=domain.indexOf(".");
      String name=domain.substring(0, j);
      System.out.println(name.equals("gmail"));
    }
}
