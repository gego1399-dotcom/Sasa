package dc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final List f42109a;

    /* renamed from: b, reason: collision with root package name */
    public final List f42110b;

    /* renamed from: c, reason: collision with root package name */
    public final List f42111c;

    /* renamed from: d, reason: collision with root package name */
    public final List f42112d;

    public g1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f42109a = Collections.unmodifiableList(arrayList);
        this.f42110b = Collections.unmodifiableList(arrayList2);
        this.f42111c = Collections.unmodifiableList(arrayList3);
        this.f42112d = Collections.unmodifiableList(arrayList4);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f42109a);
        String valueOf2 = String.valueOf(this.f42110b);
        String valueOf3 = String.valueOf(this.f42111c);
        String valueOf4 = String.valueOf(this.f42112d);
        StringBuilder sb2 = new StringBuilder(valueOf4.length() + valueOf3.length() + valueOf2.length() + valueOf.length() + 71);
        sb2.append("Positive predicates: ");
        sb2.append(valueOf);
        sb2.append("  Negative predicates: ");
        sb2.append(valueOf2);
        return A.B.r(sb2, "  Add tags: ", valueOf3, "  Remove tags: ", valueOf4);
    }
}
