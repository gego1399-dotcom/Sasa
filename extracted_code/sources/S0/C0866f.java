package S0;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import b1.C1427a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import y.C5252J;
import y.C5253K;

/* renamed from: S0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0866f extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0866f f14786d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0866f f14787e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0866f f14788f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0866f f14789g;

    /* renamed from: h, reason: collision with root package name */
    public static final C0866f f14790h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0866f f14791i;

    /* renamed from: j, reason: collision with root package name */
    public static final C0866f f14792j;

    /* renamed from: k, reason: collision with root package name */
    public static final C0866f f14793k;

    /* renamed from: l, reason: collision with root package name */
    public static final C0866f f14794l;
    public static final C0866f m;
    public static final C0866f n;

    /* renamed from: o, reason: collision with root package name */
    public static final C0866f f14795o;

    /* renamed from: p, reason: collision with root package name */
    public static final C0866f f14796p;

    /* renamed from: q, reason: collision with root package name */
    public static final C0866f f14797q;

    /* renamed from: r, reason: collision with root package name */
    public static final C0866f f14798r;

    /* renamed from: s, reason: collision with root package name */
    public static final C0866f f14799s;

    /* renamed from: t, reason: collision with root package name */
    public static final C0866f f14800t;
    public static final C0866f u;

    /* renamed from: v, reason: collision with root package name */
    public static final C0866f f14801v;

    /* renamed from: w, reason: collision with root package name */
    public static final C0866f f14802w;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14803c;

    static {
        int i10 = 1;
        f14786d = new C0866f(i10, 0);
        f14787e = new C0866f(i10, 1);
        f14788f = new C0866f(i10, 2);
        f14789g = new C0866f(i10, 3);
        f14790h = new C0866f(i10, 4);
        f14791i = new C0866f(i10, 5);
        f14792j = new C0866f(i10, 6);
        f14793k = new C0866f(i10, 7);
        f14794l = new C0866f(i10, 8);
        m = new C0866f(i10, 9);
        n = new C0866f(i10, 10);
        f14795o = new C0866f(i10, 11);
        f14796p = new C0866f(i10, 12);
        f14797q = new C0866f(i10, 13);
        f14798r = new C0866f(i10, 14);
        f14799s = new C0866f(i10, 15);
        f14800t = new C0866f(i10, 16);
        u = new C0866f(i10, 17);
        f14801v = new C0866f(i10, 18);
        f14802w = new C0866f(i10, 19);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0866f(int i10, int i11) {
        super(i10);
        this.f14803c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f14803c) {
            case 0:
                C0862d c0862d = (C0862d) obj;
                c0862d.getClass();
                AbstractC0882q.i(c0862d);
                break;
            case 1:
                ((C0862d) obj).M0();
                break;
            case 2:
                y0 y0Var = (y0) obj;
                if (y0Var.P()) {
                    androidx.compose.ui.node.c cVar = y0Var.f14900b;
                    if (!cVar.f21012k) {
                        Function1 c2 = y0Var.f14899a.c();
                        C5252J c5252j = cVar.n;
                        if (c2 != null) {
                            cVar.m0(y0Var, 9223372034707292159L, 0L);
                            cVar.f21008g = c2;
                        } else if (c5252j != null) {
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
                                            if ((255 & j10) < 128) {
                                                cVar.C0((C5253K) objArr[(i10 << 3) + i12]);
                                            }
                                            j10 >>= 8;
                                        }
                                        if (i11 != 8) {
                                        }
                                    }
                                    if (i10 != length) {
                                        i10++;
                                    }
                                }
                            }
                            c5252j.a();
                        }
                    }
                }
                break;
            case 3:
                ((InterfaceC0858b) obj).a().f14667d = false;
                break;
            case 4:
                InterfaceC0858b interfaceC0858b = (InterfaceC0858b) obj;
                interfaceC0858b.a().f14668e = interfaceC0858b.a().f14667d;
                break;
            case 5:
                ((InterfaceC0858b) obj).a().f14666c = false;
                break;
            case 6:
                ((InterfaceC0858b) obj).a().f14667d = false;
                break;
            case 7:
                InterfaceC0858b interfaceC0858b2 = (InterfaceC0858b) obj;
                interfaceC0858b2.a().f14668e = interfaceC0858b2.a().f14667d;
                break;
            case 8:
                ((InterfaceC0858b) obj).a().f14666c = false;
                break;
            case 9:
                s0 s0Var = ((NodeCoordinator) obj).f20989J;
                if (s0Var != null) {
                    s0Var.invalidate();
                }
                break;
            case 10:
                NodeCoordinator nodeCoordinator = (NodeCoordinator) obj;
                if (nodeCoordinator.P() && nodeCoordinator.p1(true)) {
                    LayoutNode layoutNode = nodeCoordinator.f20990p;
                    O o3 = layoutNode.f20939F;
                    if (o3.f14688l > 0) {
                        if (o3.f14687k || o3.f14686j) {
                            layoutNode.Z(false);
                        }
                        o3.f14690p.n0();
                    }
                    layoutNode.Q();
                    u0 a2 = N.a(layoutNode);
                    C1427a rectManager = a2.getRectManager();
                    if (nodeCoordinator == layoutNode.getOuterCoordinator$ui_release()) {
                        rectManager.g(layoutNode, false);
                        rectManager.e(layoutNode);
                    } else {
                        rectManager.f(layoutNode);
                    }
                    if (layoutNode.f20948O > 0) {
                        AndroidComposeView androidComposeView = (AndroidComposeView) a2;
                        Y.i iVar = androidComposeView.f21034O.f14743e;
                        iVar.getClass();
                        if (layoutNode.f20948O > 0) {
                            ((j0.e) iVar.f18534a).b(layoutNode);
                            layoutNode.f20947N = true;
                        }
                        androidComposeView.C(null);
                    }
                }
                break;
            case 11:
                p0 p0Var = (p0) obj;
                if (p0Var.P()) {
                    p0Var.f14870a.D();
                }
                break;
            case 12:
                Intrinsics.b(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                break;
            case 13:
                LayoutNode layoutNode2 = (LayoutNode) obj;
                if (layoutNode2.J()) {
                    layoutNode2.Z(false);
                }
                break;
            case 14:
                LayoutNode layoutNode3 = (LayoutNode) obj;
                if (layoutNode3.J()) {
                    layoutNode3.Z(false);
                }
                break;
            case 15:
                LayoutNode layoutNode4 = (LayoutNode) obj;
                if (layoutNode4.J()) {
                    layoutNode4.X(false);
                }
                break;
            case 16:
                LayoutNode layoutNode5 = (LayoutNode) obj;
                if (layoutNode5.J()) {
                    layoutNode5.X(false);
                }
                break;
            case 17:
                LayoutNode layoutNode6 = (LayoutNode) obj;
                if (layoutNode6.J()) {
                    LayoutNode.Y(layoutNode6, false, 7);
                }
                break;
            case 18:
                LayoutNode layoutNode7 = (LayoutNode) obj;
                if (layoutNode7.J()) {
                    LayoutNode.a0(layoutNode7, false, 7);
                }
                break;
            default:
                LayoutNode layoutNode8 = (LayoutNode) obj;
                if (layoutNode8.J()) {
                    layoutNode8.H();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
