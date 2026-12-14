package V9;

import A0.C0076u;
import A0.Q;
import P.X;
import aa.C1136b;
import androidx.recyclerview.widget.LinearLayoutManager;
import d1.M;
import i1.C3643F;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class g implements L8.a {

    /* renamed from: a, reason: collision with root package name */
    public final L8.a f16920a;

    public g(L8.a textLabelStyleMapper) {
        Intrinsics.d(textLabelStyleMapper, "textLabelStyleMapper");
        this.f16920a = textLabelStyleMapper;
    }

    @Override // L8.a
    public final Object a(Object obj) {
        Z9.f from = (Z9.f) obj;
        Intrinsics.d(from, "from");
        boolean z5 = from.m;
        Z9.h hVar = from.f19205a;
        M N4 = Ol.d.N(hVar, false);
        int i10 = hVar.f19228g;
        String str = from.f19209e;
        Integer num = from.f19210f;
        Z9.h hVar2 = from.f19211g;
        C4557b c4557b = new C4557b(true, -1337999486, new R9.f(str, num, hVar2, true, this));
        String str2 = from.f19206b;
        Integer num2 = from.f19207c;
        Z9.h hVar3 = from.f19208d;
        C4557b c4557b2 = new C4557b(true, -1337999486, new R9.f(str2, num2, hVar3, false, this));
        Z9.e eVar = from.f19212h;
        Q U10 = Mj.a.U(eVar.f19199a, eVar.f19200b);
        long d7 = A0.M.d(hVar.f19226e);
        long d8 = A0.M.d(hVar3.f19226e);
        long j10 = eVar.f19201c;
        long d10 = A0.M.d(j10);
        long d11 = A0.M.d(hVar2.f19226e);
        long d12 = A0.M.d(hVar2.f19226e);
        long d13 = A0.M.d(j10);
        long d14 = A0.M.d(eVar.f19202d);
        long d15 = A0.M.d(eVar.f19203e);
        long d16 = A0.M.d(eVar.f19204f);
        W9.f fVar = new W9.f(new C0076u(d7), new C0076u(d8), new C0076u(d10), new C0076u(d11), new C0076u(d12), new C0076u(d13), new C0076u(d14), new C0076u(d15), new C0076u(d16), A0.M.d(from.f19216l), null, null, null, null);
        return new C1136b(androidx.compose.foundation.layout.c.f20740a, z5, false, N4, c4557b, c4557b2, C3643F.f46578a, from.f19215k, X.f11743a, true, i10, LinearLayoutManager.INVALID_OFFSET, U10, fVar);
    }
}
