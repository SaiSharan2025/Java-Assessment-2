class main{
	public static void main(String[]args){
	String hello = new String("SAs");
	String rev = "";
	for(int i = 0;i<hello.length(); i++){
		rev = hello.charAt(i)+rev;
		}
		System.out.println(rev);
		if(hello.equalsIgnoreCase(rev)){
		System.out.println("palindrome");
			}else{
		System.out.println("not_a_palindrome");
			}
	}	
}