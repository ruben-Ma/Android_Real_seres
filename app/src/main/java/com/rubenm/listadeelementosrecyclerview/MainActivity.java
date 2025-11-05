package com.rubenm.listadeelementosrecyclerview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View; // Importamos View para el OnClickListener
import android.widget.TextView;
import android.widget.Toast;

// Importamos el FloatingActionButton
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rubenm.listadeelementosrecyclerview.model.Element;

import java.util.ArrayList;
import java.util.List;

import io.realm.Realm;
import io.realm.RealmChangeListener;
import io.realm.RealmResults;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ElementAdapter adapter;
    private TextView titleTextView;
    private boolean isGrid = false;

    // Añadimos la variable del FAB 
    private FloatingActionButton fab;

    //  Variables de Realm ---
    private Realm realm;
    private RealmResults<Element> elements; // Esta será nuestra lista "viva"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        //  Inicializar Realm
        realm = Realm.getDefaultInstance();

        // Añado los elementos
        realm.beginTransaction();
        realm.copyToRealm(new Element("Araña", R.drawable.ara_a));
        realm.copyToRealm(new Element("Budu", R.drawable.budu));
        realm.copyToRealm(new Element("Cuchillo", R.drawable.cuchillo));
        realm.copyToRealm(new Element("Demonio", R.drawable.demonio));
        realm.copyToRealm(new Element("Dientes", R.drawable.dientes));
        realm.copyToRealm(new Element("Esqueleto", R.drawable.esqueleto));
        realm.copyToRealm(new Element("Frankstein", R.drawable.frank));
        realm.copyToRealm(new Element("Hombre Lobo", R.drawable.hombrelobo));
        realm.copyToRealm(new Element("Hombre invisible", R.drawable.invisible));
        realm.copyToRealm(new Element("Muerte", R.drawable.muerte));
        realm.copyToRealm(new Element("Calabaza", R.drawable.pumpkin));
        realm.copyToRealm(new Element("Decapitado", R.drawable.sincabeza));
        realm.copyToRealm(new Element("Telaraña", R.drawable.telara_a));
        realm.commitTransaction();

        titleTextView = findViewById(R.id.titleTextView);
        recyclerView = findViewById(R.id.recyclerView);
        //  Enlazamos el FAB
        fab = findViewById(R.id.fab);


        //  Obtener los resultados de Realm
        elements = realm.where(Element.class).findAll(); // Usamos Async para mejor rendimiento

        Log.e("Elementos realm", Integer.valueOf(elements.size()).toString());

        //  Configurar el Adapter con los RealmResults
        adapter = new ElementAdapter(this, elements, element -> {
            // Mostramos el Toast (asegúrate de que el objeto )
            if (element.isValid()) {
                Toast.makeText(this, "Has seleccionado: " + element.getName(), Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        //  Añadir el listener para actualizaciones automáticas
        elements.addChangeListener((RealmChangeListener<RealmResults<Element>>) updatedElements -> {
            // Si los datos cambian en Realm, el adapter se actualiza solo
            adapter.notifyDataSetChanged();
        });

        //  Mantenemos tu lógica para cambiar Grid/Lista
        titleTextView.setOnClickListener(v -> {
            if (isGrid) {
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                recyclerView.setAdapter(adapter);//esto es importante porque me estaba haciendo mal el grid
                adapter.setHorizontal(false);
                titleTextView.setText("RecyclerView Example (Lista)");
            } else {
                recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
                recyclerView.setAdapter(adapter);
                adapter.setHorizontal(true);
                titleTextView.setText("RecyclerView Example (Grid)");
            }

            isGrid = !isGrid;
        });

        //  mete el nuevo fab
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // inicia
                realm.beginTransaction();
                // mete el elemento
                realm.copyToRealm(new Element("Vampiro", R.drawable.vampiro));
                // cierra
                realm.commitTransaction();
            }
        });
    }



}

