package ok;

import Qk.F;
import com.google.android.gms.stats.CodePackage;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ok.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4536a {

    /* renamed from: a, reason: collision with root package name */
    public final int f53585a;

    /* renamed from: b, reason: collision with root package name */
    public final int f53586b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f53587c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f53588d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f53589e;

    /* renamed from: f, reason: collision with root package name */
    public final F f53590f;

    public C4536a(int i10, int i11, boolean z5, boolean z6, Set set, F f6) {
        AbstractC3533l.p(i10, "howThisTypeIsUsed");
        AbstractC3533l.p(i11, "flexibility");
        this.f53585a = i10;
        this.f53586b = i11;
        this.f53587c = z5;
        this.f53588d = z6;
        this.f53589e = set;
        this.f53590f = f6;
    }

    public static C4536a a(C4536a c4536a, int i10, boolean z5, Set set, F f6, int i11) {
        int i12 = c4536a.f53585a;
        if ((i11 & 2) != 0) {
            i10 = c4536a.f53586b;
        }
        int i13 = i10;
        if ((i11 & 4) != 0) {
            z5 = c4536a.f53587c;
        }
        boolean z6 = z5;
        boolean z10 = c4536a.f53588d;
        if ((i11 & 16) != 0) {
            set = c4536a.f53589e;
        }
        Set set2 = set;
        if ((i11 & 32) != 0) {
            f6 = c4536a.f53590f;
        }
        c4536a.getClass();
        AbstractC3533l.p(i12, "howThisTypeIsUsed");
        AbstractC3533l.p(i13, "flexibility");
        return new C4536a(i12, i13, z6, z10, set2, f6);
    }

    public final C4536a b(int i10) {
        AbstractC3533l.p(i10, "flexibility");
        return a(this, i10, false, null, null, 61);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4536a)) {
            return false;
        }
        C4536a c4536a = (C4536a) obj;
        return Intrinsics.areEqual(c4536a.f53590f, this.f53590f) && c4536a.f53585a == this.f53585a && c4536a.f53586b == this.f53586b && c4536a.f53587c == this.f53587c && c4536a.f53588d == this.f53588d;
    }

    public final int hashCode() {
        F f6 = this.f53590f;
        int hashCode = f6 != null ? f6.hashCode() : 0;
        int d7 = AbstractC3328c.d(this.f53585a) + (hashCode * 31) + hashCode;
        int d8 = AbstractC3328c.d(this.f53586b) + (d7 * 31) + d7;
        int i10 = (d8 * 31) + (this.f53587c ? 1 : 0) + d8;
        return (i10 * 31) + (this.f53588d ? 1 : 0) + i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaTypeAttributes(howThisTypeIsUsed=");
        int i10 = this.f53585a;
        sb2.append(i10 != 1 ? i10 != 2 ? "null" : CodePackage.COMMON : "SUPERTYPE");
        sb2.append(", flexibility=");
        int i11 = this.f53586b;
        sb2.append(i11 != 1 ? i11 != 2 ? i11 != 3 ? "null" : "FLEXIBLE_LOWER_BOUND" : "FLEXIBLE_UPPER_BOUND" : "INFLEXIBLE");
        sb2.append(", isRaw=");
        sb2.append(this.f53587c);
        sb2.append(", isForAnnotationParameter=");
        sb2.append(this.f53588d);
        sb2.append(", visitedTypeParameters=");
        sb2.append(this.f53589e);
        sb2.append(", defaultType=");
        sb2.append(this.f53590f);
        sb2.append(')');
        return sb2.toString();
    }

    public /* synthetic */ C4536a(int i10, boolean z5, boolean z6, Set set, int i11) {
        this(i10, 1, (i11 & 4) != 0 ? false : z5, (i11 & 8) != 0 ? false : z6, (i11 & 16) != 0 ? null : set, null);
    }
}
