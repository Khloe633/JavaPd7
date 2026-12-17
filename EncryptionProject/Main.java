class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    // This example we are substituting vowels
    // with unicode characters
   // /*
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
  sub2[0] = "Ꭴ";
  sub2[1] = "$un00";
  sub2[2] = "▬";
  sub2[3] = "▰";
  sub2[4] = "ﺊ";
  sub2[5] = "⇝";
  sub2[6] = "␘";
  sub2[7] = "␠";
  sub2[8] = "*";
  sub2[9] = "0";
  sub2[10] = "꒭";
  sub2[11] = "h€€s€ung";
  sub2[12] = "Ǣ";
  sub2[13] = "⠇";
  sub2[14] = " j@ke";
  sub2[15] = "x";
  sub2[16] = "ᛙ";
  sub2[17] = "Jungw0n";
  sub2[18] = "ឦ";
  sub2[19] = "ᚼ";
  sub2[20] = "Ni_ki";
  sub2[21] = "ﬕ";
  sub2[22] = "⠟";
  sub2[23] = "jAy";
  sub2[24] = "$ung";
  sub2[25] = "hOOn";

      print(indexOfString("e",sub));
      print(indexOfString("\u0068",sub2));
// */
    
   // String file = Input.readFile("Original.txt");
    //String encodedMsg = subEncryption(file,sub,sub2);
    //Input.writeFile("Encode.txt",encodedMsg);

   // String decodedMsg = subEncryption(encodedMsg, sub2, sub);
   // Input.writeFile("Decode.txt", decodedMsg);

System.out.println(level1("chicken"));
 System.out.println(level3("chicken"));   
 //System.out.println(level2("chicken", sub[], sub2[]));
 System.out.println(level4("chicken", sub[], sub2[]));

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
      if(arry[x]. equals(x) || ch == ch){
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


/*String level2(String txt, String[] sub, String[] sub2){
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
  */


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

String level4(String txt, String sub[], String sub2[]){
  String bld = "";
  for(int x=0; x<= txt.length()-1; x++){
    bld += sub2[randInt(txt.indexOf(x, x+1),txt.indexOf(txt.length()-1))];
  }
  return bld;
}

}