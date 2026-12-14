package C0;

import A0.InterfaceC0074s;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import q1.t;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC4633e f2196a;

    /* renamed from: b, reason: collision with root package name */
    public t f2197b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC0074s f2198c;

    /* renamed from: d, reason: collision with root package name */
    public long f2199d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f2196a, aVar.f2196a) && this.f2197b == aVar.f2197b && Intrinsics.areEqual(this.f2198c, aVar.f2198c) && C5367e.a(this.f2199d, aVar.f2199d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f2199d) + ((this.f2198c.hashCode() + ((this.f2197b.hashCode() + (this.f2196a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f2196a + ", layoutDirection=" + this.f2197b + ", canvas=" + this.f2198c + ", size=" + ((Object) C5367e.f(this.f2199d)) + ')';
    }
}
