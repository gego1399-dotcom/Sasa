package Mi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class q implements o {

    /* renamed from: c, reason: collision with root package name */
    public final Map f10348c;

    public q(Map values) {
        Intrinsics.d(values, "values");
        d dVar = new d();
        for (Map.Entry entry : values.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add((String) list.get(i10));
            }
            dVar.put(str, arrayList);
        }
        this.f10348c = dVar;
    }

    @Override // Mi.o
    public final Set d() {
        Set entrySet = this.f10348c.entrySet();
        Intrinsics.d(entrySet, "<this>");
        Set unmodifiableSet = Collections.unmodifiableSet(entrySet);
        Intrinsics.c(unmodifiableSet, "unmodifiableSet(...)");
        return unmodifiableSet;
    }

    @Override // Mi.o
    public final void e(Function2 function2) {
        for (Map.Entry entry : this.f10348c.entrySet()) {
            function2.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (true != oVar.f()) {
            return false;
        }
        return Intrinsics.areEqual(d(), oVar.d());
    }

    @Override // Mi.o
    public final boolean f() {
        return true;
    }

    @Override // Mi.o
    public final boolean g() {
        return ((List) this.f10348c.get("Content-Encoding")) != null;
    }

    @Override // Mi.o
    public final String get(String str) {
        List list = (List) this.f10348c.get(str);
        if (list != null) {
            return (String) CollectionsKt.L(list);
        }
        return null;
    }

    public final int hashCode() {
        Set d7 = d();
        return d7.hashCode() + (Boolean.hashCode(true) * 961);
    }

    @Override // Mi.o
    public final boolean isEmpty() {
        return this.f10348c.isEmpty();
    }
}
