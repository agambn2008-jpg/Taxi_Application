package agam.taxiapplication;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SecondActivity extends AppCompatActivity {



    ArrayList<Order> alOrder;
    EditText etMail, etAge;
    String stMail;
    Button bShow;
    Context context;
    Intent send;
    int age;
    Order order;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        initcomp();
        bShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stMail = etMail.getText().toString();
                if (stMail.equals("")) {
                    Toast.makeText(context , "You must enter your Mail" , Toast.LENGTH_LONG).show();
                    return;
                }




                    age = Integer.parseInt(etAge.getText().toString());

                order.setMail(stMail);
                order.setAge(age);
                Toast.makeText(context, stMail+" " , Toast.LENGTH_LONG).show();

                send.putExtra("order" , order);
                send.putExtra("alOrder" , alOrder);
                startActivity(send);
            }});
    }

    private void initcomp() {
        alOrder= (ArrayList<Order>) getIntent().getSerializableExtra("alOrder");
        context=this;
        etMail=findViewById(R.id.etMail);
        etAge=findViewById(R.id.etAge);
        bShow=findViewById(R.id.bInvite);
        send= new Intent(context , ThirdActivity.class);
        order= (Order) (getIntent()).getSerializableExtra("order");
    }
}

