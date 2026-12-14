package S;

import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class d extends b {

    /* renamed from: b, reason: collision with root package name */
    public final String f14620b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14621c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f14622d;

    public d(Object obj, String str, int i10, Function1 function1) {
        super(obj);
        this.f14620b = str;
        this.f14621c = i10;
        this.f14622d = function1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextContextMenuItem(key=");
        sb2.append(this.f14617a);
        sb2.append(", label=\"");
        sb2.append(this.f14620b);
        sb2.append("\", leadingIcon=");
        return j0.f.j(sb2, this.f14621c, ')');
    }
}
