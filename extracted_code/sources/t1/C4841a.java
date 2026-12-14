package t1;

import Q0.j0;
import R1.AbstractC0752d0;
import R1.H0;
import R1.m0;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: t1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4841a extends AbstractC0752d0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55012c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f55013d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4841a(ViewGroup viewGroup, int i10) {
        super(1);
        this.f55012c = i10;
        this.f55013d = viewGroup;
    }

    @Override // R1.AbstractC0752d0
    public final H0 f(H0 h02, List list) {
        switch (this.f55012c) {
            case 0:
                return ((q) this.f55013d).f(h02);
            default:
                u1.n nVar = (u1.n) this.f55013d;
                if (nVar.f55337l) {
                    return h02;
                }
                View childAt = nVar.getChildAt(0);
                int max = Math.max(0, childAt.getLeft());
                int max2 = Math.max(0, childAt.getTop());
                int max3 = Math.max(0, nVar.getWidth() - childAt.getRight());
                int max4 = Math.max(0, nVar.getHeight() - childAt.getBottom());
                return (max == 0 && max2 == 0 && max3 == 0 && max4 == 0) ? h02 : h02.f13098a.r(max, max2, max3, max4);
        }
    }

    @Override // R1.AbstractC0752d0
    public final io.sentry.internal.debugmeta.b g(m0 m0Var, io.sentry.internal.debugmeta.b bVar) {
        switch (this.f55012c) {
            case 0:
                androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) ((q) this.f55013d).f55055y.f20938E.f14817d;
                if (!aVar.f21001R.n) {
                    return bVar;
                }
                long g8 = q1.o.g(aVar.O(0L));
                int i10 = (int) (g8 >> 32);
                if (i10 < 0) {
                    i10 = 0;
                }
                int i11 = (int) (g8 & 4294967295L);
                if (i11 < 0) {
                    i11 = 0;
                }
                long g9 = j0.h(aVar).g();
                int i12 = (int) (g9 >> 32);
                int i13 = (int) (g9 & 4294967295L);
                long j10 = aVar.f12599c;
                long g10 = q1.o.g(aVar.O((Float.floatToRawIntBits((int) (j10 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j10 & 4294967295L)) & 4294967295L)));
                int i14 = i12 - ((int) (g10 >> 32));
                if (i14 < 0) {
                    i14 = 0;
                }
                int i15 = i13 - ((int) (4294967295L & g10));
                int i16 = i15 >= 0 ? i15 : 0;
                if (i10 == 0 && i11 == 0 && i14 == 0 && i16 == 0) {
                    return bVar;
                }
                return new io.sentry.internal.debugmeta.b(21, h.e((I1.b) bVar.f49152b, i10, i11, i14, i16), h.e((I1.b) bVar.f49153c, i10, i11, i14, i16));
            default:
                u1.n nVar = (u1.n) this.f55013d;
                if (nVar.f55337l) {
                    return bVar;
                }
                View childAt = nVar.getChildAt(0);
                int max = Math.max(0, childAt.getLeft());
                int max2 = Math.max(0, childAt.getTop());
                int max3 = Math.max(0, nVar.getWidth() - childAt.getRight());
                int max4 = Math.max(0, nVar.getHeight() - childAt.getBottom());
                if (max == 0 && max2 == 0 && max3 == 0 && max4 == 0) {
                    return bVar;
                }
                I1.b c2 = I1.b.c(max, max2, max3, max4);
                int i17 = c2.f6917a;
                I1.b bVar2 = (I1.b) bVar.f49152b;
                int i18 = c2.f6918b;
                int i19 = c2.f6919c;
                int i20 = c2.f6920d;
                return new io.sentry.internal.debugmeta.b(21, H0.e(bVar2, i17, i18, i19, i20), H0.e((I1.b) bVar.f49153c, i17, i18, i19, i20));
        }
    }
}
