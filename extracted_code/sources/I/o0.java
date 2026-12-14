package I;

import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class o0 implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f6857a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f6858b;

    public o0(U u, String str) {
        this.f6857a = str;
        this.f6858b = androidx.compose.runtime.d.j(u);
    }

    @Override // I.p0
    public final int a(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        return e().f6767a;
    }

    @Override // I.p0
    public final int b(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        return e().f6769c;
    }

    @Override // I.p0
    public final int c(InterfaceC4633e interfaceC4633e) {
        return e().f6770d;
    }

    @Override // I.p0
    public final int d(InterfaceC4633e interfaceC4633e) {
        return e().f6768b;
    }

    public final U e() {
        return (U) ((H0) this.f6858b).getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o0) {
            return Intrinsics.areEqual(e(), ((o0) obj).e());
        }
        return false;
    }

    public final void f(U u) {
        ((H0) this.f6858b).setValue(u);
    }

    public final int hashCode() {
        return this.f6857a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6857a);
        sb2.append("(left=");
        sb2.append(e().f6767a);
        sb2.append(", top=");
        sb2.append(e().f6768b);
        sb2.append(", right=");
        sb2.append(e().f6769c);
        sb2.append(", bottom=");
        return j0.f.j(sb2, e().f6770d, ')');
    }
}
