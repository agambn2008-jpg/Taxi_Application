package agam.taxiapplication;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Order> alOrder;
    Button btnIshur;
    Intent send;
    Context context;
    Order order;
    String stLocation, stPhoneNumber;
    EditText etLocation , etPhoneNumber;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Spinner locationSpinner = findViewById(R.id.location_spinner);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this , R.array.Locations_array , android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        adapter.setDropDownViewResource( android.R.layout.simple_spinner_dropdown_item);
        locationSpinner.setAdapter(adapter);
        locationSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedLocation = parent.getItemAtPosition(position).toString();
                Toast.makeText(getApplicationContext(), "you choose :" + selectedLocation, Toast.LENGTH_SHORT).show();

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });


            initcomp();
        btnIshur.setOnClickListener(new View.OnClickListener()         {
                @Override
                public void onClick (View v){
                    stLocation = etLocation.getText().toString();
                    stPhoneNumber = etPhoneNumber.getText().toString();
                    order.setLocation(stLocation);
                    order.setPhoneNumber(stPhoneNumber);
                    send = new Intent(context, SecondActivity.class);
                    send.putExtra("order", order);
                    send.putExtra("alOrder" , alOrder);
                    startActivity(send);

            }
            });

        }
    private void initcomp() {
        alOrder= (ArrayList<Order>) getIntent().getSerializableExtra("alOrder");
        context = MainActivity.this;
        btnIshur = findViewById(R.id.btnIshur);
        order=new Order();
        etLocation=findViewById(R.id.etLocation);
        etPhoneNumber=findViewById(R.id.etPhoneNumber);
    }

}
