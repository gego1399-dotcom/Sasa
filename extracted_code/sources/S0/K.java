package S0;

import a1.C1111k;
import a1.InterfaceC1098A;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class K extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LayoutNode f14662c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f14663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(LayoutNode layoutNode, Ref.ObjectRef objectRef) {
        super(0);
        this.f14662c = layoutNode;
        this.f14663d = objectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0871h0 c0871h0 = this.f14662c.f20938E;
        if ((((AbstractC4836q) c0871h0.f14820g).f55001d & 8) != 0) {
            for (AbstractC4836q abstractC4836q = (F0) c0871h0.f14819f; abstractC4836q != null; abstractC4836q = abstractC4836q.f55002e) {
                if ((abstractC4836q.f55000c & 8) != 0) {
                    AbstractC0881p abstractC0881p = abstractC4836q;
                    ?? r32 = 0;
                    while (abstractC0881p != 0) {
                        if (abstractC0881p instanceof D0) {
                            D0 d02 = (D0) abstractC0881p;
                            boolean q5 = d02.q();
                            Ref.ObjectRef objectRef = this.f14663d;
                            if (q5) {
                                C1111k c1111k = new C1111k();
                                objectRef.f50892a = c1111k;
                                c1111k.f19658d = true;
                            }
                            if (d02.u0()) {
                                ((C1111k) objectRef.f50892a).f19657c = true;
                            }
                            d02.o((InterfaceC1098A) objectRef.f50892a);
                        } else if ((abstractC0881p.f55000c & 8) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                            AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                            int i10 = 0;
                            abstractC0881p = abstractC0881p;
                            r32 = r32;
                            while (abstractC4836q2 != null) {
                                if ((abstractC4836q2.f55000c & 8) != 0) {
                                    i10++;
                                    r32 = r32;
                                    if (i10 == 1) {
                                        abstractC0881p = abstractC4836q2;
                                    } else {
                                        if (r32 == 0) {
                                            r32 = new j0.e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC0881p != 0) {
                                            r32.b(abstractC0881p);
                                            abstractC0881p = 0;
                                        }
                                        r32.b(abstractC4836q2);
                                    }
                                }
                                abstractC4836q2 = abstractC4836q2.f55003f;
                                abstractC0881p = abstractC0881p;
                                r32 = r32;
                            }
                            if (i10 == 1) {
                            }
                        }
                        abstractC0881p = AbstractC0880o.b(r32);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
