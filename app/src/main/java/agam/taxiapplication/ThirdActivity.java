package agam.taxiapplication;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class ThirdActivity extends AppCompatActivity  {


    TextView tvInfo;
    Intent receive;
    Order order;
    String stName;
    String stLocation;
    VideoView vivi;
    String uriPath;
    Uri uri;
    int idVideo;
    InputStream is;
    InputStreamReader isr;
    BufferedReader br;
    Button btnTashloom;
    Button btnListView;
    Spinner spPayments;
    Context context;
    ArrayList<Order> alOrder;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);
        initcomp();
        tvInfo.setText("Hi, your Location is " + order.getLocation() +"!");

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this , R.array.Payments_array , android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

       adapter.setDropDownViewResource( android.R.layout.simple_spinner_dropdown_item);
        spPayments.setAdapter(adapter);
        spPayments.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent , View view, int position , long id ) {
                String selectedLanguage = parent.getItemAtPosition(position).toString ();
                Toast.makeText(getApplicationContext() , "you choose :" + selectedLanguage , Toast.LENGTH_SHORT).show();

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        btnTashloom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, order.toString(), Toast.LENGTH_LONG).show();
                AlertDialog.Builder adb = new AlertDialog.Builder(context);
                adb.create().show();
                adb.setTitle("Your order was received");
                adb.setMessage(order.toString());
                adb.setPositiveButton("Continue", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Intent go=new Intent(context, MainActivity.class);
                        alOrder.add(order);
                        go.putExtra("alOrder" , alOrder);
                        startActivity(go);
                    }
                }).show();

            }
        });
        btnListView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent go = new Intent(context , ShowOrders.class);
                alOrder.add(order);
                go.putExtra( "alOrder" , alOrder);
                startActivity(go);
            }
        });



    }


    private void initcomp() {
        context=this;
        receive = getIntent();
        tvInfo = findViewById(R.id.tvInfo);
        order = (Order) receive.getSerializableExtra("order");
        alOrder= (ArrayList<Order>) getIntent().getSerializableExtra("alOrder");
        spPayments = findViewById(R.id.spPayments);
        vivi=findViewById(R.id.vivi);
        vivi.setVisibility(View.VISIBLE);
        idVideo=R.raw.moon_video;
        uriPath= "android.resource://" + getPackageName() + "/" + idVideo ;
        uri = Uri.parse(uriPath);
        vivi.setVideoURI(uri);
        vivi.start();
        readTextFile();
        btnTashloom = findViewById(R.id.btnTashloom);
        btnListView = findViewById(R.id.btnListView);
        if(alOrder==null)
            alOrder=new ArrayList<>();















    }

    private void readTextFile() {

        is= getResources().openRawResource(R.raw.file);
        isr= new InputStreamReader(is);
        br= new BufferedReader(isr);
        String st , all = "";
        while(true) {
            try {
                if (!((st=br.readLine())!= null)) break;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            all+=st;
        }
        try {
            br.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        tvInfo.setText(all);
    }


}


