package DSA.LinearSeach;

public class SearchInString {
    public static void main(String[] args) {
        String name="Prashant";

       int index= searchCharacter(name,'p');
        System.out.println("Character found at index:"+index);
        System.out.println("Character found at index:"+searchCharacter2(name,'n'));
    }

    private static int searchCharacter(String name, char character) {
        for (int i = 0; i < name.length(); i++) {
            if(Character.toUpperCase(name.charAt(i))==Character.toUpperCase(character))
                return i;
        }
        return -1;
    }

    private static int searchCharacter2(String name, char character) {
        int count=0;
        for (char c :name.toCharArray()) {
            if(Character.toUpperCase(c)==Character.toUpperCase(character))
                return count;
            count++;
        }
        return -1;
    }
    
}
