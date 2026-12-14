package i0;

import h0.A0;
import h0.AbstractC3508t;
import h0.C3472a;
import h0.InterfaceC3476c;
import h0.z0;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;

/* loaded from: classes3.dex */
public final class u extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final u f46564d = new u(1, 0, 2);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        C3472a c3472a;
        int c2;
        int h6 = hVar.h(0);
        if (a02.n != 0) {
            AbstractC3508t.c("Cannot move a group while inserting");
        }
        if (h6 < 0) {
            AbstractC3508t.c("Parameter offset is out of bounds");
        }
        if (h6 == 0) {
            return;
        }
        int i10 = a02.f45701t;
        int i11 = a02.f45702v;
        int i12 = a02.u;
        int i13 = i10;
        while (h6 > 0) {
            i13 += a02.f45685b[(a02.r(i13) * 5) + 3];
            if (i13 > i12) {
                AbstractC3508t.c("Parameter offset is out of bounds");
            }
            h6--;
        }
        int i14 = a02.f45685b[(a02.r(i13) * 5) + 3];
        int g8 = a02.g(a02.r(a02.f45701t), a02.f45685b);
        int g9 = a02.g(a02.r(i13), a02.f45685b);
        int i15 = i13 + i14;
        int g10 = a02.g(a02.r(i15), a02.f45685b);
        int i16 = g10 - g9;
        a02.w(i16, Math.max(a02.f45701t - 1, 0));
        a02.v(i14);
        int[] iArr = a02.f45685b;
        int r5 = a02.r(i15) * 5;
        ArraysKt.v(a02.r(i10) * 5, r5, iArr, iArr, (i14 * 5) + r5);
        if (i16 > 0) {
            Object[] objArr = a02.f45686c;
            int h10 = a02.h(g9 + i16);
            System.arraycopy(objArr, h10, objArr, g8, a02.h(g10 + i16) - h10);
        }
        int i17 = g9 + i16;
        int i18 = i17 - g8;
        int i19 = a02.f45694k;
        int i20 = a02.f45695l;
        int length = a02.f45686c.length;
        int i21 = a02.m;
        int i22 = i10 + i14;
        int i23 = i10;
        while (i23 < i22) {
            int r6 = a02.r(i23);
            int i24 = i18;
            int[] iArr2 = iArr;
            iArr2[(r6 * 5) + 4] = A0.i(A0.i(a02.g(r6, iArr) - i24, i21 < r6 ? 0 : i19, i20, length), a02.f45694k, a02.f45695l, a02.f45686c.length);
            i23++;
            i18 = i24;
            iArr = iArr2;
            i19 = i19;
        }
        int i25 = i15 + i14;
        int p10 = a02.p();
        int b7 = z0.b(a02.f45687d, i15, p10);
        ArrayList arrayList = new ArrayList();
        if (b7 >= 0) {
            while (b7 < a02.f45687d.size() && (c2 = a02.c((c3472a = (C3472a) a02.f45687d.get(b7)))) >= i15 && c2 < i25) {
                arrayList.add(c3472a);
            }
        }
        int i26 = i10 - i15;
        int size = arrayList.size();
        for (int i27 = 0; i27 < size; i27++) {
            C3472a c3472a2 = (C3472a) arrayList.get(i27);
            int c4 = a02.c(c3472a2) + i26;
            if (c4 >= a02.f45690g) {
                c3472a2.f45780a = -(p10 - c4);
            } else {
                c3472a2.f45780a = c4;
            }
            a02.f45687d.add(z0.b(a02.f45687d, c4, p10), c3472a2);
        }
        if (a02.H(i15, i14)) {
            AbstractC3508t.c("Unexpectedly removed anchors");
        }
        a02.m(i11, a02.u, i10);
        if (i16 > 0) {
            a02.I(i17, i16, i15 - 1);
        }
    }
}
