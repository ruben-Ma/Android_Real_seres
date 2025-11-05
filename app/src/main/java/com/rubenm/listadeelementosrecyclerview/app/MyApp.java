package com.rubenm.listadeelementosrecyclerview.app;

import android.app.Application;

// Importamos el modelo Element
import com.rubenm.listadeelementosrecyclerview.model.Element;

import java.util.concurrent.atomic.AtomicInteger;

import io.realm.Realm;
import io.realm.RealmConfiguration;
import io.realm.RealmObject;
import io.realm.RealmResults;

public class MyApp extends Application {

    // Cambiamos el nombre del ID para que coincida con nuestro modelo
    public static AtomicInteger elementId = new AtomicInteger();

    @Override
    public void onCreate() {
        super.onCreate();
        setUpRealmConfig();
        Realm realm = Realm.getDefaultInstance();
        // Usamos Element.class y el nuevo elementId
        elementId = getIdByTable(realm, Element.class);
        realm.close();
    }

    private void setUpRealmConfig() {
        Realm.init(getApplicationContext());
        RealmConfiguration config = new RealmConfiguration
                .Builder()
                .deleteRealmIfMigrationNeeded()
                .build();
        Realm.setDefaultConfiguration(config);
    }

    private <T extends RealmObject> AtomicInteger getIdByTable(Realm realm, Class<T> anyClass) {
        RealmResults<T> results = realm.where(anyClass).findAll();
        realm.beginTransaction();
        realm.deleteAll();//para que no se queden, al principio tenia 300 elementos jsjsj
        realm.commitTransaction();
        if (results.size() > 0) {
            // Asegúrate de que el campo "id" existe en tu modelo
            return new AtomicInteger(results.max("id").intValue());
        } else {
            return new AtomicInteger(0);
        }
    }
}