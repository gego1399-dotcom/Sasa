package F4;

import A.D;
import Rh.C;
import java.math.BigInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class h implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    public static final h f4959f;

    /* renamed from: a, reason: collision with root package name */
    public final int f4960a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4961b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4962c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4963d;

    /* renamed from: e, reason: collision with root package name */
    public final Lazy f4964e = LazyKt.lazy(new D(3, this));

    static {
        new h(0, 0, 0, "");
        f4959f = new h(0, 1, 0, "");
        new h(1, 0, 0, "");
    }

    public h(int i10, int i11, int i12, String str) {
        this.f4960a = i10;
        this.f4961b = i11;
        this.f4962c = i12;
        this.f4963d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h other = (h) obj;
        Intrinsics.d(other, "other");
        Object value = this.f4964e.getValue();
        Intrinsics.c(value, "<get-bigInteger>(...)");
        Object value2 = other.f4964e.getValue();
        Intrinsics.c(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f4960a == hVar.f4960a && this.f4961b == hVar.f4961b && this.f4962c == hVar.f4962c;
    }

    public final int hashCode() {
        return ((((527 + this.f4960a) * 31) + this.f4961b) * 31) + this.f4962c;
    }

    public final String toString() {
        String str = this.f4963d;
        String p10 = !StringsKt.G1(str) ? C.p("-", str) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f4960a);
        sb2.append('.');
        sb2.append(this.f4961b);
        sb2.append('.');
        return C.k(this.f4962c, p10, sb2);
    }
}
