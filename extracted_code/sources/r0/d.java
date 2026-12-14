package R0;

import A.D;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.C0862d;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.HashSet;
import t0.AbstractC4836q;
import y.C5248F;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final AndroidComposeView f13071a;

    /* renamed from: b, reason: collision with root package name */
    public final j0.e f13072b = new j0.e(new C0862d[16]);

    /* renamed from: c, reason: collision with root package name */
    public final j0.e f13073c = new j0.e(new g[16]);

    /* renamed from: d, reason: collision with root package name */
    public final j0.e f13074d = new j0.e(new LayoutNode[16]);

    /* renamed from: e, reason: collision with root package name */
    public final j0.e f13075e = new j0.e(new g[16]);

    /* renamed from: f, reason: collision with root package name */
    public boolean f13076f;

    public d(AndroidComposeView androidComposeView) {
        this.f13071a = androidComposeView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static void b(AbstractC4836q abstractC4836q, g gVar, HashSet hashSet) {
        if (!abstractC4836q.f54998a.n) {
            P0.a.b("visitSubtreeIf called on an unattached node");
        }
        j0.e eVar = new j0.e(new AbstractC4836q[16]);
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a;
        AbstractC4836q abstractC4836q3 = abstractC4836q2.f55003f;
        if (abstractC4836q3 == null) {
            AbstractC0880o.a(eVar, abstractC4836q2);
        } else {
            eVar.b(abstractC4836q3);
        }
        while (true) {
            int i10 = eVar.f49737c;
            if (i10 == 0) {
                return;
            }
            AbstractC4836q abstractC4836q4 = (AbstractC4836q) eVar.n(i10 - 1);
            if ((abstractC4836q4.f55001d & 32) != 0) {
                for (AbstractC4836q abstractC4836q5 = abstractC4836q4; abstractC4836q5 != null; abstractC4836q5 = abstractC4836q5.f55003f) {
                    if ((abstractC4836q5.f55000c & 32) != 0) {
                        AbstractC0881p abstractC0881p = abstractC4836q5;
                        ?? r5 = 0;
                        while (abstractC0881p != 0) {
                            if (abstractC0881p instanceof e) {
                                e eVar2 = (e) abstractC0881p;
                                if (eVar2 instanceof C0862d) {
                                    C0862d c0862d = (C0862d) eVar2;
                                    if ((c0862d.f14782o instanceof c) && c0862d.f14784q.contains(gVar)) {
                                        hashSet.add(eVar2);
                                    }
                                }
                                if (eVar2.z().l(gVar)) {
                                    break;
                                }
                            } else if ((abstractC0881p.f55000c & 32) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                AbstractC4836q abstractC4836q6 = abstractC0881p.f14868p;
                                int i11 = 0;
                                abstractC0881p = abstractC0881p;
                                r5 = r5;
                                while (abstractC4836q6 != null) {
                                    if ((abstractC4836q6.f55000c & 32) != 0) {
                                        i11++;
                                        r5 = r5;
                                        if (i11 == 1) {
                                            abstractC0881p = abstractC4836q6;
                                        } else {
                                            if (r5 == 0) {
                                                r5 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC0881p != 0) {
                                                r5.b(abstractC0881p);
                                                abstractC0881p = 0;
                                            }
                                            r5.b(abstractC4836q6);
                                        }
                                    }
                                    abstractC4836q6 = abstractC4836q6.f55003f;
                                    abstractC0881p = abstractC0881p;
                                    r5 = r5;
                                }
                                if (i11 == 1) {
                                }
                            }
                            abstractC0881p = AbstractC0880o.b(r5);
                        }
                    }
                }
            }
            AbstractC0880o.a(eVar, abstractC4836q4);
        }
    }

    public final void a() {
        if (this.f13076f) {
            return;
        }
        this.f13076f = true;
        D d7 = new D(19, this);
        C5248F c5248f = this.f13071a.f21074k1;
        if (c5248f.c(d7) >= 0) {
            return;
        }
        c5248f.g(d7);
    }
}
