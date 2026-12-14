package androidx.compose.ui.node;

import Q0.C0707m;
import Q0.C0709o;
import Q0.InterfaceC0716w;
import Q0.J;
import Q0.N;
import Q0.b0;
import S0.C0;
import S0.C0859b0;
import S0.C0866f;
import S0.G;
import S0.InterfaceC0858b;
import S0.InterfaceC0861c0;
import S0.InterfaceC0865e0;
import S0.J0;
import S0.L;
import S0.P;
import S0.Q;
import S0.S;
import S0.u0;
import S0.w0;
import S0.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.n;
import q1.o;
import q1.r;
import y.C5252J;
import y.C5253K;

/* loaded from: classes3.dex */
public abstract class c extends b0 implements InterfaceC0861c0, InterfaceC0865e0 {

    /* renamed from: o, reason: collision with root package name */
    public static final C0866f f21006o = C0866f.f14788f;

    /* renamed from: f, reason: collision with root package name */
    public P f21007f;

    /* renamed from: g, reason: collision with root package name */
    public Function1 f21008g;

    /* renamed from: h, reason: collision with root package name */
    public y0 f21009h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f21010i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f21011j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f21012k;

    /* renamed from: l, reason: collision with root package name */
    public final J f21013l = new J(0, this);
    public C0 m;
    public C5252J n;

    public static void B0(NodeCoordinator nodeCoordinator) {
        L l10;
        NodeCoordinator nodeCoordinator2 = nodeCoordinator.f20991q;
        LayoutNode layoutNode = nodeCoordinator.f20990p;
        if (!Intrinsics.areEqual(nodeCoordinator2 != null ? nodeCoordinator2.f20990p : null, layoutNode)) {
            layoutNode.f20939F.f14690p.f14777x.f();
            return;
        }
        InterfaceC0858b e10 = layoutNode.f20939F.f14690p.e();
        if (e10 == null || (l10 = ((C0859b0) e10).f14777x) == null) {
            return;
        }
        l10.f();
    }

    public final P A0() {
        P p10 = this.f21007f;
        if (p10 != null) {
            return p10;
        }
        P p11 = new P(this);
        this.f21007f = p11;
        return p11;
    }

    public boolean B() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C0(C5253K c5253k) {
        LayoutNode layoutNode;
        Object[] objArr = c5253k.f57877b;
        long[] jArr = c5253k.f57876a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128 && (layoutNode = (LayoutNode) ((J0) objArr[(i10 << 3) + i12]).get()) != null) {
                        if (B()) {
                            layoutNode.X(false);
                        } else {
                            layoutNode.Z(false);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public abstract void D0();

    @Override // Q0.b0
    public final int V(C0707m c0707m) {
        int k02;
        return (u0() && (k02 = k0(c0707m)) != Integer.MIN_VALUE) ? k02 + ((int) (this.f12601e & 4294967295L)) : LinearLayoutManager.INVALID_OFFSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h0(androidx.compose.ui.node.LayoutNode r32, Q0.C0709o r33) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.c.h0(androidx.compose.ui.node.LayoutNode, Q0.o):void");
    }

    public abstract int k0(C0707m c0707m);

    @Override // Q0.O
    public final N l0(int i10, int i11, Map map, Function1 function1, Function1 function12) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            P0.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new S(i10, i11, map, function1, function12, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0(y0 y0Var, long j10, long j11) {
        boolean z5;
        char c2;
        long j12;
        long j13;
        long j14;
        LayoutNode layoutNode;
        boolean z6;
        int i10;
        char c4;
        long j15;
        w0 snapshotObserver;
        C5252J c5252j = this.n;
        C0 c0 = this.m;
        if (c0 == null) {
            c0 = new C0();
            this.m = c0;
        }
        C0 c02 = c0;
        u0 u0Var = q0().m;
        if (u0Var != null && (snapshotObserver = u0Var.getSnapshotObserver()) != null) {
            snapshotObserver.a(y0Var, f21006o, new Q(this, j10, j11, y0Var));
        }
        boolean B10 = B();
        C5253K c5253k = (C5253K) c02.f14640e;
        C5253K c5253k2 = (C5253K) c02.f14641f;
        int i11 = c02.f14636a;
        for (int i12 = 0; i12 < i11; i12++) {
            byte b7 = ((byte[]) c02.f14639d)[i12];
            if (b7 == 3) {
                C0709o c0709o = ((C0709o[]) c02.f14637b)[i12];
                Intrinsics.checkNotNull(c0709o);
                c5253k2.j(c0709o);
            } else if (b7 != 0 && c5252j != null) {
                C0709o c0709o2 = ((C0709o[]) c02.f14637b)[i12];
                Intrinsics.checkNotNull(c0709o2);
                C5253K c5253k3 = (C5253K) c5252j.k(c0709o2);
                if (c5253k3 != null) {
                    c5253k.k(c5253k3);
                }
            }
        }
        int i13 = c02.f14636a;
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            byte[] bArr = (byte[]) c02.f14639d;
            if (bArr[i15] == 2) {
                i14++;
            } else if (i14 > 0) {
                C0709o[] c0709oArr = (C0709o[]) c02.f14637b;
                c0709oArr[i15 - i14] = c0709oArr[i15];
            }
            bArr[i15] = 2;
        }
        int i16 = c02.f14636a;
        for (int i17 = i16 - i14; i17 < i16; i17++) {
            ((C0709o[]) c02.f14637b)[i17] = null;
        }
        c02.f14636a -= i14;
        c y02 = y0();
        Object[] objArr = c5253k2.f57877b;
        long[] jArr = c5253k2.f57876a;
        int length = jArr.length - 2;
        char c10 = 7;
        long j16 = -9187201950435737472L;
        int i18 = 8;
        if (length >= 0) {
            j13 = 128;
            int i19 = 0;
            while (true) {
                long j17 = jArr[i19];
                j14 = 255;
                if ((((~j17) << c10) & j17 & j16) != j16) {
                    int i20 = 8 - ((~(i19 - length)) >>> 31);
                    int i21 = 0;
                    while (i21 < i20) {
                        if ((j17 & 255) < 128) {
                            c4 = c10;
                            C0709o c0709o3 = (C0709o) objArr[(i19 << 3) + i21];
                            j15 = j16;
                            c cVar = y02 == null ? this : y02;
                            i10 = i18;
                            c cVar2 = cVar;
                            while (true) {
                                C0 c03 = cVar2.m;
                                if (c03 != null) {
                                    z6 = B10;
                                    if (ArraysKt.s((C0709o[]) c03.f14637b, c0709o3)) {
                                        break;
                                    }
                                } else {
                                    z6 = B10;
                                }
                                c y03 = cVar2.y0();
                                if (y03 == null) {
                                    break;
                                }
                                cVar2 = y03;
                                B10 = z6;
                            }
                            C5252J c5252j2 = cVar2.n;
                            C5253K c5253k4 = c5252j2 != null ? (C5253K) c5252j2.k(c0709o3) : null;
                            if (c5253k4 != null) {
                                cVar.C0(c5253k4);
                            }
                        } else {
                            z6 = B10;
                            i10 = i18;
                            c4 = c10;
                            j15 = j16;
                        }
                        j17 >>= i10;
                        i21++;
                        c10 = c4;
                        j16 = j15;
                        i18 = i10;
                        B10 = z6;
                    }
                    z5 = B10;
                    c2 = c10;
                    j12 = j16;
                    if (i20 != i18) {
                        break;
                    }
                } else {
                    z5 = B10;
                    c2 = c10;
                    j12 = j16;
                }
                if (i19 == length) {
                    break;
                }
                i19++;
                c10 = c2;
                j16 = j12;
                B10 = z5;
                i18 = 8;
            }
        } else {
            z5 = B10;
            c2 = 7;
            j12 = -9187201950435737472L;
            j13 = 128;
            j14 = 255;
        }
        c5253k2.b();
        Object[] objArr2 = c5253k.f57877b;
        long[] jArr2 = c5253k.f57876a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i22 = 0;
            while (true) {
                long j18 = jArr2[i22];
                if ((((~j18) << c2) & j18 & j12) != j12) {
                    int i23 = 8 - ((~(i22 - length2)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j18 & j14) < j13 && (layoutNode = (LayoutNode) ((J0) objArr2[(i22 << 3) + i24]).get()) != null) {
                            if (z5) {
                                layoutNode.X(false);
                            } else {
                                layoutNode.Z(false);
                            }
                        }
                        j18 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length2) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        c5253k.b();
    }

    public final void n0(N n) {
        long j10;
        long j11;
        C5252J c5252j = this.n;
        if (!this.f21012k) {
            Function1 c2 = n.c();
            if (c2 != null) {
                boolean z5 = this.f21008g != c2;
                if (z5 || !A0().f14692a) {
                    j10 = 0;
                    j11 = 9223372034707292159L;
                } else {
                    InterfaceC0716w s02 = s0();
                    long g8 = o.g(s02.J(0L));
                    long g9 = s02.g();
                    j11 = g8;
                    j10 = g9;
                    z5 = (n.a(g8, A0().f14693b) && r.a(g9, A0().f14694c)) ? false : true;
                }
                if (z5) {
                    y0 y0Var = this.f21009h;
                    if (y0Var != null) {
                        y0Var.f14899a = n;
                    } else {
                        y0Var = new y0(n, this);
                        this.f21009h = y0Var;
                    }
                    m0(y0Var, j11, j10);
                    this.f21008g = n.c();
                }
            } else if (c5252j != null) {
                Object[] objArr = c5252j.f57872c;
                long[] jArr = c5252j.f57870a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j12 = jArr[i10];
                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j12) < 128) {
                                    C0((C5253K) objArr[(i10 << 3) + i12]);
                                }
                                j12 >>= 8;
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
                c5252j.a();
            }
        }
    }

    @Override // S0.InterfaceC0865e0
    public final void o(boolean z5) {
        c y02 = y0();
        LayoutNode q02 = y02 != null ? y02.q0() : null;
        if (Intrinsics.areEqual(q02, q0())) {
            this.f21010i = z5;
            return;
        }
        if ((q02 != null ? q02.f20939F.f14680d : null) != G.f14646c) {
            if ((q02 != null ? q02.f20939F.f14680d : null) != G.f14647d) {
                return;
            }
        }
        this.f21010i = z5;
    }

    public abstract c p0();

    public abstract LayoutNode q0();

    public abstract InterfaceC0716w s0();

    public abstract boolean u0();

    public abstract N v0();

    public abstract c y0();

    public abstract long z0();
}
