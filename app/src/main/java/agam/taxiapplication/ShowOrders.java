package agam.taxiapplication;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ShowOrders extends AppCompatActivity {
    ArrayList<Order> alOrder;
    ListView lvOrders;
    ArrayAdapter<Order> aaOrder;
    String [] pointsName;

    Context context ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_show_orders);
        initcomp();
        if(alOrder ==null)
            Toast.makeText(context, "null", Toast.LENGTH_SHORT).show();
        if(alOrder.isEmpty())
            Toast.makeText(context, "empty", Toast.LENGTH_SHORT).show();

        aaOrder = new ArrayAdapter<>(context, android.R.layout.simple_list_item_1, alOrder);
        lvOrders.setAdapter(aaOrder);

    }

    private void initcomp() {
        context=this;
        lvOrders = findViewById(R.id.lvOrders);
        alOrder= (ArrayList<Order>) getIntent().getSerializableExtra("alOrder");
    }
}