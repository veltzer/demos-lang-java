package programming.labs.lab1401io_sol;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public abstract class Copy {
	private static final int BUF_SIZE = 1024;

	private static final String ERR_STRING1 = "Copy operation seems to have failed";

	public static void copy(String inName, String outName) {
		// try-with-resources closes both files, the output before the
		// input, whether the copy succeeds or throws
		try (BufferedInputStream in = new BufferedInputStream(new FileInputStream(inName));
				BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(outName))) {
			// notice that we use our own buffer anyway
			// even though we use the buffer steams in order
			// to cut down on the number of method calls
			// (compare to reading and writing a single byte
			// at a time)
			byte[] buf = new byte[BUF_SIZE];
			int r;
			while ((r = in.read(buf)) > 0) {
				out.write(buf, 0, r);
			}
		} catch (IOException e) {
			// notice the conversion to runtime exception so
			// as not the sweep the error condition under the
			// table
			throw new RuntimeException(e);
		}
	}

	public static void main(String[] args) {
		// notice the use of relative file names
		// using absolute file names is from the devil
		final String original = "origin.txt";
		final String copy = "copy.txt";
		// delete the old version
		// strictly speaking, this is not a must since opening a file
		// for writing also truncates it to size 0 and does not cause
		// an exception
		File f = new File(copy);
		if (f.exists()) {
			f.delete();
		}
		// Here we call the copy method
		Copy.copy(original, copy);
		// Make sure that the copy file exists and throw
		// an exception if it does not
		if (!f.exists()) {
			throw new RuntimeException(ERR_STRING1);
		}
	}
}
