package androidx.compose.ui.draw;

import A.J;
import A.s0;
import A0.C0070n;
import C0.b;
import Q0.L;
import Q0.N;
import Q0.O;
import Q0.b0;
import Q0.g0;
import Q0.j0;
import S0.C;
import S0.InterfaceC0883s;
import S0.M;
import androidx.compose.ui.node.c;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.collections.t;
import q1.AbstractC4632d;
import q1.C4631c;
import t0.AbstractC4836q;
import t0.InterfaceC4824e;
import z0.C5367e;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/draw/PainterNode;", "LS0/C;", "Lt0/q;", "LS0/s;", "LF0/a;", "painter", "LF0/a;", "K0", "()LF0/a;", "P0", "(LF0/a;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class PainterNode extends AbstractC4836q implements C, InterfaceC0883s {

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC4824e f20876o;

    /* renamed from: p, reason: collision with root package name */
    public float f20877p;
    private F0.a painter;

    /* renamed from: q, reason: collision with root package name */
    public C0070n f20878q;

    public PainterNode(F0.a aVar, InterfaceC4824e interfaceC4824e, float f6, C0070n c0070n) {
        this.painter = aVar;
        this.f20876o = interfaceC4824e;
        this.f20877p = f6;
        this.f20878q = c0070n;
    }

    public static boolean M0(long j10) {
        return !C5367e.a(j10, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean N0(long j10) {
        return !C5367e.a(j10, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // S0.C
    public final int C(c cVar, L l10, int i10) {
        if (!L0()) {
            return l10.E(i10);
        }
        long O02 = O0(AbstractC4632d.b(0, i10, 7));
        return Math.max(C4631c.j(O02), l10.E(i10));
    }

    @Override // S0.InterfaceC0883s
    public final void I(M m) {
        long j10;
        b bVar = m.f14674a;
        long d7 = this.painter.d();
        long floatToRawIntBits = (Float.floatToRawIntBits(N0(d7) ? Float.intBitsToFloat((int) (d7 >> 32)) : Float.intBitsToFloat((int) (bVar.d() >> 32))) << 32) | (Float.floatToRawIntBits(M0(d7) ? Float.intBitsToFloat((int) (d7 & 4294967295L)) : Float.intBitsToFloat((int) (bVar.d() & 4294967295L))) & 4294967295L);
        if (Float.intBitsToFloat((int) (bVar.d() >> 32)) == BitmapDescriptorFactory.HUE_RED || Float.intBitsToFloat((int) (bVar.d() & 4294967295L)) == BitmapDescriptorFactory.HUE_RED) {
            j10 = 0;
        } else {
            float c2 = j0.c(floatToRawIntBits, bVar.d());
            long floatToRawIntBits2 = (Float.floatToRawIntBits(c2) << 32) | (Float.floatToRawIntBits(c2) & 4294967295L);
            int i10 = g0.f12616a;
            j10 = j0.j(floatToRawIntBits, floatToRawIntBits2);
        }
        long a2 = this.f20876o.a((Math.round(Float.intBitsToFloat((int) (j10 >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (j10 & 4294967295L))) & 4294967295L), (Math.round(Float.intBitsToFloat((int) (bVar.d() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (bVar.d() & 4294967295L))) & 4294967295L), m.getLayoutDirection());
        float f6 = (int) (a2 >> 32);
        float f10 = (int) (a2 & 4294967295L);
        ((s0) bVar.f2201b.f28677b).L(f6, f10);
        try {
            this.painter.c(m, j10, this.f20877p, this.f20878q);
            ((s0) bVar.f2201b.f28677b).L(-f6, -f10);
            m.a();
        } catch (Throwable th2) {
            ((s0) bVar.f2201b.f28677b).L(-f6, -f10);
            throw th2;
        }
    }

    /* renamed from: K0, reason: from getter */
    public final F0.a getPainter() {
        return this.painter;
    }

    public final boolean L0() {
        return this.painter.d() != 9205357640488583168L;
    }

    public final long O0(long j10) {
        boolean z5 = false;
        boolean z6 = C4631c.d(j10) && C4631c.c(j10);
        if (C4631c.f(j10) && C4631c.e(j10)) {
            z5 = true;
        }
        if ((!L0() && z6) || z5) {
            return C4631c.a(j10, C4631c.h(j10), 0, C4631c.g(j10), 0, 10);
        }
        long d7 = this.painter.d();
        int round = N0(d7) ? Math.round(Float.intBitsToFloat((int) (d7 >> 32))) : C4631c.j(j10);
        int round2 = M0(d7) ? Math.round(Float.intBitsToFloat((int) (d7 & 4294967295L))) : C4631c.i(j10);
        int g8 = AbstractC4632d.g(round, j10);
        long floatToRawIntBits = (Float.floatToRawIntBits(AbstractC4632d.f(round2, j10)) & 4294967295L) | (Float.floatToRawIntBits(g8) << 32);
        if (L0()) {
            long floatToRawIntBits2 = (Float.floatToRawIntBits(!N0(this.painter.d()) ? Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.painter.d() >> 32))) << 32) | (Float.floatToRawIntBits(!M0(this.painter.d()) ? Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.painter.d() & 4294967295L))) & 4294967295L);
            if (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) == BitmapDescriptorFactory.HUE_RED || Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) == BitmapDescriptorFactory.HUE_RED) {
                floatToRawIntBits = 0;
            } else {
                long floatToRawIntBits3 = Float.floatToRawIntBits(j0.c(floatToRawIntBits2, floatToRawIntBits));
                int i10 = g0.f12616a;
                floatToRawIntBits = j0.j(floatToRawIntBits2, (Float.floatToRawIntBits(r12) & 4294967295L) | (floatToRawIntBits3 << 32));
            }
        }
        return C4631c.a(j10, AbstractC4632d.g(Math.round(Float.intBitsToFloat((int) (floatToRawIntBits >> 32))), j10), 0, AbstractC4632d.f(Math.round(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))), j10), 0, 10);
    }

    public final void P0(F0.a aVar) {
        this.painter = aVar;
    }

    @Override // S0.C
    public final int W(c cVar, L l10, int i10) {
        if (!L0()) {
            return l10.b(i10);
        }
        long O02 = O0(AbstractC4632d.b(i10, 0, 13));
        return Math.max(C4631c.i(O02), l10.b(i10));
    }

    @Override // S0.C
    public final N c(O o3, L l10, long j10) {
        b0 L10 = l10.L(O0(j10));
        return o3.Q(L10.f12597a, L10.f12598b, t.f50853a, new J(L10, 6));
    }

    @Override // S0.C
    public final int e0(c cVar, L l10, int i10) {
        if (!L0()) {
            return l10.x(i10);
        }
        long O02 = O0(AbstractC4632d.b(i10, 0, 13));
        return Math.max(C4631c.i(O02), l10.x(i10));
    }

    @Override // S0.C
    public final int r(c cVar, L l10, int i10) {
        if (!L0()) {
            return l10.I(i10);
        }
        long O02 = O0(AbstractC4632d.b(0, i10, 7));
        return Math.max(C4631c.j(O02), l10.I(i10));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=true, alignment=" + this.f20876o + ", alpha=" + this.f20877p + ", colorFilter=" + this.f20878q + ')';
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
