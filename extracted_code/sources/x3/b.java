package X3;

import Re.j;
import V3.AbstractC0975e;
import V3.T;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b extends AbstractC0975e {

    /* renamed from: q, reason: collision with root package name */
    public final T f18238q;

    public b(Class cls) {
        super(true);
        this.f18238q = new T(cls);
    }

    @Override // V3.W
    public final Object a(Bundle bundle, String str) {
        Object n = j.n(bundle, "bundle", str, "key", str);
        if (n instanceof List) {
            return (List) n;
        }
        return null;
    }

    @Override // V3.W
    public final String b() {
        return "List<" + this.f18238q.f16622r.getName() + "}>";
    }

    @Override // V3.W
    public final Object c(Object obj, String str) {
        List list = (List) obj;
        T t9 = this.f18238q;
        return list != null ? CollectionsKt.h0(list, o.h(t9.d(str))) : o.h(t9.d(str));
    }

    @Override // V3.W
    public final Object d(String str) {
        return o.h(this.f18238q.d(str));
    }

    @Override // V3.W
    public final void e(String key, Bundle bundle, Object obj) {
        List list = (List) obj;
        Intrinsics.d(key, "key");
        bundle.putSerializable(key, list != null ? new ArrayList(list) : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return Intrinsics.areEqual(this.f18238q, ((b) obj).f18238q);
    }

    @Override // V3.AbstractC0975e
    public final Object g() {
        return CollectionsKt.emptyList();
    }

    @Override // V3.AbstractC0975e
    public final List h(Object obj) {
        int collectionSizeOrDefault;
        List list = (List) obj;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).toString());
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.f18238q.f16624q.hashCode();
    }
}
