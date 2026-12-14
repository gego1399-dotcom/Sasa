package F;

import B.C0134f;
import Q0.InterfaceC0716w;
import S0.AbstractC0880o;
import S0.AbstractC0882q;
import S0.InterfaceC0878m;
import androidx.compose.ui.node.NodeCoordinator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import z0.C5365c;

/* renamed from: F.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0335h extends AbstractC4836q implements InterfaceC0878m, S0.B {

    /* renamed from: o, reason: collision with root package name */
    public EnumC0338i0 f4666o;

    /* renamed from: p, reason: collision with root package name */
    public final F0 f4667p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4668q;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC0716w f4670s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4671t;
    public boolean u;

    /* renamed from: w, reason: collision with root package name */
    public boolean f4673w;

    /* renamed from: r, reason: collision with root package name */
    public final C0321a f4669r = new C0321a(0);

    /* renamed from: v, reason: collision with root package name */
    public long f4672v = 0;

    public C0335h(EnumC0338i0 enumC0338i0, F0 f02, boolean z5) {
        this.f4666o = enumC0338i0;
        this.f4667p = f02;
        this.f4668q = z5;
    }

    public static final float K0(C0335h c0335h, InterfaceC0327d interfaceC0327d) {
        C5365c c5365c;
        int compare;
        if (q1.r.a(c0335h.f4672v, 0L)) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        j0.e eVar = c0335h.f4669r.f4625a;
        int i10 = eVar.f49737c - 1;
        Object[] objArr = eVar.f49735a;
        if (i10 < objArr.length) {
            c5365c = null;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                C5365c c5365c2 = (C5365c) ((C0333g) objArr[i10]).f4661a.invoke();
                if (c5365c2 != null) {
                    long b7 = c5365c2.b();
                    long k10 = q1.s.k(c0335h.f4672v);
                    int ordinal = c0335h.f4666o.ordinal();
                    if (ordinal == 0) {
                        compare = Float.compare(Float.intBitsToFloat((int) (b7 & 4294967295L)), Float.intBitsToFloat((int) (k10 & 4294967295L)));
                    } else {
                        if (ordinal != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        compare = Float.compare(Float.intBitsToFloat((int) (b7 >> 32)), Float.intBitsToFloat((int) (k10 >> 32)));
                    }
                    if (compare <= 0) {
                        c5365c = c5365c2;
                    } else if (c5365c == null) {
                        c5365c = c5365c2;
                    }
                }
                i10--;
            }
        } else {
            c5365c = null;
        }
        if (c5365c == null) {
            C5365c L02 = c0335h.f4671t ? c0335h.L0() : null;
            if (L02 == null) {
                return BitmapDescriptorFactory.HUE_RED;
            }
            c5365c = L02;
        }
        long k11 = q1.s.k(c0335h.f4672v);
        int ordinal2 = c0335h.f4666o.ordinal();
        if (ordinal2 == 0) {
            float f6 = c5365c.f58661b;
            return interfaceC0327d.a(f6, c5365c.f58663d - f6, Float.intBitsToFloat((int) (k11 & 4294967295L)));
        }
        if (ordinal2 != 1) {
            throw new NoWhenBranchMatchedException();
        }
        float f10 = c5365c.f58660a;
        return interfaceC0327d.a(f10, c5365c.f58662c - f10, Float.intBitsToFloat((int) (k11 >> 32)));
    }

    public final C5365c L0() {
        if (this.n) {
            NodeCoordinator f6 = AbstractC0880o.f(this);
            InterfaceC0716w interfaceC0716w = this.f4670s;
            if (interfaceC0716w != null) {
                if (!interfaceC0716w.f()) {
                    interfaceC0716w = null;
                }
                if (interfaceC0716w != null) {
                    return f6.v(interfaceC0716w, false);
                }
            }
        }
        return null;
    }

    public final boolean M0(C5365c c5365c, long j10) {
        long O02 = O0(c5365c, j10);
        return Math.abs(Float.intBitsToFloat((int) (O02 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (O02 & 4294967295L))) <= 0.5f;
    }

    public final void N0() {
        h0.C c2 = AbstractC0331f.f4657a;
        InterfaceC0327d interfaceC0327d = (InterfaceC0327d) AbstractC0882q.e(this, c2);
        if (this.f4673w) {
            H.b.c("launchAnimation called when previous animation was running");
        }
        ((InterfaceC0327d) AbstractC0882q.e(this, c2)).getClass();
        InterfaceC0327d.f4642a.getClass();
        dl.J.x(y0(), null, dl.H.f42935d, new C0134f(this, new V0(C0325c.f4634b), interfaceC0327d, (Continuation) null, 2), 1);
    }

    public final long O0(C5365c c5365c, long j10) {
        long floatToRawIntBits;
        long j11;
        long k10 = q1.s.k(j10);
        int ordinal = this.f4666o.ordinal();
        if (ordinal == 0) {
            InterfaceC0327d interfaceC0327d = (InterfaceC0327d) AbstractC0882q.e(this, AbstractC0331f.f4657a);
            float f6 = c5365c.f58661b;
            float a2 = interfaceC0327d.a(f6, c5365c.f58663d - f6, Float.intBitsToFloat((int) (k10 & 4294967295L)));
            long floatToRawIntBits2 = Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED);
            floatToRawIntBits = Float.floatToRawIntBits(a2);
            j11 = floatToRawIntBits2 << 32;
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC0327d interfaceC0327d2 = (InterfaceC0327d) AbstractC0882q.e(this, AbstractC0331f.f4657a);
            float f10 = c5365c.f58660a;
            long floatToRawIntBits3 = Float.floatToRawIntBits(interfaceC0327d2.a(f10, c5365c.f58662c - f10, Float.intBitsToFloat((int) (k10 >> 32))));
            floatToRawIntBits = Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED);
            j11 = floatToRawIntBits3 << 32;
        }
        return j11 | (floatToRawIntBits & 4294967295L);
    }

    @Override // S0.B
    public final void i(long j10) {
        int e10;
        C5365c L02;
        long j11 = this.f4672v;
        this.f4672v = j10;
        int ordinal = this.f4666o.ordinal();
        if (ordinal == 0) {
            e10 = Intrinsics.e((int) (j10 & 4294967295L), (int) (4294967295L & j11));
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            e10 = Intrinsics.e((int) (j10 >> 32), (int) (j11 >> 32));
        }
        if (e10 >= 0 || this.f4673w || this.f4671t || (L02 = L0()) == null || !M0(L02, j11)) {
            return;
        }
        this.u = true;
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
