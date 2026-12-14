package com.braze.storage;

import d2.C2849e;
import f2.AbstractC3257g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C4079a;

/* loaded from: classes.dex */
public final /* synthetic */ class l1 extends C4079a implements Kj.n {
    public l1(j1 j1Var) {
        super(3, 4, j1.class, j1Var, "migrateGeofencesListToJson", "migrateGeofencesListToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;");
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object dataStore$migrateGeofencesListToJson;
        dataStore$migrateGeofencesListToJson = GeofenceDataStoreProvider.getDataStore$migrateGeofencesListToJson((j1) this.receiver, (C2849e) obj, (AbstractC3257g) obj2, (Continuation) obj3);
        return dataStore$migrateGeofencesListToJson;
    }
}
