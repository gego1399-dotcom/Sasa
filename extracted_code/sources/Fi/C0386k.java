package Fi;

import h1.AbstractC3533l;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Fi.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0386k {

    /* renamed from: a, reason: collision with root package name */
    public final String f5229a;

    /* renamed from: b, reason: collision with root package name */
    public final List f5230b;

    /* renamed from: c, reason: collision with root package name */
    public final double f5231c;

    public C0386k(String value, List params) {
        Double d7;
        Object obj;
        String str;
        Double n12;
        Intrinsics.d(value, "value");
        Intrinsics.d(params, "params");
        this.f5229a = value;
        this.f5230b = params;
        Iterator it = params.iterator();
        while (true) {
            d7 = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (Intrinsics.areEqual(((C0387l) obj).f5232a, "q")) {
                    break;
                }
            }
        }
        C0387l c0387l = (C0387l) obj;
        double d8 = 1.0d;
        if (c0387l != null && (str = c0387l.f5233b) != null && (n12 = kotlin.text.p.n1(str)) != null) {
            double doubleValue = n12.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                d7 = n12;
            }
            if (d7 != null) {
                d8 = d7.doubleValue();
            }
        }
        this.f5231c = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0386k)) {
            return false;
        }
        C0386k c0386k = (C0386k) obj;
        return Intrinsics.areEqual(this.f5229a, c0386k.f5229a) && Intrinsics.areEqual(this.f5230b, c0386k.f5230b);
    }

    public final int hashCode() {
        return this.f5230b.hashCode() + (this.f5229a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HeaderValue(value=");
        sb2.append(this.f5229a);
        sb2.append(", params=");
        return AbstractC3533l.k(sb2, this.f5230b, ')');
    }
}
