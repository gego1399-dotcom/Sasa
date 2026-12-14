package androidx.compose.ui.node;

import A0.C0065i;
import A0.C0076u;
import A0.InterfaceC0074s;
import A0.M;
import Q0.C0707m;
import Q0.b0;
import S0.C0859b0;
import S0.C0888x;
import S0.F0;
import S0.G;
import S0.I;
import S0.L;
import S0.N;
import S0.T;
import S0.u0;
import Y.i;
import androidx.recyclerview.widget.LinearLayoutManager;
import j0.e;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class a extends NodeCoordinator {

    /* renamed from: T, reason: collision with root package name */
    public static final C0065i f21000T;

    /* renamed from: R, reason: collision with root package name */
    public final F0 f21001R;

    /* renamed from: S, reason: collision with root package name */
    public C0888x f21002S;

    static {
        C0065i g8 = M.g();
        int i10 = C0076u.f327i;
        g8.i(C0076u.f323e);
        g8.o(1.0f);
        g8.p(1);
        f21000T = g8;
    }

    public a(LayoutNode layoutNode) {
        super(layoutNode);
        F0 f02 = new F0();
        f02.f55001d = 0;
        this.f21001R = f02;
        f02.f55005h = this;
        this.f21002S = layoutNode.f20956g != null ? new C0888x(this) : null;
    }

    @Override // Q0.L
    public final int E(int i10) {
        i u = this.f20990p.u();
        Q0.M K02 = u.K0();
        LayoutNode layoutNode = (LayoutNode) u.f18534a;
        return K02.d(layoutNode.getOuterCoordinator$ui_release(), layoutNode.m(), i10);
    }

    @Override // Q0.L
    public final int I(int i10) {
        i u = this.f20990p.u();
        Q0.M K02 = u.K0();
        LayoutNode layoutNode = (LayoutNode) u.f18534a;
        return K02.j(layoutNode.getOuterCoordinator$ui_release(), layoutNode.m(), i10);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void K0() {
        if (this.f21002S == null) {
            this.f21002S = new C0888x(this);
        }
    }

    @Override // Q0.L
    public final b0 L(long j10) {
        e0(j10);
        LayoutNode layoutNode = this.f20990p;
        e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            ((LayoutNode) objArr[i11]).f20939F.f14690p.f14768l = I.f14659c;
        }
        i1(layoutNode.f20968v.f(this, layoutNode.m(), j10));
        a1();
        return this;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final T N0() {
        return this.f21002S;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final AbstractC4836q P0() {
        return this.f21001R;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r6v10, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // androidx.compose.ui.node.NodeCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V0(S0.C0864e r19, long r20, S0.C0887w r22, int r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.a.V0(S0.e, long, S0.w, int, boolean):void");
    }

    @Override // Q0.b0
    public final void Z(long j10, float f6, Function1 function1) {
        f1(j10, f6, function1);
        if (this.f21011j) {
            return;
        }
        this.f20990p.f20939F.f14690p.s0();
    }

    @Override // Q0.L
    public final int b(int i10) {
        i u = this.f20990p.u();
        Q0.M K02 = u.K0();
        LayoutNode layoutNode = (LayoutNode) u.f18534a;
        return K02.e(layoutNode.getOuterCoordinator$ui_release(), layoutNode.m(), i10);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void e1(InterfaceC0074s interfaceC0074s, D0.c cVar) {
        LayoutNode layoutNode = this.f20990p;
        u0 a2 = N.a(layoutNode);
        e z5 = layoutNode.z();
        Object[] objArr = z5.f49735a;
        int i10 = z5.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            if (layoutNode2.K()) {
                layoutNode2.i(interfaceC0074s, cVar);
            }
        }
        if (a2.getShowLayoutBounds()) {
            long j10 = this.f12599c;
            interfaceC0074s.o(0.5f, 0.5f, ((int) (j10 >> 32)) - 0.5f, ((int) (j10 & 4294967295L)) - 0.5f, f21000T);
        }
    }

    @Override // androidx.compose.ui.node.c
    public final int k0(C0707m c0707m) {
        C0888x c0888x = this.f21002S;
        if (c0888x != null) {
            return c0888x.k0(c0707m);
        }
        C0859b0 c0859b0 = this.f20990p.f20939F.f14690p;
        L l10 = c0859b0.f14777x;
        if (!c0859b0.m) {
            if (c0859b0.f14762f.f14680d == G.f14644a) {
                l10.f14669f = true;
                if (l10.f14665b) {
                    c0859b0.f14775v = true;
                    c0859b0.f14776w = true;
                }
            } else {
                l10.f14670g = true;
            }
        }
        c0859b0.C().f21012k = true;
        c0859b0.r();
        c0859b0.C().f21012k = false;
        Integer num = (Integer) l10.f14672i.get(c0707m);
        return num != null ? num.intValue() : LinearLayoutManager.INVALID_OFFSET;
    }

    @Override // Q0.L
    public final int x(int i10) {
        i u = this.f20990p.u();
        Q0.M K02 = u.K0();
        LayoutNode layoutNode = (LayoutNode) u.f18534a;
        return K02.c(layoutNode.getOuterCoordinator$ui_release(), layoutNode.m(), i10);
    }
}
