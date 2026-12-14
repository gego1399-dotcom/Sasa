package O4;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: O4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0641h {

    /* renamed from: b, reason: collision with root package name */
    public static final C0641h f11128b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f11129a;

    static {
        C0641h c0641h = new C0641h(new LinkedHashMap());
        androidx.room.I.Q1(c0641h);
        f11128b = c0641h;
    }

    public C0641h(C0641h other) {
        Intrinsics.d(other, "other");
        this.f11129a = new HashMap(other.f11129a);
    }

    public final boolean a(String str) {
        Object obj = this.f11129a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    public final boolean equals(Object obj) {
        boolean z5;
        if (this != obj) {
            if (obj != null && Intrinsics.areEqual(C0641h.class, obj.getClass())) {
                HashMap hashMap = ((C0641h) obj).f11129a;
                HashMap hashMap2 = this.f11129a;
                Set<String> keySet = hashMap2.keySet();
                if (Intrinsics.areEqual(keySet, hashMap.keySet())) {
                    for (String str : keySet) {
                        Object obj2 = hashMap2.get(str);
                        Object obj3 = hashMap.get(str);
                        if (obj2 == null || obj3 == null) {
                            z5 = obj2 == obj3;
                        } else {
                            if (obj2 instanceof Object[]) {
                                Object[] objArr = (Object[]) obj2;
                                if (obj3 instanceof Object[]) {
                                    z5 = kotlin.collections.o.e(objArr, (Object[]) obj3);
                                }
                            }
                            z5 = Intrinsics.areEqual(obj2, obj3);
                        }
                        if (!z5) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10 = 0;
        for (Map.Entry entry : this.f11129a.entrySet()) {
            Object value = entry.getValue();
            i10 += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return i10 * 31;
    }

    public final String toString() {
        return A.B.q(new StringBuilder("Data {"), CollectionsKt.T(this.f11129a.entrySet(), null, null, null, new Mi.c(2), 31), "}");
    }

    public C0641h(LinkedHashMap values) {
        Intrinsics.d(values, "values");
        this.f11129a = new HashMap(values);
    }
}
