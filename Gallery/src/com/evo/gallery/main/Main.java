package com.evo.gallery.main;

import com.evo.gallery.album.Album;
import com.evo.gallery.media.HinhAnh;
import com.evo.gallery.media.Video;

public class Main {
	public static void main(String[] args) {
		HinhAnh a = new HinhAnh("1", "anh1", "PNG", 1080, "4k");
		Video b = new Video("2", "video1", "MP4", 5, "1h30'");
		Album c = new Album("3", "album1", "2023");
		a.suaTen("SonGoku");
		b.suaTen("Vegeta");
		a.inTT();
		System.out.println("----------------------------------");
		b.inTT();
		System.out.println("----------------------------------");
		c.inTT();
	}
}
