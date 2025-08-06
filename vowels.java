class vowels{
	public static void main(String[]args){
	String hello = new String("sai sharan");
	int vowels = 0;
	int constant = 0;
	for(int i = 0;i<hello.length(); i++){
		char ch=hello.charAt(i);
		if(ch>='a' && ch<='z'){
		if(ch== 'a'||ch=='e'||ch=='i'){
			vowels++;
		} 
		else{
			constant++;
			}
}
}
		System.out.println("vowels:"+ vowels);
		System.out.println("constant:" + constant);
	}	
}