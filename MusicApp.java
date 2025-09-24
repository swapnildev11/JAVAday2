package Sep24;

//MusicApp
//5. Music App – Recently Played Songs Tracker
//-----------------------------------------------
//Scenario:
//Your app keeps track of the last 5 songs a user played. When a new song is played,
//it should be added at the end, and the oldest one should be removed to maintain a
//fixed-size array.
//
//Problem Statement:
//Write a Java method to update the list of recently played songs when a new song is
//played.
//
//public String[] updateRecentlyPlayed(String[] songs, String newSong) {
//    // implement logic
//}
//
//Input Example:
//songs = ["A", "B", "C", "D", "E"], newSong = "F"
//Output:
//["B", "C", "D", "E", "F"]
//Sample Input
//Input Example:
//songs = ["A", "B", "C", "D", "E"], newSong = "F"
//Sample Output
//Output:
//["B", "C", "D", "E", "F"]

import java.util.Scanner;
class MusicApp{

public  String[] updatedRecentlyPlayed(String [] song,String newSong){
      for(int i=1;i<song.length;i++){
    	song[i-1]=song[i];
      }
      song[song.length-1]=newSong;
      return song; 
}
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
String song[]=new String[5];
for(int i=0;i<song.length;i++){
   song[i]=sc.next();
}
String newSong=sc.next();
MusicApp s1 = new MusicApp();
 
   String resutl[]=s1.updatedRecentlyPlayed(song,newSong);
   for(int i=0;i<resutl.length;i++) {
	   System.out.print(resutl[i]+" ");
   }
}
}