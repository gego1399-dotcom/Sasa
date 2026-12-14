package i1;

import Ak.C0111h;
import androidx.room.I;
import d1.C2836g;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class u implements InterfaceC3651g {

    /* renamed from: a, reason: collision with root package name */
    public final C2836g f46633a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46634b;

    public u(String str, int i10) {
        this.f46633a = new C2836g(str);
        this.f46634b = i10;
    }

    @Override // i1.InterfaceC3651g
    public final void a(C2.r rVar) {
        int i10 = rVar.f2374d;
        C2836g c2836g = this.f46633a;
        if (i10 != -1) {
            int i11 = rVar.f2375e;
            String str = c2836g.f41673b;
            String str2 = c2836g.f41673b;
            rVar.h(i10, i11, str);
            if (str2.length() > 0) {
                rVar.i(i10, str2.length() + i10);
            }
        } else {
            int i12 = rVar.f2372b;
            int i13 = rVar.f2373c;
            String str3 = c2836g.f41673b;
            String str4 = c2836g.f41673b;
            rVar.h(i12, i13, str3);
            if (str4.length() > 0) {
                rVar.i(i12, str4.length() + i12);
            }
        }
        int i14 = rVar.f2372b;
        int i15 = rVar.f2373c;
        int i16 = i14 == i15 ? i15 : -1;
        int i17 = this.f46634b;
        int U10 = I.U(i17 > 0 ? (i16 + i17) - 1 : (i16 + i17) - c2836g.f41673b.length(), 0, ((C0111h) rVar.f2376f).l());
        rVar.j(U10, U10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.areEqual(this.f46633a.f41673b, uVar.f46633a.f41673b) && this.f46634b == uVar.f46634b;
    }

    public final int hashCode() {
        return (this.f46633a.f41673b.hashCode() * 31) + this.f46634b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text='");
        sb2.append(this.f46633a.f41673b);
        sb2.append("', newCursorPosition=");
        return j0.f.j(sb2, this.f46634b, ')');
    }
}
