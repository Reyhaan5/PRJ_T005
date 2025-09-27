class StringMethods
{
    public static void main(String[] args) 
    {
        String name = new String ("Reyhaan");
        String str  = "hello bob hi bob ";
        System.out.println("length() : - " + name.length());
        System.out.println("indexOf() : - " + name.indexOf('y'));
        System.out.println("lastindexOf() : - " + name.lastIndexOf('a'));
        System.out.println("indexOf() : - " + str.indexOf("bob"));
        System.out.println("lastIndexOf() : - " + str.lastIndexOf("bob"));
        System.out.println("charAt() : - " + name.charAt(0));
        System.out.println("substring() : - " + name.substring(3));
        System.out.println("substring() : - " + name.substring(3,6));
        char c[] = name.toCharArray();
        System.out.println("toCharArray() : - " );
        for(int i =0;i<c.length;i++)
        	System.out.println(c[i]);
        String name1 = new String ("  Anthony   ");

        System.out.println("trim() : - " + name1.trim());
        System.out.println("replace() : - "+ "Hello World".replace("World", "Java"));
        System.out.println("equals() : - " + name.equals("REYHAAN"));
        System.out.println("equalsIgnoreCase() : - "+ name.equalsIgnoreCase("REYHAAN"));
        System.out.println("compareTo() : - "+ name.compareTo(name1));
        System.out.println("startsWith() : - "+ name.startsWith("Re"));
        System.out.println("endsWith() : - "+ name.endsWith("an"));
        System.out.println("toUpperCase() : - " + name.toUpperCase());
        System.out.println("toLowerCase() : - " + name.toLowerCase());


    }
        
}