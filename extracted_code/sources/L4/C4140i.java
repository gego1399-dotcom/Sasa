package l4;

import A.B;
import a.AbstractC1046a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;
import kotlin.text.p;

/* renamed from: l4.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4140i {

    /* renamed from: a, reason: collision with root package name */
    public final String f51273a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f51274b;

    /* renamed from: c, reason: collision with root package name */
    public final List f51275c;

    /* renamed from: d, reason: collision with root package name */
    public final List f51276d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    public C4140i(String name, boolean z5, List columns, List orders) {
        Intrinsics.d(name, "name");
        Intrinsics.d(columns, "columns");
        Intrinsics.d(orders, "orders");
        this.f51273a = name;
        this.f51274b = z5;
        this.f51275c = columns;
        this.f51276d = orders;
        List list = orders;
        if (list.isEmpty()) {
            int size = columns.size();
            list = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                list.add("ASC");
            }
        }
        this.f51276d = (List) list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4140i) {
            C4140i c4140i = (C4140i) obj;
            String str = c4140i.f51273a;
            if (this.f51274b == c4140i.f51274b && Intrinsics.areEqual(this.f51275c, c4140i.f51275c) && Intrinsics.areEqual(this.f51276d, c4140i.f51276d)) {
                String str2 = this.f51273a;
                return p.m1(str2, "index_", false) ? p.m1(str, "index_", false) : Intrinsics.areEqual(str2, str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f51273a;
        return this.f51276d.hashCode() + B.g((((p.m1(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f51274b ? 1 : 0)) * 31, 31, this.f51275c);
    }

    public final String toString() {
        return l.X0(l.Z0("\n            |Index {\n            |   name = '" + this.f51273a + "',\n            |   unique = '" + this.f51274b + "',\n            |   columns = {" + AbstractC1046a.K(this.f51275c) + "\n            |   orders = {" + AbstractC1046a.J(this.f51276d) + "\n            |}\n        "));
    }
}
