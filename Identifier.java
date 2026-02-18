
public class Identifier
{
    public boolean isValidIdentifier(String s) 
    {
        if (s == null || s.isEmpty()) 
        {
            return false;
        }

        if (Character.isDigit(s.charAt(0))) 
        {
            return false;
        }

        for (char c : s.toCharArray()) 
        {
            if (!Character.isLetterOrDigit(c) && c != '_') 
            {
                return false;
            }
        }

        return true;
    }

    public String boolString(boolean x)
    {
        if (x) return "true";
        return "false";
    }

    public boolean testID(String s, boolean expected)
    {
        boolean result = isValidIdentifier(s);
        if (expected == result) System.out.print("PASS ");
        else System.out.print("FAIL ");
        System.out.print("["+s+"] ");
        System.out.print("expected "+boolString(expected)+" ");
        System.out.println("received "+boolString(result));

        return result == expected;
    }

    public static void main(String[] args)
    {
        Identifier id = new Identifier();
        id.testID("myVar", true);
        id.testID("_count", true);
        id.testID("some_var_1", true);
        id.testID("", false);
        id.testID("1hello", false);
        id.testID("My ID", false);
        id.testID("Hello!", false);
    }
}