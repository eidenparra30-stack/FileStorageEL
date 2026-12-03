package org.baltimorecityschools.filestorageel;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        try {
            createdFile();
            readFile();
        } catch (IOException e) {
           Log.d("EEEEEEEEEEE", "(IOException caught: " + e.toString());
        }

    }

    protected void createdFile() throws IOException {
        //create an empty file in the phone file storage system named myFile.txt
        FileOutputStream fOut = openFileOutput("myFile.txt", Context.MODE_PRIVATE);

        //create a string that will later become the contents of our file
        String contentOfFile = "this is a test of file storage.";

        // get the hypes of that string and tell our f-o-s to write into the file
        fOut.write(contentOfFile.getBytes());

        //end your connection to the file
        fOut.close();
    }

    protected void readFile () throws IOException {
        // ioen the file for input
        FileInputStream fIn = openFileInput("myFile.txt");
         // create empty string to read in and store the contents of that file
        String fileBody = "";

        // loop to read each byte of the file, convert to a char, and add to string
        int ch;
        while ( (ch= fIn.read()) != -1){
            fileBody += Character. toString((char )ch);
        }
        Log.d("AAAAAAAAAAAAAAA", "Your file contents were:");
        Log.d("AAAAAAAAAAAAAAA", fileBody);

        //ALWAYS close your connection
        fIn.close();
    }




}
