package com.example.rma1_amel_smajic;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.text.DecimalFormat;
import java.math.RoundingMode;


public class MainActivity extends AppCompatActivity {




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), this::onApplyWindowInsets);
    }


    public void CalculatePrecent(float UkupnaKolicina, float[] Kolicine,int i,float[] SV){

        float Precent[]={0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
        float Lye[]={0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
        float LYETOTAL=0;
        float WaterConcentration= 2.5f;
        Spinner Super=findViewById(R.id.spinner);
        float FatteninLevel;
        FatteninLevel = Super.getSelectedItemId()+3;

        float KOHtoNAOH=1.403f;
        TextView Precentage= findViewById(R.id.Percentage4);
        DecimalFormat df = new DecimalFormat("#.#");
    Precentage.setText("");

    String OldText="";
        for(int j=0;j<i;j++){
            Precent[j]=(Kolicine[j]/UkupnaKolicina)*100;
            Lye[j]=(Kolicine[j]-(Kolicine[j]*FatteninLevel/100))*SV[j]/(1000*KOHtoNAOH);
            LYETOTAL+=Lye[j];
            OldText= String.valueOf(Precentage.getText());
            Precentage.setText(String.valueOf(df.format(Precent[j]))+" % \n\n"+OldText);

        }
float WaterTotal=LYETOTAL*WaterConcentration;
        float Total1=LYETOTAL+WaterTotal;
        TextView LyeAmount=findViewById(R.id.ResHeder2_2);
        TextView WatterAmount=findViewById(R.id.ResHeder2_3);
        TextView TotalAmount=findViewById(R.id.ResHeder2_4);

        LyeAmount.setText(String.valueOf(LYETOTAL)+" g");
        WatterAmount.setText(String.valueOf(WaterTotal)+ " g");
        TotalAmount.setText(String.valueOf(Total1));


    }
    public void ColectData(){
        float Data=0;
        float Ukupno=0;
        float [] sadrzaj={0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
//  This represent soapification Values of all the soaps we used in this program,
        // The 0 value is for beeswax since that element is not oil but an aditiv kinda
        float [] saponification={190,195,180,245,188,175,70,190,180,190,195,175,190,185};
        float [] saponificationUsed={0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
        sadrzaj[0]=Data;
        TextView Sastav= findViewById(R.id.ResHeder1_5);


        TextView Kolicina= findViewById(R.id.ResHeder2_5);

        TextView Sastojci=findViewById(R.id.IspisSastojaka);
        Sastojci.setText("Koristili ste:");

        EditText Colect;
        TextView ColectText;
        String text="";

        String oldtext="";
        String oldtext2="";
        String oldtext3="";
        Colect=findViewById(R.id.Vrijednost1);
        text= String.valueOf(Colect.getText());
        int i=0;
        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv1);
            Sastav.setText("\n\n"+ColectText.getText());
            Kolicina.setText("\n\n"+text+" g");
            sadrzaj[i]=Data;
            saponificationUsed[i]=saponification[0];
            i++;
            Ukupno+=Data;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());
            oldtext3=String.valueOf(Sastojci.getText())+"\n"+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}
        Colect=findViewById(R.id.Vrijednost2);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv2);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[1];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}
        Colect=findViewById(R.id.Vrijednost3);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv3);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[2];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}
        Colect=findViewById(R.id.Vrijednost4);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv4);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[3];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}Colect=findViewById(R.id.Vrijednost5);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv5);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[4];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}Colect=findViewById(R.id.Vrijednost6);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv6);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[5];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}Colect=findViewById(R.id.Vrijednost7);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv7);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[6];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}Colect=findViewById(R.id.Vrijednost2_1);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv2_1);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[7];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}Colect=findViewById(R.id.Vrijednost2_2);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv2_2);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[8];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}Colect=findViewById(R.id.Vrijednost2_3);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv2_3);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[9];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}
        Colect=findViewById(R.id.Vrijednost2_4);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv2_4);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[10];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}Colect=findViewById(R.id.Vrijednost2_5);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv2_5);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[11];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}Colect=findViewById(R.id.Vrijednost2_6);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv2_6);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
             sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[12];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}Colect=findViewById(R.id.Vrijednost2_7);
        text= String.valueOf(Colect.getText());

        Data= Float.parseFloat(text);
        if(Data!=0.0){
            ColectText= findViewById(R.id.Naziv2_7);
            Sastav.setText("\n\n"+ColectText.getText()+oldtext);
            Kolicina.setText("\n\n"+text+" g"+oldtext2);
            Ukupno+=Data;
            sadrzaj[i]=Data;

            saponificationUsed[i]=saponification[13];
            i++;
            oldtext2=String.valueOf(Kolicina.getText());
            oldtext= String.valueOf(Sastav.getText());

            oldtext3=String.valueOf(Sastojci.getText())+"  "+ColectText.getText();
            Sastojci.setText(oldtext3);
            text="";
        }else{}


        //Last part
        CalculatePrecent(Ukupno,sadrzaj,i,saponificationUsed);
        Sastav.setText(oldtext+"\n\nTOTAL:");
        Kolicina.setText(oldtext2+" \n\n "+ String.valueOf(Ukupno)+" g");


    }


    private WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
        Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
        Spinner dropdown = findViewById(R.id.spinner);
        String[] items = new String[]{"2%", "3%", "4%", "5%", "6%", "7%", "8%", "9%", "10%"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, items);
        dropdown.setAdapter(adapter);
        TextView Ispis= findViewById(R.id.textView);
        Button select = findViewById(R.id.button);
        Button next=findViewById(R.id.Next);

        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
ColectData();
            }
        });
        select.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Ispis.setText("Vas odabir je : " + dropdown.getSelectedItem());
                TextView on=findViewById(R.id.IspisFateninga);
                on.setText("Super Fatterning level : ");
                on.append(dropdown.getSelectedItem().toString());

                on= findViewById(R.id.ispis3);
                on.setText("A Solid soap, mesured in Grams with superfat of : ");
                on.append(dropdown.getSelectedItem().toString());
            }

        });

        return insets;
    }
}