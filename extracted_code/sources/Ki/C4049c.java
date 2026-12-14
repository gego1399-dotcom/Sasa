package ki;

import I2.I;
import Rh.J;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Objects;
import ji.h;
import ji.j;

/* renamed from: ki.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4049c extends h {
    @Override // ji.h
    public final void a() {
        I i10 = (I) this.f50112b;
        i10.m0();
        androidx.media3.common.b bVar = i10.f6975W;
        Objects.requireNonNull(bVar);
        int a2 = AbstractC3533l.a(bVar.f21819z);
        int i11 = bVar.u;
        int i12 = bVar.f21815v;
        if (a2 == 2 || a2 == 4) {
            a2 = AbstractC3533l.a(0);
            i11 = i12;
            i12 = i11;
        }
        long K5 = i10.K();
        int e10 = AbstractC3533l.e(a2);
        J j10 = this.f50113c.f50074a;
        ((ArrayList) j10.f14493c).add(new j(K5, i11, i12, e10));
        j10.g0();
    }
}
