package j5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class o implements Iterable, Lj.a {

    /* renamed from: b, reason: collision with root package name */
    public static final o f49914b = new o(kotlin.collections.t.f50853a);

    /* renamed from: a, reason: collision with root package name */
    public final Map f49915a;

    public o(Map map) {
        this.f49915a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            return Intrinsics.areEqual(this.f49915a, ((o) obj).f49915a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f49915a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.f49915a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            arrayList.add(new Pair(str, null));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return "Parameters(entries=" + this.f49915a + ')';
    }
}
