package com.braze.storage;

import A.B;
import B5.C0197x;
import Gl.C0418o;
import android.content.Context;
import b2.C1432E;
import b2.C1435H;
import b2.C1436I;
import b2.InterfaceC1445h;
import b6.C1478b;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.support.BrazeLogger;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import d2.C2847c;
import dl.G;
import dl.J;
import f2.C3254d;
import f2.C3255e;
import f2.C3259i;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 O2\u00020\u0001:\u0001OB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c\u0012\u0004\u0012\u00020\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\"J1\u0010&\u001a\u00020\t2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120$H\u0016¢\u0006\u0004\b&\u0010'J+\u0010+\u001a\u00020\t\"\u0004\b\u0000\u0010(2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010\b\u001a\u00028\u0000H\u0001¢\u0006\u0004\b)\u0010*J3\u0010/\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010(*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\u0010,\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b-\u0010.J'\u00102\u001a\u00020\u000f\"\b\b\u0000\u0010(*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0001¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c\u0012\u0004\u0012\u00020\u00010\u001bH\u0001¢\u0006\u0004\b4\u0010\u001eJ#\u00108\u001a\u00020\t\"\u0004\b\u0000\u0010(2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0001¢\u0006\u0004\b6\u00107J\u000f\u0010:\u001a\u00020\tH\u0001¢\u0006\u0004\b9\u0010\"J1\u0010<\u001a\u00020\t2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120$H\u0001¢\u0006\u0004\b;\u0010'J+\u0010B\u001a\b\u0012\u0004\u0012\u00020?0A2\u0014\b\u0002\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>0=H\u0004¢\u0006\u0004\bB\u0010CR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010D\u001a\u0004\bE\u0010FR&\u0010J\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0A0G8$X¤\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/braze/storage/DataStoreProvider;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/braze/enums/DataStoreKey;", "key", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "writeData", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Object;)V", "default", "readData", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Object;)Ljava/lang/Object;", "", "readBoolean", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "", "readString", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/String;)Ljava/lang/String;", "", "readInt", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "readLong", "(Lcom/braze/enums/DataStoreKey;Ljava/lang/Long;)Ljava/lang/Long;", "", "Lf2/e;", "readAllData", "()Ljava/util/Map;", "clearData", "(Lcom/braze/enums/DataStoreKey;)V", "clearAllData", "()V", "updates", "", "removals", "batchUpdate", "(Ljava/util/Map;Ljava/util/Set;)V", "T", "write$android_sdk_base_release", "(Lf2/e;Ljava/lang/Object;)V", "write", "defaultValue", "read$android_sdk_base_release", "(Lf2/e;Ljava/lang/Object;)Ljava/lang/Object;", "read", "contains$android_sdk_base_release", "(Lf2/e;)Z", "contains", "(Lcom/braze/enums/DataStoreKey;)Z", "readAll$android_sdk_base_release", "readAll", "clear$android_sdk_base_release", "(Lf2/e;)V", "clear", "clearAll$android_sdk_base_release", "clearAll", "batchUpdates$android_sdk_base_release", "batchUpdates", "", "Ld2/c;", "Lf2/g;", "migrations", "Lb2/h;", "createOrGetDataStore", "(Ljava/util/List;)Lb2/h;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/util/concurrent/ConcurrentHashMap;", "getDataStoreCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "dataStoreCache", "Ldl/G;", "getDataStoreScope$android_sdk_base_release", "()Ldl/G;", "dataStoreScope", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class DataStoreProvider {
    private final Context context;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = BrazeLogger.getBrazeLogTag((Class<?>) DataStoreProvider.class);
    private static final List<ConcurrentHashMap<String, InterfaceC1445h>> allCaches = new ArrayList();
    private static final Object scopeCreationLock = new Object();
    private static final ConcurrentHashMap<String, G> dataStoreScopeMap = new ConcurrentHashMap<>();

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0007\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0011\u001a\u00020\u000e2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R,\u0010\u001a\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/braze/storage/DataStoreProvider$Companion;", "", "<init>", "()V", "", "key", "Ldl/G;", "getOrCreateScopeForKey$android_sdk_base_release", "(Ljava/lang/String;)Ldl/G;", "getOrCreateScopeForKey", "Ljava/util/concurrent/ConcurrentHashMap;", "Lb2/h;", "Lf2/g;", "cache", "", "registerCache$android_sdk_base_release", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "registerCache", "clearAllCaches", "shutdownAllDataStores", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "", "allCaches", "Ljava/util/List;", "scopeCreationLock", "Ljava/lang/Object;", "dataStoreScopeMap", "Ljava/util/concurrent/ConcurrentHashMap;", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String getOrCreateScopeForKey$lambda$3$lambda$2(String str, G g8) {
            return "Creating new CoroutineScope for DataStore for key: " + str + " scope: " + g8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String shutdownAllDataStores$lambda$7$lambda$6() {
            return "Failed to clear DataStore contents";
        }

        public final void clearAllCaches() {
            Iterator it = DataStoreProvider.allCaches.iterator();
            while (it.hasNext()) {
                ((ConcurrentHashMap) it.next()).clear();
            }
        }

        public final G getOrCreateScopeForKey$android_sdk_base_release(String key) {
            G g8;
            Intrinsics.d(key, "key");
            G g9 = (G) DataStoreProvider.dataStoreScopeMap.get(key);
            if (g9 != null && J.v(g9)) {
                return g9;
            }
            synchronized (DataStoreProvider.scopeCreationLock) {
                try {
                    G g10 = (G) DataStoreProvider.dataStoreScopeMap.get(key);
                    if (g10 == null || !J.v(g10)) {
                        il.d b7 = J.b(BrazeCoroutineScope.INSTANCE.getCoroutineContext().plus(J.d()));
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) DataStoreProvider.INSTANCE, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0197x(key, b7), 6, (Object) null);
                        DataStoreProvider.dataStoreScopeMap.put(key, b7);
                        g8 = b7;
                    }
                } finally {
                }
            }
            return g8;
        }

        public final String getTAG() {
            return DataStoreProvider.TAG;
        }

        public final void registerCache$android_sdk_base_release(ConcurrentHashMap<String, InterfaceC1445h> cache) {
            Intrinsics.d(cache, "cache");
            DataStoreProvider.allCaches.add(cache);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0122, code lost:
        
            if (dl.J.i(r4, r1) == r3) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0124, code lost:
        
            return r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0105, code lost:
        
            if (kc.d.C(r8, r1) == r3) goto L50;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0116  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0114 -> B:12:0x003a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0122 -> B:12:0x003a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00aa -> B:44:0x008b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object shutdownAllDataStores(kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
            /*
                Method dump skipped, instructions count: 315
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.braze.storage.DataStoreProvider.Companion.shutdownAllDataStores(kotlin.coroutines.Continuation):java.lang.Object");
        }

        private Companion() {
        }
    }

    public DataStoreProvider(Context context) {
        Intrinsics.d(context, "context");
        this.context = context;
        INSTANCE.registerCache$android_sdk_base_release(getDataStoreCache());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File createOrGetDataStore$lambda$7$lambda$6(DataStoreProvider dataStoreProvider, String str) {
        File filesDir = dataStoreProvider.context.getFilesDir();
        Intrinsics.c(filesDir, "getFilesDir(...)");
        return FilesKt.e0(filesDir, "datastore/" + str + ".preferences_pb");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readBoolean$lambda$2(DataStoreKey dataStoreKey, Boolean bool) {
        return "Not reading data with with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type. Returning default value:'" + bool + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readData$lambda$1(DataStoreKey dataStoreKey, Object obj) {
        return "Not reading data with with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type. Returning default value:'" + obj + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readInt$lambda$4(DataStoreKey dataStoreKey, Integer num) {
        return "Not reading data with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type. Returning default value:'" + num + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readLong$lambda$5(DataStoreKey dataStoreKey, Long l10) {
        return "Not reading data with key:'" + dataStoreKey + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type. Returning default value:'" + l10 + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readString$lambda$3(DataStoreKey dataStoreKey, String str) {
        DataStoreValueType type = dataStoreKey.getType();
        StringBuilder sb2 = new StringBuilder("Not reading data with key:'");
        sb2.append(dataStoreKey);
        sb2.append("' type:'");
        sb2.append(type);
        sb2.append("' due to mismatched data type. Returning default value:'");
        return B.q(sb2, str, "'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String writeData$lambda$0(DataStoreKey dataStoreKey, Object obj) {
        return "Not storing data with key:'" + dataStoreKey + "' value:'" + obj + "' type:'" + dataStoreKey.getType() + "' due to mismatched data type.";
    }

    public void batchUpdate(Map<String, ? extends Object> updates, Set<String> removals) {
        Intrinsics.d(updates, "updates");
        Intrinsics.d(removals, "removals");
        batchUpdates$android_sdk_base_release(updates, removals);
    }

    public final void batchUpdates$android_sdk_base_release(Map<String, ? extends Object> updates, Set<String> removals) {
        Intrinsics.d(updates, "updates");
        Intrinsics.d(removals, "removals");
        J.y(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new u(this, removals, updates, null));
    }

    public final <T> void clear$android_sdk_base_release(C3255e key) {
        Intrinsics.d(key, "key");
        J.y(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new w(this, key, null));
    }

    public final void clearAll$android_sdk_base_release() {
        J.y(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new y(this, null));
    }

    public void clearAllData() {
        clearAll$android_sdk_base_release();
    }

    public void clearData(DataStoreKey key) {
        Intrinsics.d(key, "key");
        switch (s.f25265a[key.getType().ordinal()]) {
            case 1:
                clear$android_sdk_base_release(za.f.j0(key.getKey()));
                return;
            case 2:
                clear$android_sdk_base_release(za.f.C(key.getKey()));
                return;
            case 3:
                clear$android_sdk_base_release(za.f.y0(key.getKey()));
                return;
            case 4:
                clear$android_sdk_base_release(za.f.w(key.getKey()));
                return;
            case 5:
                clear$android_sdk_base_release(za.f.R(key.getKey()));
                return;
            case 6:
                clear$android_sdk_base_release(za.f.m0(key.getKey()));
                return;
            case 7:
                clear$android_sdk_base_release(za.f.y0(key.getKey()));
                return;
            case 8:
                clear$android_sdk_base_release(za.f.y0(key.getKey()));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public boolean contains(DataStoreKey key) {
        Intrinsics.d(key, "key");
        switch (s.f25265a[key.getType().ordinal()]) {
            case 1:
                return contains$android_sdk_base_release(za.f.j0(key.getKey()));
            case 2:
                return contains$android_sdk_base_release(za.f.C(key.getKey()));
            case 3:
                return contains$android_sdk_base_release(za.f.y0(key.getKey()));
            case 4:
                return contains$android_sdk_base_release(za.f.w(key.getKey()));
            case 5:
                return contains$android_sdk_base_release(za.f.R(key.getKey()));
            case 6:
                return contains$android_sdk_base_release(za.f.m0(key.getKey()));
            case 7:
                return contains$android_sdk_base_release(za.f.y0(key.getKey()));
            case 8:
                return contains$android_sdk_base_release(za.f.y0(key.getKey()));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final <T> boolean contains$android_sdk_base_release(C3255e key) {
        Intrinsics.d(key, "key");
        return ((Boolean) J.y(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new c0(this, key, null))).booleanValue();
    }

    public final InterfaceC1445h createOrGetDataStore(List<? extends C2847c> migrations) {
        Intrinsics.d(migrations, "migrations");
        String dataStoreFileName = getDataStoreFileName();
        ConcurrentHashMap<String, InterfaceC1445h> dataStoreCache = getDataStoreCache();
        InterfaceC1445h interfaceC1445h = dataStoreCache.get(dataStoreFileName);
        if (interfaceC1445h == null) {
            C0197x c0197x = new C0197x(13, this, dataStoreFileName);
            G scope = getDataStoreScope$android_sdk_base_release();
            Intrinsics.d(scope, "scope");
            C0418o c0418o = new C0418o(8, c0197x);
            C3254d c3254d = new C3254d(new C3254d(new C1432E(new C1436I(C3259i.f44415a, C1435H.f22661c, c0418o), kotlin.collections.o.h(new G4.b(migrations, (Continuation) null, 6)), new x5.f(10), scope)));
            interfaceC1445h = dataStoreCache.putIfAbsent(dataStoreFileName, c3254d);
            if (interfaceC1445h == null) {
                interfaceC1445h = c3254d;
            }
        }
        return interfaceC1445h;
    }

    public final Context getContext() {
        return this.context;
    }

    public abstract /* synthetic */ InterfaceC1445h getDataStore();

    public abstract ConcurrentHashMap<String, InterfaceC1445h> getDataStoreCache();

    public abstract /* synthetic */ String getDataStoreFileName();

    public final G getDataStoreScope$android_sdk_base_release() {
        return INSTANCE.getOrCreateScopeForKey$android_sdk_base_release(getDataStoreFileName());
    }

    public final <T> T read$android_sdk_base_release(C3255e key, T defaultValue) {
        Intrinsics.d(key, "key");
        return (T) J.y(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new g0(this, defaultValue, key, null));
    }

    public final Map<C3255e, Object> readAll$android_sdk_base_release() {
        return (Map) J.y(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new h0(this, null));
    }

    public Map<C3255e, Object> readAllData() {
        return readAll$android_sdk_base_release();
    }

    public Boolean readBoolean(DataStoreKey key, Boolean r11) {
        Intrinsics.d(key, "key");
        try {
            return (Boolean) read$android_sdk_base_release(za.f.w(key.getKey()), r11);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0197x(11, key, r11), 8, (Object) null);
            return r11;
        }
    }

    public Object readData(DataStoreKey key, Object r11) {
        Intrinsics.d(key, "key");
        try {
            switch (s.f25265a[key.getType().ordinal()]) {
                case 1:
                    C3255e j02 = za.f.j0(key.getKey());
                    Intrinsics.b(r11, "null cannot be cast to non-null type kotlin.Int");
                    return read$android_sdk_base_release(j02, (Integer) r11);
                case 2:
                    C3255e C9 = za.f.C(key.getKey());
                    Intrinsics.b(r11, "null cannot be cast to non-null type kotlin.Double");
                    return read$android_sdk_base_release(C9, (Double) r11);
                case 3:
                    C3255e y02 = za.f.y0(key.getKey());
                    Intrinsics.b(r11, "null cannot be cast to non-null type kotlin.String");
                    return read$android_sdk_base_release(y02, (String) r11);
                case 4:
                    C3255e w6 = za.f.w(key.getKey());
                    Intrinsics.b(r11, "null cannot be cast to non-null type kotlin.Boolean");
                    return read$android_sdk_base_release(w6, (Boolean) r11);
                case 5:
                    C3255e R5 = za.f.R(key.getKey());
                    Intrinsics.b(r11, "null cannot be cast to non-null type kotlin.Float");
                    return read$android_sdk_base_release(R5, (Float) r11);
                case 6:
                    C3255e m02 = za.f.m0(key.getKey());
                    Intrinsics.b(r11, "null cannot be cast to non-null type kotlin.Long");
                    return read$android_sdk_base_release(m02, (Long) r11);
                case 7:
                    C3255e y03 = za.f.y0(key.getKey());
                    Intrinsics.b(r11, "null cannot be cast to non-null type kotlin.String");
                    return read$android_sdk_base_release(y03, (String) r11);
                case 8:
                    C3255e y04 = za.f.y0(key.getKey());
                    Intrinsics.b(r11, "null cannot be cast to non-null type kotlin.String");
                    return read$android_sdk_base_release(y04, (String) r11);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1478b(key, r11, 0), 8, (Object) null);
            return r11;
        }
    }

    public Integer readInt(DataStoreKey key, Integer r11) {
        Intrinsics.d(key, "key");
        try {
            return (Integer) read$android_sdk_base_release(za.f.j0(key.getKey()), r11);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0197x(14, key, r11), 8, (Object) null);
            return r11;
        }
    }

    public Long readLong(DataStoreKey key, Long r11) {
        Intrinsics.d(key, "key");
        try {
            return (Long) read$android_sdk_base_release(za.f.m0(key.getKey()), r11);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0197x(15, key, r11), 4, (Object) null);
            return r11;
        }
    }

    public String readString(DataStoreKey key, String r11) {
        Intrinsics.d(key, "key");
        try {
            return (String) read$android_sdk_base_release(za.f.y0(key.getKey()), r11);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0197x(12, key, r11), 8, (Object) null);
            return r11;
        }
    }

    public final <T> void write$android_sdk_base_release(C3255e key, T value) {
        Intrinsics.d(key, "key");
        J.y(getDataStoreScope$android_sdk_base_release().getCoroutineContext(), new o0(this, value, key, null));
    }

    public void writeData(DataStoreKey key, Object value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        try {
            switch (s.f25265a[key.getType().ordinal()]) {
                case 1:
                    write$android_sdk_base_release(za.f.j0(key.getKey()), (Integer) value);
                    return;
                case 2:
                    write$android_sdk_base_release(za.f.C(key.getKey()), (Double) value);
                    return;
                case 3:
                    write$android_sdk_base_release(za.f.y0(key.getKey()), (String) value);
                    return;
                case 4:
                    write$android_sdk_base_release(za.f.w(key.getKey()), (Boolean) value);
                    return;
                case 5:
                    write$android_sdk_base_release(za.f.R(key.getKey()), (Float) value);
                    return;
                case 6:
                    write$android_sdk_base_release(za.f.m0(key.getKey()), (Long) value);
                    return;
                case 7:
                    write$android_sdk_base_release(za.f.y0(key.getKey()), (String) value);
                    return;
                case 8:
                    write$android_sdk_base_release(za.f.y0(key.getKey()), (String) value);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1478b(key, value, 1), 8, (Object) null);
        }
    }
}
