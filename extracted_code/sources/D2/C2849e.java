package d2;

import Rh.C;
import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.u;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d2.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2849e {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f41738a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f41739b;

    public C2849e(SharedPreferences prefs, Set set) {
        Intrinsics.d(prefs, "prefs");
        this.f41738a = prefs;
        this.f41739b = set;
    }

    public final void a(String str) {
        Set set = this.f41739b;
        if (set != null && !set.contains(str)) {
            throw new IllegalStateException(C.p("Can't access key outside migration: ", str).toString());
        }
    }

    public final LinkedHashMap b() {
        Map<String, ?> all = this.f41738a.getAll();
        Intrinsics.c(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Set set = this.f41739b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(z.l(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key2 = entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Set) {
                value = CollectionsKt.K0((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        return linkedHashMap2;
    }

    public final long c(String key) {
        Intrinsics.d(key, "key");
        a(key);
        return this.f41738a.getLong(key, 0L);
    }

    public final String d(String key, String str) {
        Intrinsics.d(key, "key");
        a(key);
        return this.f41738a.getString(key, str);
    }

    public final LinkedHashSet e(String key) {
        Intrinsics.d(key, "key");
        a(key);
        Set<String> stringSet = this.f41738a.getStringSet(key, u.f50854a);
        if (stringSet != null) {
            return CollectionsKt.J0(stringSet);
        }
        return null;
    }
}
