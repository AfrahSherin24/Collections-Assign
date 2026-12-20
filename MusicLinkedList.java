package FirstProgram;
import java.util.LinkedList;

public class MusicLinkedList {
		public static void main(String[] args) {
			LinkedList<String> song = new LinkedList<>();
	        song.addFirst("song1");
	        song.addFirst("song2");
	        song.addLast("song3");
	        song.removeLast();
	        System.out.println(song);
		}

	}


