package com.braze.storage;

import Rh.C;
import android.content.Context;
import b2.InterfaceC1445h;
import com.braze.enums.DataStoreKey;
import d2.C2847c;
import d2.C2849e;
import f2.AbstractC3257g;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\tR&\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/braze/storage/GeofenceDataStoreProvider;", "Lcom/braze/storage/DataStoreProvider;", "Landroid/content/Context;", "context", "", "apiKey", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getDataStoreFileName", "()Ljava/lang/String;", "Lb2/h;", "Lf2/g;", "getDataStore", "()Lb2/h;", "Ljava/lang/String;", "getApiKey", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "Companion", "com/braze/storage/j1", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GeofenceDataStoreProvider extends DataStoreProvider {
    public static final j1 Companion = new j1();
    private static final ConcurrentHashMap<String, InterfaceC1445h> geofenceDataStores = new ConcurrentHashMap<>();
    private final String apiKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeofenceDataStoreProvider(Context context, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.apiKey = apiKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getDataStore$migrateGeofencesListToJson(j1 j1Var, C2849e sharedPrefs, AbstractC3257g currentData, Continuation continuation) {
        j1Var.getClass();
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        return j1Var.a(sharedPrefs, currentData, DataStoreKey.GEOFENCES.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateIndividualReeligibilityMapToJson(j1 j1Var, C2849e c2849e, AbstractC3257g abstractC3257g, Continuation continuation) {
        return j1Var.a(c2849e, abstractC3257g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getDataStore$migrateRegisteredGeofencesListToJson(j1 j1Var, C2849e sharedPrefs, AbstractC3257g currentData, Continuation continuation) {
        j1Var.getClass();
        Intrinsics.d(sharedPrefs, "sharedPrefs");
        Intrinsics.d(currentData, "currentData");
        return j1Var.a(sharedPrefs, currentData, DataStoreKey.REGISTERED_GEOFENCES.getKey());
    }

    @Override // com.braze.storage.DataStoreProvider
    public InterfaceC1445h getDataStore() {
        C2847c a2 = e2.k.a(getContext(), C.p("com.appboy.managers.geofences.eligibility.global.", this.apiKey), ArraysKt.o0(new String[]{DataStoreKey.GLOBAL_LAST_REPORT.getKey(), DataStoreKey.GLOBAL_LAST_REQUEST.getKey()}));
        Context context = getContext();
        String p10 = C.p("com.appboy.managers.geofences.eligibility.individual.", this.apiKey);
        j1 j1Var = Companion;
        return createOrGetDataStore(CollectionsKt.listOf(a2, new C2847c(context, p10, (Mg.r) null, new k1(j1Var), 12), new C2847c(getContext(), C.p("com.appboy.managers.geofences.storage.", this.apiKey), (Mg.r) null, new l1(j1Var), 12), new C2847c(getContext(), "com.appboy.support.geofences", (Mg.r) null, new m1(j1Var), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public ConcurrentHashMap<String, InterfaceC1445h> getDataStoreCache() {
        return geofenceDataStores;
    }

    @Override // com.braze.storage.DataStoreProvider
    public String getDataStoreFileName() {
        return C.p("com.braze.geofences.", this.apiKey);
    }
}
