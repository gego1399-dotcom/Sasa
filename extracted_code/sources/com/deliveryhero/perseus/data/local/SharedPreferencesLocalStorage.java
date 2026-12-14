package com.deliveryhero.perseus.data.local;

import B5.Y;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import j0.f;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@c
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\b\u0010\u0011\u001a\u00020\u0012H\u0017J\u0016\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0018\u0010!\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u000fH\u0016J\u0018\u0010#\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0019H\u0016J\u0018\u0010$\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001bH\u0016J\u0018\u0010%\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001dH\u0016J\u0018\u0010&\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0016J\u001e\u0010'\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050 H\u0016J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006)"}, d2 = {"Lcom/deliveryhero/perseus/data/local/SharedPreferencesLocalStorage;", "Lcom/deliveryhero/persistence/cache/LocalStorage;", "context", "Landroid/content/Context;", "storageName", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences$delegate", "Lkotlin/Lazy;", "contains", "", "key", "clearAll", "", "getAll", "", "", "getBoolean", "defaultValue", "getFloat", "", "getInt", "", "getLong", "", "getString", "getStringSet", "", "putBoolean", AppMeasurementSdk.ConditionalUserProperty.VALUE, "putFloat", "putInt", "putLong", "putString", "putStringSet", "remove", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SharedPreferencesLocalStorage implements com.deliveryhero.persistence.cache.LocalStorage {
    private final Context context;

    /* renamed from: sharedPreferences$delegate, reason: from kotlin metadata */
    private final Lazy sharedPreferences;
    private final String storageName;

    public SharedPreferencesLocalStorage(Context context, String storageName) {
        Intrinsics.d(context, "context");
        Intrinsics.d(storageName, "storageName");
        this.context = context;
        this.storageName = storageName;
        this.sharedPreferences = LazyKt.lazy(new Y(20, this));
    }

    private final SharedPreferences getSharedPreferences() {
        Object value = this.sharedPreferences.getValue();
        Intrinsics.c(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences sharedPreferences_delegate$lambda$0(SharedPreferencesLocalStorage sharedPreferencesLocalStorage) {
        return sharedPreferencesLocalStorage.context.getSharedPreferences(sharedPreferencesLocalStorage.storageName, 0);
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void clearAll() {
        getSharedPreferences().edit().clear().apply();
    }

    public final synchronized boolean contains(String key) {
        Intrinsics.d(key, "key");
        return getSharedPreferences().contains(key);
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized Map<String, Object> getAll() {
        Map<String, ?> all;
        all = getSharedPreferences().getAll();
        Intrinsics.c(all, "getAll(...)");
        return all;
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized boolean getBoolean(String key) {
        Intrinsics.d(key, "key");
        return getSharedPreferences().getBoolean(key, false);
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized float getFloat(String key, float defaultValue) {
        Intrinsics.d(key, "key");
        return getSharedPreferences().getFloat(key, defaultValue);
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized int getInt(String key, int defaultValue) {
        Intrinsics.d(key, "key");
        return getSharedPreferences().getInt(key, defaultValue);
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized long getLong(String key, long defaultValue) {
        Intrinsics.d(key, "key");
        return getSharedPreferences().getLong(key, defaultValue);
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized String getString(String key) {
        Intrinsics.d(key, "key");
        return getSharedPreferences().getString(key, null);
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized Set<String> getStringSet(String key) {
        Intrinsics.d(key, "key");
        return getSharedPreferences().getStringSet(key, null);
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putBoolean(String key, boolean value) {
        Intrinsics.d(key, "key");
        getSharedPreferences().edit().putBoolean(key, value).apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putFloat(String key, float value) {
        Intrinsics.d(key, "key");
        getSharedPreferences().edit().putFloat(key, value).apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putInt(String key, int value) {
        Intrinsics.d(key, "key");
        getSharedPreferences().edit().putInt(key, value).apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putLong(String key, long value) {
        Intrinsics.d(key, "key");
        getSharedPreferences().edit().putLong(key, value).apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putString(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        getSharedPreferences().edit().putString(key, value).apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void putStringSet(String key, Set<String> value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        getSharedPreferences().edit().putStringSet(key, value).apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized void remove(String key) {
        Intrinsics.d(key, "key");
        getSharedPreferences().edit().remove(key).apply();
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized boolean getBoolean(String key, boolean defaultValue) {
        Intrinsics.d(key, "key");
        return getSharedPreferences().getBoolean(key, defaultValue);
    }

    @Override // com.deliveryhero.persistence.cache.LocalStorage
    public synchronized String getString(String key, String defaultValue) {
        Intrinsics.d(key, "key");
        return getSharedPreferences().getString(key, defaultValue);
    }

    public /* synthetic */ SharedPreferencesLocalStorage(Context context, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? f.h(context.getPackageName(), "_unencrypted_preferences") : str);
    }
}
