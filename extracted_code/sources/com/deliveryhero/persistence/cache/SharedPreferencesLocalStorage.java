package com.deliveryhero.persistence.cache;

import E6.v;
import Im.a;
import Rh.C;
import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.stats.CodePackage;
import java.io.File;
import java.security.KeyStore;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p4.AbstractC4563c;
import p4.SharedPreferencesC4562b;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\u0010H\u0017J \u0010\u0011\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\nH\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0016\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\bH\u0016J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020!H\u0016J1\u0010\"\u001a\u0002H#\"\u0004\b\u0000\u0010#2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u0002H#2\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H#0%H\u0002¢\u0006\u0002\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u001c\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010)2\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u0018\u0010*\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0018\u0010+\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\bH\u0016J\u0018\u0010-\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u001dH\u0016J\u0018\u0010.\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u001fH\u0016J\u0018\u0010/\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010,\u001a\u00020!H\u0016J\u0018\u00100\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\u0016J\u001e\u00101\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050)H\u0016J\u0010\u00102\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u00063"}, d2 = {"Lcom/deliveryhero/persistence/cache/SharedPreferencesLocalStorage;", "Lcom/deliveryhero/persistence/cache/LocalStorage;", "context", "Landroid/content/Context;", "preferenceName", "", "(Landroid/content/Context;Ljava/lang/String;)V", "hasRetried", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences$delegate", "Lkotlin/Lazy;", "clearAll", "", "createSharedPreference", "name", "unEncrypted", "deleteCorruptPreference", "encryptedPreferenceName", "getAll", "", "", "getBoolean", "key", "defaultValue", "getFloat", "", "getInt", "", "getLong", "", "getOrRemove", "T", "block", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getString", "getStringSet", "", "initializeEncryptedSharedPreferences", "putBoolean", AppMeasurementSdk.ConditionalUserProperty.VALUE, "putFloat", "putInt", "putLong", "putString", "putStringSet", "remove", "pandora-persistence_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class SharedPreferencesLocalStorage implements LocalStorage {
    private final Context context;
    private boolean hasRetried;
    private final String preferenceName;

    /* renamed from: sharedPreferences$delegate, reason: from kotlin metadata */
    private final Lazy sharedPreferences;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SharedPreferencesLocalStorage(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.d(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences createSharedPreference(Context context, String name, SharedPreferences unEncrypted) {
        SharedPreferences sharedPreferences;
        try {
            return initializeEncryptedSharedPreferences(context, name);
        } catch (Exception unused) {
            a.f8129a.getClass();
            v.t(new Object[0]);
            if (this.hasRetried) {
                sharedPreferences = context.getSharedPreferences(name, 0);
            } else {
                deleteCorruptPreference(C.p("encrypted_", name));
                this.hasRetried = true;
                sharedPreferences = createSharedPreference(context, name, unEncrypted);
            }
            Intrinsics.c(sharedPreferences, "{\n        Timber.e(e, \"F…_PRIVATE)\n        }\n    }");
            return sharedPreferences;
        }
    }

    private final void deleteCorruptPreference(String encryptedPreferenceName) {
        try {
            File file = new File(this.context.getFilesDir().getParent() + "/shared_prefs/" + encryptedPreferenceName + ".xml");
            if (file.exists()) {
                file.delete();
                file.getAbsolutePath();
                a.f8129a.getClass();
                v.s(new Object[0]);
            } else {
                file.getAbsolutePath();
                a.f8129a.getClass();
                v.s(new Object[0]);
            }
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry("_androidx_security_master_key_");
        } catch (Exception unused) {
            a.f8129a.getClass();
            v.t(new Object[0]);
        }
    }

    private final <T> T getOrRemove(String key, T defaultValue, Function0<? extends T> block) {
        try {
            return block.invoke();
        } catch (SecurityException unused) {
            a.f8129a.getClass();
            v.t(new Object[0]);
            remove(key);
            return defaultValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getSharedPreferences() {
        return (SharedPreferences) this.sharedPreferences.getValue();
    }

    private final SharedPreferences initializeEncryptedSharedPreferences(Context context, String preferenceName) {
        context.getApplicationContext();
        KeyGenParameterSpec build = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setKeySize(256).build();
        if (build == null) {
            throw new NullPointerException("KeyGenParameterSpec was null after build() check");
        }
        return SharedPreferencesC4562b.a(context, "encrypted_" + preferenceName, AbstractC4563c.a(build));
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void clearAll() {
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.a(editor, "editor");
        editor.clear();
        editor.apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized Map<String, Object> getAll() {
        Map<String, ?> all;
        all = getSharedPreferences().getAll();
        Intrinsics.c(all, "sharedPreferences.all");
        return all;
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public boolean getBoolean(final String key) {
        Intrinsics.d(key, "key");
        return ((Boolean) getOrRemove(key, Boolean.FALSE, new Function0<Boolean>() { // from class: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage$getBoolean$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(SharedPreferencesLocalStorage.this.getBoolean(key, false));
            }
        })).booleanValue();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized float getFloat(final String key, final float defaultValue) {
        Intrinsics.d(key, "key");
        return ((Number) getOrRemove(key, Float.valueOf(defaultValue), new Function0<Float>() { // from class: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage$getFloat$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = SharedPreferencesLocalStorage.this.getSharedPreferences();
                return Float.valueOf(sharedPreferences.getFloat(key, defaultValue));
            }
        })).floatValue();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized int getInt(final String key, final int defaultValue) {
        Intrinsics.d(key, "key");
        return ((Number) getOrRemove(key, Integer.valueOf(defaultValue), new Function0<Integer>() { // from class: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage$getInt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = SharedPreferencesLocalStorage.this.getSharedPreferences();
                return Integer.valueOf(sharedPreferences.getInt(key, defaultValue));
            }
        })).intValue();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized long getLong(final String key, final long defaultValue) {
        Intrinsics.d(key, "key");
        return ((Number) getOrRemove(key, Long.valueOf(defaultValue), new Function0<Long>() { // from class: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage$getLong$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Long invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = SharedPreferencesLocalStorage.this.getSharedPreferences();
                return Long.valueOf(sharedPreferences.getLong(key, defaultValue));
            }
        })).longValue();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public String getString(final String key) {
        Intrinsics.d(key, "key");
        return (String) getOrRemove(key, null, new Function0<String>() { // from class: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage$getString$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return SharedPreferencesLocalStorage.this.getString(key, null);
            }
        });
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized Set<String> getStringSet(final String key) {
        Intrinsics.d(key, "key");
        return (Set) getOrRemove(key, null, new Function0<Set<String>>() { // from class: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage$getStringSet$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Set<String> invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = SharedPreferencesLocalStorage.this.getSharedPreferences();
                return sharedPreferences.getStringSet(key, null);
            }
        });
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putBoolean(String key, boolean value) {
        Intrinsics.d(key, "key");
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.a(editor, "editor");
        editor.putBoolean(key, value);
        editor.apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putFloat(String key, float value) {
        Intrinsics.d(key, "key");
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.a(editor, "editor");
        editor.putFloat(key, value);
        editor.apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putInt(String key, int value) {
        Intrinsics.d(key, "key");
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.a(editor, "editor");
        editor.putInt(key, value);
        editor.apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putLong(String key, long value) {
        Intrinsics.d(key, "key");
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.a(editor, "editor");
        editor.putLong(key, value);
        editor.apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putString(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.a(editor, "editor");
        editor.putString(key, value);
        editor.apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putStringSet(String key, Set<String> value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.a(editor, "editor");
        editor.putStringSet(key, value);
        editor.apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void remove(String key) {
        Intrinsics.d(key, "key");
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.a(editor, "editor");
        editor.remove(key);
        editor.apply();
    }

    public SharedPreferencesLocalStorage(Context context, String preferenceName) {
        Intrinsics.d(context, "context");
        Intrinsics.d(preferenceName, "preferenceName");
        this.context = context;
        this.preferenceName = preferenceName;
        this.sharedPreferences = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage$sharedPreferences$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPreferences invoke() {
                Context context2;
                String str;
                Context context3;
                String str2;
                SharedPreferences createSharedPreference;
                SharedPreferencesLocalStorage sharedPreferencesLocalStorage = SharedPreferencesLocalStorage.this;
                context2 = sharedPreferencesLocalStorage.context;
                str = SharedPreferencesLocalStorage.this.preferenceName;
                context3 = SharedPreferencesLocalStorage.this.context;
                str2 = SharedPreferencesLocalStorage.this.preferenceName;
                SharedPreferences sharedPreferences = context3.getSharedPreferences(str2, 0);
                Intrinsics.c(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                createSharedPreference = sharedPreferencesLocalStorage.createSharedPreference(context2, str, sharedPreferences);
                return createSharedPreference;
            }
        });
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized boolean getBoolean(final String key, final boolean defaultValue) {
        Intrinsics.d(key, "key");
        return ((Boolean) getOrRemove(key, Boolean.valueOf(defaultValue), new Function0<Boolean>() { // from class: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage$getBoolean$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = SharedPreferencesLocalStorage.this.getSharedPreferences();
                return Boolean.valueOf(sharedPreferences.getBoolean(key, defaultValue));
            }
        })).booleanValue();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized String getString(final String key, final String defaultValue) {
        Intrinsics.d(key, "key");
        return (String) getOrRemove(key, defaultValue, new Function0<String>() { // from class: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage$getString$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = SharedPreferencesLocalStorage.this.getSharedPreferences();
                return sharedPreferences.getString(key, defaultValue);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ SharedPreferencesLocalStorage(android.content.Context r1, java.lang.String r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
        /*
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L19
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r1.getPackageName()
            r2.append(r3)
            java.lang.String r3 = "_preferences"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
        L19:
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.persistence.cache.SharedPreferencesLocalStorage.<init>(android.content.Context, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
