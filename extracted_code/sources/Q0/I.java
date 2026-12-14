package Q0;

import S0.C0859b0;
import android.os.Handler;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import h0.AbstractC3510v;
import h0.C3483f0;
import h0.C3513y;
import h0.EnumC3485g0;
import h0.H0;
import h0.InterfaceC3490j;
import j0.C3901b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import r0.AbstractC4681f;
import y.C5249G;
import y.C5252J;
import y.C5253K;

/* loaded from: classes3.dex */
public final class I implements InterfaceC3490j {

    /* renamed from: a, reason: collision with root package name */
    public final LayoutNode f12561a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC3510v f12562b;

    /* renamed from: c, reason: collision with root package name */
    public q0 f12563c;

    /* renamed from: d, reason: collision with root package name */
    public int f12564d;

    /* renamed from: e, reason: collision with root package name */
    public int f12565e;

    /* renamed from: f, reason: collision with root package name */
    public final C5252J f12566f;

    /* renamed from: g, reason: collision with root package name */
    public final C5252J f12567g;

    /* renamed from: h, reason: collision with root package name */
    public final D f12568h;

    /* renamed from: i, reason: collision with root package name */
    public final A f12569i;

    /* renamed from: j, reason: collision with root package name */
    public final C5252J f12570j;

    /* renamed from: k, reason: collision with root package name */
    public final p0 f12571k;

    /* renamed from: l, reason: collision with root package name */
    public final C5252J f12572l;
    public final j0.e m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f12573o;

    /* renamed from: p, reason: collision with root package name */
    public final String f12574p;

    public I(LayoutNode layoutNode, q0 q0Var) {
        this.f12561a = layoutNode;
        this.f12563c = q0Var;
        long[] jArr = y.S.f57898a;
        this.f12566f = new C5252J();
        this.f12567g = new C5252J();
        this.f12568h = new D(this);
        this.f12569i = new A(this);
        this.f12570j = new C5252J();
        this.f12571k = new p0();
        this.f12572l = new C5252J();
        this.m = new j0.e(new Object[16]);
        this.f12574p = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void c(B b7) {
        C5253K c5253k;
        C3483f0 c3483f0 = b7.f12537f;
        if (c3483f0 != null) {
            c3483f0.f45805h.set(EnumC3485g0.f45811b);
            p0.i iVar = c3483f0.f45807j;
            if (iVar.f53797d.h()) {
                c5253k = iVar.f53797d;
                C5253K c5253k2 = y.T.f57899a;
                iVar.f53797d = new C5253K();
                iVar.f53796c.g();
            } else {
                c5253k = null;
            }
            iVar.b();
            C3513y c3513y = c3483f0.f45798a;
            c3513y.f46004q = null;
            if (c5253k != null) {
                c3513y.u.f53804k = c5253k;
                c3513y.f46009w = 2;
            }
            b7.f12537f = null;
            C3513y c3513y2 = b7.f12534c;
            if (c3513y2 != null) {
                c3513y2.m();
            }
            b7.f12534c = null;
        }
    }

    @Override // h0.InterfaceC3490j
    public final void a() {
        f(true);
    }

    @Override // h0.InterfaceC3490j
    public final void b() {
        C3513y c3513y;
        LayoutNode layoutNode = this.f12561a;
        layoutNode.f20963p = true;
        C5252J c5252j = this.f12566f;
        Object[] objArr = c5252j.f57872c;
        long[] jArr = c5252j.f57870a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && (c3513y = ((B) objArr[(i10 << 3) + i12]).f12534c) != null) {
                            c3513y.m();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        layoutNode.U();
        Unit unit = Unit.INSTANCE;
        layoutNode.f20963p = false;
        c5252j.a();
        this.f12567g.a();
        this.f12573o = 0;
        this.n = 0;
        this.f12570j.a();
        e();
    }

    public final void d(int i10) {
        boolean z5;
        boolean z6 = false;
        this.n = 0;
        List n = this.f12561a.n();
        C3901b c3901b = (C3901b) n;
        int i11 = (((j0.e) c3901b.f49727b).f49737c - this.f12573o) - 1;
        if (i10 <= i11) {
            this.f12571k.clear();
            if (i10 <= i11) {
                int i12 = i10;
                while (true) {
                    Object g8 = this.f12566f.g((LayoutNode) c3901b.get(i12));
                    Intrinsics.checkNotNull(g8);
                    ((C5249G) this.f12571k.f12653b).a(((B) g8).f12532a);
                    if (i12 == i11) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.f12563c.g(this.f12571k);
            AbstractC4681f j10 = C4430a.j();
            Function1 e10 = j10 != null ? j10.e() : null;
            AbstractC4681f n3 = C4430a.n(j10);
            z5 = false;
            while (i11 >= i10) {
                try {
                    LayoutNode layoutNode = (LayoutNode) ((C3901b) n).get(i11);
                    Object g9 = this.f12566f.g(layoutNode);
                    Intrinsics.checkNotNull(g9);
                    B b7 = (B) g9;
                    Object obj = b7.f12532a;
                    if (((C5249G) this.f12571k.f12653b).c(obj)) {
                        this.n++;
                        if (((Boolean) ((H0) b7.f12538g).getValue()).booleanValue()) {
                            S0.O o3 = layoutNode.f20939F;
                            C0859b0 c0859b0 = o3.f14690p;
                            S0.I i13 = S0.I.f14659c;
                            c0859b0.f14768l = i13;
                            S0.X x10 = o3.f14691q;
                            if (x10 != null) {
                                x10.f14724j = i13;
                            }
                            h(b7, false);
                            if (b7.f12539h) {
                                z5 = true;
                            }
                        }
                    } else {
                        LayoutNode layoutNode2 = this.f12561a;
                        layoutNode2.f20963p = true;
                        this.f12566f.k(layoutNode);
                        C3513y c3513y = b7.f12534c;
                        if (c3513y != null) {
                            c3513y.m();
                        }
                        this.f12561a.V(i11, 1);
                        Unit unit = Unit.INSTANCE;
                        layoutNode2.f20963p = false;
                    }
                    this.f12567g.k(obj);
                    i11--;
                } catch (Throwable th2) {
                    C4430a.r(j10, n3, e10);
                    throw th2;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            C4430a.r(j10, n3, e10);
        } else {
            z5 = false;
        }
        if (z5) {
            synchronized (r0.n.f54460c) {
                C5253K c5253k = r0.n.f54467j.f54432h;
                if (c5253k != null) {
                    if (c5253k.h()) {
                        z6 = true;
                    }
                }
            }
            if (z6) {
                r0.n.a();
            }
        }
        e();
    }

    public final void e() {
        int i10 = ((j0.e) ((C3901b) this.f12561a.n()).f49727b).f49737c;
        C5252J c5252j = this.f12566f;
        if (c5252j.f57874e != i10) {
            P0.a.a("Inconsistency between the count of nodes tracked by the state (" + c5252j.f57874e + ") and the children count on the SubcomposeLayout (" + i10 + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i10 - this.n) - this.f12573o < 0) {
            StringBuilder l10 = j0.f.l(i10, "Incorrect state. Total children ", ". Reusable children ");
            l10.append(this.n);
            l10.append(". Precomposed children ");
            l10.append(this.f12573o);
            P0.a.a(l10.toString());
        }
        C5252J c5252j2 = this.f12570j;
        if (c5252j2.f57874e == this.f12573o) {
            return;
        }
        P0.a.a("Incorrect state. Precomposed children " + this.f12573o + ". Map size " + c5252j2.f57874e);
    }

    public final void f(boolean z5) {
        this.f12573o = 0;
        this.f12570j.a();
        List n = this.f12561a.n();
        int i10 = ((j0.e) ((C3901b) n).f49727b).f49737c;
        if (this.n != i10) {
            this.n = i10;
            AbstractC4681f j10 = C4430a.j();
            Function1 e10 = j10 != null ? j10.e() : null;
            AbstractC4681f n3 = C4430a.n(j10);
            for (int i11 = 0; i11 < i10; i11++) {
                try {
                    LayoutNode layoutNode = (LayoutNode) ((C3901b) n).get(i11);
                    B b7 = (B) this.f12566f.g(layoutNode);
                    if (b7 != null && ((Boolean) ((H0) b7.f12538g).getValue()).booleanValue()) {
                        S0.O o3 = layoutNode.f20939F;
                        C0859b0 c0859b0 = o3.f14690p;
                        S0.I i12 = S0.I.f14659c;
                        c0859b0.f14768l = i12;
                        S0.X x10 = o3.f14691q;
                        if (x10 != null) {
                            x10.f14724j = i12;
                        }
                        h(b7, z5);
                        b7.f12532a = j0.f12628a;
                    }
                } catch (Throwable th2) {
                    C4430a.r(j10, n3, e10);
                    throw th2;
                }
            }
            Unit unit = Unit.INSTANCE;
            C4430a.r(j10, n3, e10);
            this.f12567g.a();
        }
        e();
    }

    public final void g(int i10, int i11) {
        LayoutNode layoutNode = this.f12561a;
        layoutNode.f20963p = true;
        layoutNode.N(i10, i11, 1);
        Unit unit = Unit.INSTANCE;
        layoutNode.f20963p = false;
    }

    public final void h(B b7, boolean z5) {
        C3513y c3513y;
        if (z5 || !b7.f12539h) {
            b7.f12538g = androidx.compose.runtime.d.j(Boolean.FALSE);
        } else {
            ((H0) b7.f12538g).setValue(Boolean.FALSE);
        }
        if (b7.f12537f != null) {
            c(b7);
            return;
        }
        if (z5) {
            C3513y c3513y2 = b7.f12534c;
            if (c3513y2 != null) {
                c3513y2.l();
                return;
            }
            return;
        }
        S0.r0 outOfFrameExecutor = S0.N.a(this.f12561a).getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            if (b7.f12539h || (c3513y = b7.f12534c) == null) {
                return;
            }
            c3513y.l();
            return;
        }
        A.D d7 = new A.D(14, b7);
        Handler handler = ((AndroidComposeView) outOfFrameExecutor).getHandler();
        if (handler == null) {
            throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
        }
        handler.postAtFrontOfQueue(new A2.b(17, d7));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00f6 A[Catch: all -> 0x00c6, TryCatch #1 {all -> 0x00c6, blocks: (B:56:0x00af, B:59:0x00bb, B:64:0x00e6, B:66:0x00f6, B:68:0x010a, B:70:0x010e, B:71:0x0146, B:74:0x011b, B:75:0x0126, B:77:0x012a, B:78:0x0143, B:79:0x00f9, B:82:0x00cb, B:84:0x00d9, B:85:0x0152, B:86:0x015c), top: B:55:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010a A[Catch: all -> 0x00c6, TryCatch #1 {all -> 0x00c6, blocks: (B:56:0x00af, B:59:0x00bb, B:64:0x00e6, B:66:0x00f6, B:68:0x010a, B:70:0x010e, B:71:0x0146, B:74:0x011b, B:75:0x0126, B:77:0x012a, B:78:0x0143, B:79:0x00f9, B:82:0x00cb, B:84:0x00d9, B:85:0x0152, B:86:0x015c), top: B:55:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0126 A[Catch: all -> 0x00c6, TryCatch #1 {all -> 0x00c6, blocks: (B:56:0x00af, B:59:0x00bb, B:64:0x00e6, B:66:0x00f6, B:68:0x010a, B:70:0x010e, B:71:0x0146, B:74:0x011b, B:75:0x0126, B:77:0x012a, B:78:0x0143, B:79:0x00f9, B:82:0x00cb, B:84:0x00d9, B:85:0x0152, B:86:0x015c), top: B:55:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9 A[Catch: all -> 0x00c6, TryCatch #1 {all -> 0x00c6, blocks: (B:56:0x00af, B:59:0x00bb, B:64:0x00e6, B:66:0x00f6, B:68:0x010a, B:70:0x010e, B:71:0x0146, B:74:0x011b, B:75:0x0126, B:77:0x012a, B:78:0x0143, B:79:0x00f9, B:82:0x00cb, B:84:0x00d9, B:85:0x0152, B:86:0x015c), top: B:55:0x00af }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(androidx.compose.ui.node.LayoutNode r12, java.lang.Object r13, boolean r14, kotlin.jvm.functions.Function2 r15) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q0.I.i(androidx.compose.ui.node.LayoutNode, java.lang.Object, boolean, kotlin.jvm.functions.Function2):void");
    }

    public final LayoutNode j(Object obj) {
        C5252J c5252j;
        int i10;
        if (this.n == 0) {
            return null;
        }
        C3901b c3901b = (C3901b) this.f12561a.n();
        int i11 = ((j0.e) c3901b.f49727b).f49737c - this.f12573o;
        int i12 = i11 - this.n;
        int i13 = i11 - 1;
        int i14 = i13;
        while (true) {
            c5252j = this.f12566f;
            if (i14 < i12) {
                i10 = -1;
                break;
            }
            Object g8 = c5252j.g((LayoutNode) c3901b.get(i14));
            Intrinsics.checkNotNull(g8);
            if (Intrinsics.areEqual(((B) g8).f12532a, obj)) {
                i10 = i14;
                break;
            }
            i14--;
        }
        if (i10 == -1) {
            while (i13 >= i12) {
                Object g9 = c5252j.g((LayoutNode) c3901b.get(i13));
                Intrinsics.checkNotNull(g9);
                B b7 = (B) g9;
                Object obj2 = b7.f12532a;
                if (obj2 == j0.f12628a || this.f12563c.s(obj, obj2)) {
                    b7.f12532a = obj;
                    i14 = i13;
                    i10 = i14;
                    break;
                }
                i13--;
            }
            i14 = i13;
        }
        if (i10 == -1) {
            return null;
        }
        if (i14 != i12) {
            g(i14, i12);
        }
        this.n--;
        LayoutNode layoutNode = (LayoutNode) c3901b.get(i12);
        Object g10 = c5252j.g(layoutNode);
        Intrinsics.checkNotNull(g10);
        B b8 = (B) g10;
        b8.f12538g = androidx.compose.runtime.d.j(Boolean.TRUE);
        b8.f12536e = true;
        b8.f12535d = true;
        return layoutNode;
    }
}
