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
  char[] sub = new char[26];
  sub[0] = 'a';
  sub[1] = 'b';
  sub[2] = 'c';
  sub[3] = 'd';
  sub[4] = 'e';
  sub[5] = 'f';
  sub[6] = 'g';
  sub[7] = 'h';
  sub[8] = 'i';
  sub[9] = 'j';
  sub[10] = 'k';
  sub[11] = 'l';
  sub[12] = 'm';
  sub[13] = 'n';
  sub[14] = 'o';
  sub[15] = 'p';
  sub[16] = 'q';
  sub[17] = 'r';
  sub[18] = 's';
  sub[19] = 't';
  sub[20] = 'u';
  sub[21] = 'v';
  sub[22] = 'w';
  sub[23] = 'x';
  sub[24] = 'y';
  sub[25] = 'z';


   char[] sub2 = new char[26];
  sub2[0] = '\u0020';
  sub2[1] = '\u0024';
  sub2[2] = '\u25ac';
  sub2[3] = '\u25b0';
  sub2[4] = '\ufe8a';
  sub2[5] = '\u0026';
  sub2[6] = '\u2418';
  sub2[7] = '\u2420';
  sub2[8] = '\u002a';
  sub2[9] = '\u0030';
  sub2[10] = '\ua4ad';
  sub2[11] = '\u20ac';
  sub2[12] = '\u01e2';
  sub2[13] = '\u2807';
  sub2[14] = '\u0040';
  sub2[15] = '\u0073';
  sub2[16] = '\u16d9';
  sub2[17] = '\u006a';
  sub2[18] = '\u17a6';
  sub2[19] = '\u16bc';
  sub2[20] = '\u005f';
  sub2[21] = '\ufb15';
  sub2[22] = '\u281f';
  sub2[23] = '\u0041';
  sub2[24] = '\u0039';
  sub2[25] = '\u004f';

String sub3[] = new String [8];
sub3[0] = "injang";
sub3[1] = "heeseung";
sub3[2] = "sunoo";
sub3[3] = "jake";
sub3[4] = "Jungwon";
sub3[5] = "Niki";
sub3[6] = "jay";
sub3[7] = "sunghoona";

// */
//encoding
  //System.out.println("Welcome to our cool and mysterious encryption extravaganza. Enter anything in the original.txt file (in lowercase).");
      String msg = "chicken anxiety or whatever the heck you wanna say";
      //String file = Input.readFile(msg);
    String encodedMsg = subEncryption(msg,sub,sub2, sub3);
    System.out.println("Encoded message: " + encodedMsg);

    String decodedMsg = decryption(encodedMsg, sub2, sub, sub3);
    System.out.println("Decoded message: " + decodedMsg);
    //Input.writeFile("Decode.txt", decodedMsg);

  }

  
  
  
int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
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


// /* 
String level2(String txt, char[] sub, char[] sub2){
  String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=txt.length()-1; x++){
      ch = txt.charAt(x);
      index = indexOf(ch,sub);
      if(index!=-1){
        bld += sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  // */



String level3(String txt, char sub[], String sub3[]){
  String bld ="";
  for(int x = 0; x <= txt.length()-2; x+=2){
    char ch = txt.charAt(x);
      int index= indexOf(ch, sub);
      int randomString = randInt(0,7);
    if(!((txt.length()-1 )%2==0)){
    bld += txt.substring(x,x+1) + sub3[randomString];
  }
  else{
      bld += sub3[randomString] + txt.substring(x+2,x+3);
  }
  }
  
  return bld;
}

  String level4(String txt, char sub[], char sub2[]){
  String bld = "";
  for(int x= 0; x< txt.length()-1; x++){
      char ch = txt.charAt(x);
      int index= indexOf(ch, sub);
      int random = (randInt(1,26));
    //bld += sub2[randInt(txt.indexOf(x, x+1),txt.indexOf(txt.length()-1))]; 
    if (index != -1) {
            bld += sub2[random];
        } else {
            bld += ch; 
  }
} 
  return bld;
  }

/*
String subEncryption(String txt, char sub[], char sub2[], String sub3[]){
  String txt1 = level1(txt);
  String txt2 = level2(txt1, sub, sub2);
  String txt3 = level3(txt2, sub, sub3);
  String txt4 = level4(txt3, sub, sub2);
  return txt4;
}
*/

String subEncryption(String txt, char sub[], char sub2[], String sub3[]){
  //lvl 1
String bld = "";
  int midpt = txt.length()/2;
  String fHalf = txt.substring(0, midpt);
  String sHalf = txt.substring(midpt);
      if (!(txt.length()%2 == 0) ){
        bld = (txt.length()-1) + sHalf + fHalf;
      }
      else{
        bld = sHalf + fHalf;
      }
    txt=bld;
    print("1: "+txt);
    bld="";

    char ch ='\0';
    int index=0;
    //lvl2
    for(int x=0; x<=txt.length()-1; x++){
      ch = txt.charAt(x);
      index = indexOf(ch,sub);
      if(index!=-1){
        bld += sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    //lvl3
/*
  for(int x = 0; x <= txt.length()-2; x+=2){
      int randomString = randInt(0,7);
    if(!((txt.length()-1 )%2==0)){
    bld = txt.substring(x,x+1) + sub3[randomString];
  }
  else{
      bld = sub3[randomString] + txt.substring(x+2,x+3);
  }
  }
  
  //lvl4
  for(int x= 0; x< txt.length()-1; x++){
      int random = (randInt(1,26));
    if (index != -1) {
            bld += sub2[random];
        } else {
            bld += ch; 
    }

  } 
  */
  print("2: "+bld);
  return bld;
}

String decryption (String txt, char sub[], char sub2[], String sub3[]){
String bld = "";
char ch ='\0';
int index=0;
/*
for(int x= 0; x< txt.length(); x++){
      int random = (randInt(1,26));
    if (txt.substring(x,x+1).equals (sub3[random])) {
            bld += sub[index];
        } else {
            bld += ch; 
  }
} 
  for(int x = 0; x <= txt.length()-2; x+=2){
      int randomString = randInt(0,7);
    if(!((txt.length()-1 )%2==0)){
    bld = txt.substring(x,x+1) + sub3[randomString];
  }
  else{
      bld = sub3[randomString] + txt.substring(x+2,x+3);
  }
  }
  */
 print("3a: "+txt);

    for(int x=0; x<=txt.length()-1; x++){
      ch = txt.charAt(x);
      index = indexOf(ch,sub);
      if(index!=-1){
        bld += sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    txt=bld;
    print("3: "+ txt);
    bld="";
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
    print("4: "+bld);
    return bld;
}

}



