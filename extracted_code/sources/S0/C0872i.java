package S0;

import T0.AbstractC0931u0;
import T0.c1;
import androidx.compose.ui.node.LayoutNode;
import h0.C3474b;
import h0.InterfaceC3470A;
import h0.P0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import q1.InterfaceC4633e;
import t0.AbstractC4836q;
import t0.InterfaceC4837r;

/* renamed from: S0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0872i extends Lambda implements Function2 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0872i f14825d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0872i f14826e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0872i f14827f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0872i f14828g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14829c;

    static {
        int i10 = 2;
        f14825d = new C0872i(i10, 0);
        f14826e = new C0872i(i10, 1);
        f14827f = new C0872i(i10, 2);
        f14828g = new C0872i(i10, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0872i(int i10, int i11) {
        super(i10);
        this.f14829c = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f14829c) {
            case 0:
                ((Number) obj2).intValue();
                ((InterfaceC0877l) obj).getClass();
                break;
            case 1:
                ((LayoutNode) ((InterfaceC0877l) obj)).h0((Q0.M) obj2);
                break;
            case 2:
                ((LayoutNode) ((InterfaceC0877l) obj)).i0((InterfaceC4837r) obj2);
                break;
            default:
                InterfaceC3470A interfaceC3470A = (InterfaceC3470A) obj2;
                LayoutNode layoutNode = (LayoutNode) ((InterfaceC0877l) obj);
                layoutNode.f20934A = interfaceC3470A;
                C0871h0 c0871h0 = layoutNode.f20938E;
                P0 p02 = AbstractC0931u0.f15469h;
                p0.f fVar = (p0.f) interfaceC3470A;
                fVar.getClass();
                layoutNode.e0((InterfaceC4633e) C3474b.o(fVar, p02));
                q1.t tVar = (q1.t) C3474b.o(fVar, AbstractC0931u0.n);
                if (layoutNode.f20971y != tVar) {
                    layoutNode.f20971y = tVar;
                    layoutNode.F();
                    LayoutNode v10 = layoutNode.v();
                    if (v10 != null) {
                        v10.D();
                    }
                    layoutNode.E();
                    for (AbstractC4836q abstractC4836q = (AbstractC4836q) c0871h0.f14820g; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
                        abstractC4836q.x();
                    }
                }
                layoutNode.j0((c1) C3474b.o(fVar, AbstractC0931u0.f15478s));
                AbstractC4836q abstractC4836q2 = (AbstractC4836q) c0871h0.f14820g;
                if ((abstractC4836q2.f55001d & 32768) != 0) {
                    while (abstractC4836q2 != null) {
                        if ((abstractC4836q2.f55000c & 32768) != 0) {
                            AbstractC0881p abstractC0881p = abstractC4836q2;
                            ?? r22 = 0;
                            while (abstractC0881p != 0) {
                                if (abstractC0881p instanceof InterfaceC0878m) {
                                    AbstractC4836q abstractC4836q3 = ((AbstractC4836q) ((InterfaceC0878m) abstractC0881p)).f54998a;
                                    if (abstractC4836q3.n) {
                                        l0.c(abstractC4836q3);
                                    } else {
                                        abstractC4836q3.f55007j = true;
                                    }
                                } else if ((abstractC0881p.f55000c & 32768) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                    AbstractC4836q abstractC4836q4 = abstractC0881p.f14868p;
                                    int i10 = 0;
                                    abstractC0881p = abstractC0881p;
                                    r22 = r22;
                                    while (abstractC4836q4 != null) {
                                        if ((abstractC4836q4.f55000c & 32768) != 0) {
                                            i10++;
                                            r22 = r22;
                                            if (i10 == 1) {
                                                abstractC0881p = abstractC4836q4;
                                            } else {
                                                if (r22 == 0) {
                                                    r22 = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC0881p != 0) {
                                                    r22.b(abstractC0881p);
                                                    abstractC0881p = 0;
                                                }
                                                r22.b(abstractC4836q4);
                                            }
                                        }
                                        abstractC4836q4 = abstractC4836q4.f55003f;
                                        abstractC0881p = abstractC0881p;
                                        r22 = r22;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                abstractC0881p = AbstractC0880o.b(r22);
                            }
                        }
                        if ((abstractC4836q2.f55001d & 32768) != 0) {
                            abstractC4836q2 = abstractC4836q2.f55003f;
                        }
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
