class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    // This example we are substituting vowels
    // with unicode characters
  String[] sub = new String[26];
  sub[0] = "a";
  sub[1] = "b";
  sub[2] = "c";
  sub[3] = "d";
  sub[4] = "e";
  sub[5] = "f";
  sub[6] = "g";
  sub[7] = "h";
  sub[8] = "i";
  sub[9] = "j";
  sub[10] = "k";
  sub[11] = "l";
  sub[12] = "m";
  sub[13] = "n";
  sub[14] = "o";
  sub[15] = "p";
  sub[16] = "q";
  sub[17] = "r";
  sub[18] = "s";
  sub[19] = "t";
  sub[20] = "u";
  sub[21] = "v";
  sub[22] = "w";
  sub[23] = "x";
  sub[24] = "y";
  sub[25] = "z";


   String[] sub2 = new String[26];
 sub[0] = "Ꭴ";
  sub[1] = "\u0024\u0075\u006e\u0030\u0030";
  sub[2] = "▬";
  sub[3] = "▰";
  sub[4] = "ﺊ";
  sub[5] = "⇝";
  sub[6] = "␘";
  sub[7] = "␠";
  sub[8] = "*";
  sub[9] = "0";
  sub[10] = "꒭";
  sub[11] = "\u0068\u20ac\u20ac\u0073\u20ac\u0075\u006e\u0067";
  sub[12] = "Ǣ";
  sub[13] = "⠇";
  sub[14] = "\u006a\u0040\u006b\u0065";
  sub[15] = "x";
  sub[16] = "ᛙ";
  sub[17] = "\u004a\u0075\u006e\u0067\u0077\u0030\u006e";
  sub[18] = "ឦ";
  sub[19] = "ᚼ";
  sub[20] = "\u004e\u0069\u005f\u006b\u0069";
  sub[21] = "ﬕ";
  sub[22] = "⠟";
  sub[23] = "\u006a\u0041\u0079";
  sub[24] = "\u0024\u0075\u006e\u0067";
  sub[25] = "\u0068\u004f\u004f\u006e";

      print(indexOfString("e",sub));
      print(indexOfString("\u0068",sub2));
    
   // String file = Input.readFile("Original.txt");
    //String encodedMsg = subEncryption(file,sub,sub2);
    //Input.writeFile("Encode.txt",encodedMsg);

   // String decodedMsg = subEncryption(encodedMsg, sub2, sub);
   // Input.writeFile("Decode.txt", decodedMsg);

System.out.println(level1("chicken"));
 System.out.println(level3("chicken"));   
  }

  /*String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;*/
  
  
  int indexOf(char ch, String[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]. equals(x) && ch == ch){
        return x;
      }
    }
    return -1;
  }
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

int indexOfString(String ch, String arry[]){
  for(int x =0; x<=arry.length-1; x++){
    if(arry[x].equals(ch)){
      return x;
    }
  }
  return -1;
}

String level1(String txt){
  String bld = "";
  int midpt = txt.length()/2;
  String fHalf = txt.substring(0, midpt);
  String sHalf = txt.substring(midpt);
  for(int x=txt.length()-1; x>=0; x--){
      if (!(txt.length()%2 == 0) ){
        bld = (txt.length()-1) + sHalf + fHalf;
      }
      else{
        bld += sHalf + fHalf;
      }
    }
    return bld;
  }


String level2(String txt, String[] sub, String[] sub2){
   String bld="";
    int index=0;
    char ch = '\0';
    for(int x=0; x<=txt.length()-1; x++){
      ch = txt.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  


String level3(String txt){
  String bld ="";
  for(int x = 0; x <= txt.length()-1; x+=2){
    if(!(txt.length()-1%2==0)){
    bld += txt.substring(x,x+1) + "kpop";
  }
  else{
      bld += "kpop" + txt.substring(x+2,x+3);
  }
  }
  
  return bld;
  }


}