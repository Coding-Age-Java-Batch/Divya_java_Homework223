package Test.Method.String;
// Write a method to reverse a given string.
//Requirements:
//● Method: public static String reverse(String str)
//● Do not use StringBuilder or StringBuffer.
//● Return the reversed string.
//Test Scenario:
//Input: "coding"
//Output: "gnidoc"
class Rev {
    public static String reverse(String str) {
        String reve="";
        for (int i = str.length() - 1; i >= 0; i--) {
            reve = reve +str.charAt(i);
        }
       return  reve;
    }
      public  static void main (String[]args){
            Rev r = new Rev();
          String reverse = r.reverse("dvp");
          System.out.println("rev:" +reverse );
        }
    }

