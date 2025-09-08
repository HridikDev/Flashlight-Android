package com.example.light;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CameraAccessException;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btn;
    private Boolean isTorchOn = false;

    private  CameraManager cameraManager;
    private String CameraId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

       btn=findViewById(R.id.button);

        cameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);
        try {
            if(cameraManager!=null){
                CameraId = cameraManager.getCameraIdList()[0];
            }
        }catch (CameraAccessException e){
            Toast toast = null;
            toast.makeText((Context) MainActivity.this, (CharSequence) e,Toast.LENGTH_SHORT).show();
        }
       btn.setOnClickListener(v->{toggleTorch();});
    }

    private void toggleTorch() {
        try {
            if(isTorchOn){
                cameraManager.setTorchMode(CameraId,false);
                isTorchOn=false;
            }else{
                cameraManager.setTorchMode(CameraId,true);
                isTorchOn=true;
            }
        }catch (CameraAccessException e){
            Toast toast = null;
            toast.makeText((Context) MainActivity.this, (CharSequence) e,Toast.LENGTH_SHORT).show();
        }
    }
}