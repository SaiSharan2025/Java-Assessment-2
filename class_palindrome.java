class palindrome{
	public static void main(String[]args){
	String hello = new String("Sai");
	String rev = "";
	for(int i=0; i<hello.length();){
	rev = (hello.charAt(i)+"").toUpperCase()+rev;
	}
	System.out.println("rev");
	}

}
