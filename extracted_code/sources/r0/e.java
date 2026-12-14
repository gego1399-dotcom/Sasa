package R0;

import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.C0871h0;
import S0.F0;
import S0.InterfaceC0879n;
import androidx.compose.ui.node.LayoutNode;
import t0.AbstractC4836q;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public interface e extends f, InterfaceC0879n {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [R0.e, S0.n] */
    @Override // R0.f
    default Object a(g gVar) {
        C0871h0 c0871h0;
        AbstractC4836q abstractC4836q = (AbstractC4836q) this;
        if (!abstractC4836q.f54998a.n) {
            P0.a.a("ModifierLocal accessed from an unattached node");
        }
        if (!abstractC4836q.f54998a.n) {
            P0.a.b("visitAncestors called on an unattached node");
        }
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a.f55002e;
        LayoutNode g8 = AbstractC0880o.g(this);
        while (g8 != null) {
            if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 32) != 0) {
                while (abstractC4836q2 != null) {
                    if ((abstractC4836q2.f55000c & 32) != 0) {
                        AbstractC0881p abstractC0881p = abstractC4836q2;
                        ?? r42 = 0;
                        while (abstractC0881p != 0) {
                            if (abstractC0881p instanceof e) {
                                e eVar = (e) abstractC0881p;
                                if (eVar.z().l(gVar)) {
                                    return eVar.z().w(gVar);
                                }
                            } else if ((abstractC0881p.f55000c & 32) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                AbstractC4836q abstractC4836q3 = abstractC0881p.f14868p;
                                int i10 = 0;
                                abstractC0881p = abstractC0881p;
                                r42 = r42;
                                while (abstractC4836q3 != null) {
                                    if ((abstractC4836q3.f55000c & 32) != 0) {
                                        i10++;
                                        r42 = r42;
                                        if (i10 == 1) {
                                            abstractC0881p = abstractC4836q3;
                                        } else {
                                            if (r42 == 0) {
                                                r42 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC0881p != 0) {
                                                r42.b(abstractC0881p);
                                                abstractC0881p = 0;
                                            }
                                            r42.b(abstractC4836q3);
                                        }
                                    }
                                    abstractC4836q3 = abstractC4836q3.f55003f;
                                    abstractC0881p = abstractC0881p;
                                    r42 = r42;
                                }
                                if (i10 == 1) {
                                }
                            }
                            abstractC0881p = AbstractC0880o.b(r42);
                        }
                    }
                    abstractC4836q2 = abstractC4836q2.f55002e;
                }
            }
            g8 = g8.v();
            abstractC4836q2 = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
        }
        return gVar.f13077a.invoke();
    }

    default AbstractC5192a z() {
        return b.f13070a;
    }
}
