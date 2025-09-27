class bitwise
{
	    public static void main(String[] args) 
	    {
	    	byte a = 4;
	        byte b = 5;
	        //compliments every value  0 to 1 and 1 to 0
	        System.out.println("Bitwise not(~) : - "+(~b));
	        //AND gate in Digital Electronics
	        System.out.println("Bitwise and(&) : - "+(a&b));
	        //syntax : - var/val << n
	        //here n = number of rotations
	        System.out.println("Bitwise shiftleft(<<) : - "+ (b<<1));//it doubles the input value
	        //syntax : - var/val >>> n
	        //here n = number of rotations
	        //fills the empty space(i.e msb in this case) with zero
	        System.out.println("Bitwise shiftright zerofill(>>>) : - "+ (b>>>1));//it halves the input value
	        //syntax : - var/val >> n
	        //here n = number of rotations
	        //filss the empty space with msb from previous value
	        System.out.println("Bitwise shiftright(>>) : - "+ (b>>1));//it halves the input value

	    }
	        
}