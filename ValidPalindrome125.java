import java.lang.StringBuilder;

class ValidPalindrome125 {
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
       /*
        * BRUTE FORCE (reverse string more space complexity)
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        StringBuilder sb = new StringBuilder();

        sb.append(s);
        sb = sb.reverse();

        if(s.equals(sb.toString())){
            System.out.println("YAY!");
        }
        else{
            System.out.println("Nah");
        } */

        // OPTIMISED TWO POINTER
        int l = 0;
        int r = s.length() - 1;
        
        while (l < r){
            if(!Character.isLetterOrDigit(Character.toLowerCase(s.charAt(l)))){
                l++;
            }
            else if(!Character.isLetterOrDigit(Character.toLowerCase(s.charAt(r)))){
                r--;
            }
            else if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))){
                System.out.println("Nah beta");
                break;
            }

            else{
                l++;
                r--;
            }
        }
        System.out.println("Yay beta!");
    }
}
