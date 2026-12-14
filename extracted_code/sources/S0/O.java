package S0;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final LayoutNode f14677a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f14678b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14679c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14681e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14682f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14683g;

    /* renamed from: h, reason: collision with root package name */
    public int f14684h;

    /* renamed from: i, reason: collision with root package name */
    public int f14685i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f14686j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f14687k;

    /* renamed from: l, reason: collision with root package name */
    public int f14688l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public int f14689o;

    /* renamed from: q, reason: collision with root package name */
    public X f14691q;

    /* renamed from: d, reason: collision with root package name */
    public G f14680d = G.f14648e;

    /* renamed from: p, reason: collision with root package name */
    public final C0859b0 f14690p = new C0859b0(this);

    public O(LayoutNode layoutNode) {
        this.f14677a = layoutNode;
    }

    public final NodeCoordinator a() {
        return (NodeCoordinator) this.f14677a.f20938E.f14818e;
    }

    public final void b() {
        G g8 = this.f14677a.f20939F.f14680d;
        if (g8 == G.f14646c || g8 == G.f14647d) {
            if (this.f14690p.f14751A) {
                g(true);
            } else {
                f(true);
            }
        }
        if (g8 == G.f14647d) {
            X x10 = this.f14691q;
            if (x10 == null || !x10.u) {
                h(true);
            } else {
                i(true);
            }
        }
    }

    public final void c(long j10) {
        X x10 = this.f14691q;
        if (x10 != null) {
            G g8 = G.f14645b;
            O o3 = x10.f14720f;
            o3.f14680d = g8;
            C0859b0 c0859b0 = o3.f14690p;
            LayoutNode layoutNode = o3.f14677a;
            o3.f14681e = false;
            w0 snapshotObserver = N.a(layoutNode).getSnapshotObserver();
            V v10 = new V(x10, j10);
            snapshotObserver.getClass();
            if (layoutNode.f20956g != null) {
                snapshotObserver.a(layoutNode, snapshotObserver.f14890b, v10);
            } else {
                snapshotObserver.a(layoutNode, snapshotObserver.f14891c, v10);
            }
            o3.f14682f = true;
            o3.f14683g = true;
            if (AbstractC0882q.o(layoutNode)) {
                c0859b0.f14775v = true;
                c0859b0.f14776w = true;
            } else {
                c0859b0.u = true;
            }
            o3.f14680d = G.f14648e;
        }
    }

    public final void d(int i10) {
        int i11 = this.f14688l;
        this.f14688l = i10;
        if ((i11 == 0) != (i10 == 0)) {
            LayoutNode v10 = this.f14677a.v();
            O o3 = v10 != null ? v10.f20939F : null;
            if (o3 != null) {
                if (i10 == 0) {
                    o3.d(o3.f14688l - 1);
                } else {
                    o3.d(o3.f14688l + 1);
                }
            }
        }
    }

    public final void e(int i10) {
        int i11 = this.f14689o;
        this.f14689o = i10;
        if ((i11 == 0) != (i10 == 0)) {
            LayoutNode v10 = this.f14677a.v();
            O o3 = v10 != null ? v10.f20939F : null;
            if (o3 != null) {
                if (i10 == 0) {
                    o3.e(o3.f14689o - 1);
                } else {
                    o3.e(o3.f14689o + 1);
                }
            }
        }
    }

    public final void f(boolean z5) {
        if (this.f14687k != z5) {
            this.f14687k = z5;
            if (z5 && !this.f14686j) {
                d(this.f14688l + 1);
            } else {
                if (z5 || this.f14686j) {
                    return;
                }
                d(this.f14688l - 1);
            }
        }
    }

    public final void g(boolean z5) {
        if (this.f14686j != z5) {
            this.f14686j = z5;
            if (z5 && !this.f14687k) {
                d(this.f14688l + 1);
            } else {
                if (z5 || this.f14687k) {
                    return;
                }
                d(this.f14688l - 1);
            }
        }
    }

    public final void h(boolean z5) {
        if (this.n != z5) {
            this.n = z5;
            if (z5 && !this.m) {
                e(this.f14689o + 1);
            } else {
                if (z5 || this.m) {
                    return;
                }
                e(this.f14689o - 1);
            }
        }
    }

    public final void i(boolean z5) {
        if (this.m != z5) {
            this.m = z5;
            if (z5 && !this.n) {
                e(this.f14689o + 1);
            } else {
                if (z5 || this.n) {
                    return;
                }
                e(this.f14689o - 1);
            }
        }
    }

    public final void j() {
        C0859b0 c0859b0 = this.f14690p;
        O o3 = c0859b0.f14762f;
        Object obj = c0859b0.f14772r;
        LayoutNode layoutNode = this.f14677a;
        if ((obj != null || o3.a().j() != null) && c0859b0.f14771q) {
            c0859b0.f14771q = false;
            c0859b0.f14772r = o3.a().j();
            LayoutNode v10 = layoutNode.v();
            if (v10 != null) {
                LayoutNode.a0(v10, false, 7);
            }
        }
        X x10 = this.f14691q;
        if (x10 != null) {
            O o10 = x10.f14720f;
            if (x10.f14734w == null) {
                T N02 = o10.a().N0();
                Intrinsics.checkNotNull(N02);
                if (N02.f14706p.j() == null) {
                    return;
                }
            }
            if (x10.f14733v) {
                x10.f14733v = false;
                T N03 = o10.a().N0();
                Intrinsics.checkNotNull(N03);
                x10.f14734w = N03.f14706p.j();
                if (AbstractC0882q.o(layoutNode)) {
                    LayoutNode v11 = layoutNode.v();
                    if (v11 != null) {
                        LayoutNode.a0(v11, false, 7);
                        return;
                    }
                    return;
                }
                LayoutNode v12 = layoutNode.v();
                if (v12 != null) {
                    LayoutNode.Y(v12, false, 7);
                }
            }
        }
    }
}
