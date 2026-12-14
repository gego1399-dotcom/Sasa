package i1;

import Ak.C0111h;
import androidx.room.I;
import d1.C2836g;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3645a implements InterfaceC3651g {

    /* renamed from: a, reason: collision with root package name */
    public final C2836g f46579a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46580b;

    public C3645a(C2836g c2836g, int i10) {
        this.f46579a = c2836g;
        this.f46580b = i10;
    }

    @Override // i1.InterfaceC3651g
    public final void a(C2.r rVar) {
        int i10 = rVar.f2374d;
        C2836g c2836g = this.f46579a;
        if (i10 != -1) {
            rVar.h(i10, rVar.f2375e, c2836g.f41673b);
        } else {
            rVar.h(rVar.f2372b, rVar.f2373c, c2836g.f41673b);
        }
        int i11 = rVar.f2372b;
        int i12 = rVar.f2373c;
        int i13 = i11 == i12 ? i12 : -1;
        int i14 = this.f46580b;
        int U10 = I.U(i14 > 0 ? (i13 + i14) - 1 : (i13 + i14) - c2836g.f41673b.length(), 0, ((C0111h) rVar.f2376f).l());
        rVar.j(U10, U10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3645a)) {
            return false;
        }
        C3645a c3645a = (C3645a) obj;
        return Intrinsics.areEqual(this.f46579a.f41673b, c3645a.f46579a.f41673b) && this.f46580b == c3645a.f46580b;
    }

    public final int hashCode() {
        return (this.f46579a.f41673b.hashCode() * 31) + this.f46580b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CommitTextCommand(text='");
        sb2.append(this.f46579a.f41673b);
        sb2.append("', newCursorPosition=");
        return j0.f.j(sb2, this.f46580b, ')');
    }

    public C3645a(String str, int i10) {
        this(new C2836g(str), i10);
    }
}
