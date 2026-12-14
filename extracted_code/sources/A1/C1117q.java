package a1;

import A.P;
import Q0.j0;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.D0;
import V3.C0989t;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;
import z0.C5365c;

/* renamed from: a1.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1117q {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC4836q f19666a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f19667b;

    /* renamed from: c, reason: collision with root package name */
    public final LayoutNode f19668c;

    /* renamed from: d, reason: collision with root package name */
    public final C1111k f19669d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f19670e;

    /* renamed from: f, reason: collision with root package name */
    public C1117q f19671f;

    /* renamed from: g, reason: collision with root package name */
    public final int f19672g;

    public C1117q(AbstractC4836q abstractC4836q, boolean z5, LayoutNode layoutNode, C1111k c1111k) {
        this.f19666a = abstractC4836q;
        this.f19667b = z5;
        this.f19668c = layoutNode;
        this.f19669d = c1111k;
        this.f19672g = layoutNode.f20951b;
    }

    public static /* synthetic */ List j(int i10, C1117q c1117q) {
        return c1117q.i((i10 & 1) != 0 ? !c1117q.f19667b : false, (i10 & 2) == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final C5365c a(NodeCoordinator nodeCoordinator) {
        AbstractC0881p abstractC0881p;
        C1117q l10 = l();
        if (l10 == null) {
            return C5365c.f58659e;
        }
        AbstractC4836q abstractC4836q = (AbstractC4836q) l10.f19668c.f20938E.f14820g;
        if ((abstractC4836q.f55001d & 8) != 0) {
            loop0: while (abstractC4836q != null) {
                if ((abstractC4836q.f55000c & 8) != 0) {
                    abstractC0881p = abstractC4836q;
                    ?? r6 = 0;
                    while (abstractC0881p != 0) {
                        if (abstractC0881p instanceof D0) {
                            if (abstractC0881p.e()) {
                                break loop0;
                            }
                        } else if ((abstractC0881p.f55000c & 8) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                            AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                            int i10 = 0;
                            abstractC0881p = abstractC0881p;
                            r6 = r6;
                            while (abstractC4836q2 != null) {
                                if ((abstractC4836q2.f55000c & 8) != 0) {
                                    i10++;
                                    r6 = r6;
                                    if (i10 == 1) {
                                        abstractC0881p = abstractC4836q2;
                                    } else {
                                        if (r6 == 0) {
                                            r6 = new j0.e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC0881p != 0) {
                                            r6.b(abstractC0881p);
                                            abstractC0881p = 0;
                                        }
                                        r6.b(abstractC4836q2);
                                    }
                                }
                                abstractC4836q2 = abstractC4836q2.f55003f;
                                abstractC0881p = abstractC0881p;
                                r6 = r6;
                            }
                            if (i10 == 1) {
                            }
                        }
                        abstractC0881p = AbstractC0880o.b(r6);
                    }
                }
                if ((abstractC4836q.f55001d & 8) == 0) {
                    break;
                }
                abstractC4836q = abstractC4836q.f55003f;
            }
        }
        abstractC0881p = 0;
        D0 d02 = (D0) abstractC0881p;
        NodeCoordinator e10 = d02 != null ? AbstractC0880o.e(d02, 8) : null;
        return e10 == null ? l10.a(nodeCoordinator) : e10.v(nodeCoordinator, true);
    }

    public final C1117q b(C1108h c1108h, Function1 function1) {
        C1111k c1111k = new C1111k();
        c1111k.f19657c = false;
        c1111k.f19658d = false;
        function1.invoke(c1111k);
        C1117q c1117q = new C1117q(new C1116p(function1), false, new LayoutNode(true, this.f19672g + (c1108h != null ? 1000000000 : 2000000000)), c1111k);
        c1117q.f19670e = true;
        c1117q.f19671f = this;
        return c1117q;
    }

    public final void c(LayoutNode layoutNode, ArrayList arrayList) {
        j0.e z5 = layoutNode.z();
        Object[] objArr = z5.f49735a;
        int i10 = z5.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            if (layoutNode2.J() && !layoutNode2.f20949P) {
                if (layoutNode2.f20938E.n(8)) {
                    arrayList.add(t.a(layoutNode2, this.f19667b));
                } else {
                    c(layoutNode2, arrayList);
                }
            }
        }
    }

    public final NodeCoordinator d() {
        NodeCoordinator e10;
        if (!this.f19670e) {
            D0 f6 = f();
            return (f6 == null || (e10 = AbstractC0880o.e(f6, 8)) == null) ? (androidx.compose.ui.node.a) this.f19668c.f20938E.f14817d : e10;
        }
        C1117q l10 = l();
        if (l10 != null) {
            return l10.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            C1117q c1117q = (C1117q) arrayList.get(size2);
            if (c1117q.n()) {
                arrayList2.add(c1117q);
            } else if (!c1117q.f19669d.f19658d) {
                c1117q.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v14, types: [S0.D0] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    public final D0 f() {
        AbstractC4836q abstractC4836q;
        boolean z5 = this.f19669d.f19657c;
        LayoutNode layoutNode = this.f19668c;
        Object obj = null;
        if (!z5) {
            AbstractC4836q abstractC4836q2 = (AbstractC4836q) layoutNode.f20938E.f14820g;
            if ((abstractC4836q2.f55001d & 8) != 0) {
                loop3: while (abstractC4836q2 != null) {
                    if ((abstractC4836q2.f55000c & 8) != 0) {
                        abstractC4836q = abstractC4836q2;
                        j0.e eVar = null;
                        while (abstractC4836q != null) {
                            if (abstractC4836q instanceof D0) {
                                if (((D0) abstractC4836q).e()) {
                                    obj = abstractC4836q;
                                }
                            } else if ((abstractC4836q.f55000c & 8) != 0 && (abstractC4836q instanceof AbstractC0881p)) {
                                int i10 = 0;
                                for (AbstractC4836q abstractC4836q3 = ((AbstractC0881p) abstractC4836q).f14868p; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55003f) {
                                    if ((abstractC4836q3.f55000c & 8) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            abstractC4836q = abstractC4836q3;
                                        } else {
                                            if (eVar == null) {
                                                eVar = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC4836q != null) {
                                                eVar.b(abstractC4836q);
                                                abstractC4836q = null;
                                            }
                                            eVar.b(abstractC4836q3);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            abstractC4836q = AbstractC0880o.b(eVar);
                        }
                    }
                    if ((abstractC4836q2.f55001d & 8) == 0) {
                        break;
                    }
                    abstractC4836q2 = abstractC4836q2.f55003f;
                }
            }
            return (D0) obj;
        }
        AbstractC4836q abstractC4836q4 = (AbstractC4836q) layoutNode.f20938E.f14820g;
        if ((abstractC4836q4.f55001d & 8) != 0) {
            abstractC4836q = null;
            while (abstractC4836q4 != null) {
                if ((abstractC4836q4.f55000c & 8) != 0) {
                    AbstractC0881p abstractC0881p = abstractC4836q4;
                    ?? r7 = 0;
                    while (abstractC0881p != 0) {
                        if (abstractC0881p instanceof D0) {
                            ?? r6 = (D0) abstractC0881p;
                            if (r6.e()) {
                                if (r6.u0()) {
                                    return r6;
                                }
                                if (abstractC4836q == null) {
                                    abstractC4836q = r6;
                                }
                            }
                        } else if ((abstractC0881p.f55000c & 8) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                            AbstractC4836q abstractC4836q5 = abstractC0881p.f14868p;
                            int i11 = 0;
                            abstractC0881p = abstractC0881p;
                            r7 = r7;
                            while (abstractC4836q5 != null) {
                                if ((abstractC4836q5.f55000c & 8) != 0) {
                                    i11++;
                                    r7 = r7;
                                    if (i11 == 1) {
                                        abstractC0881p = abstractC4836q5;
                                    } else {
                                        if (r7 == 0) {
                                            r7 = new j0.e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC0881p != 0) {
                                            r7.b(abstractC0881p);
                                            abstractC0881p = 0;
                                        }
                                        r7.b(abstractC4836q5);
                                    }
                                }
                                abstractC4836q5 = abstractC4836q5.f55003f;
                                abstractC0881p = abstractC0881p;
                                r7 = r7;
                            }
                            if (i11 == 1) {
                            }
                        }
                        abstractC0881p = AbstractC0880o.b(r7);
                    }
                }
                if ((abstractC4836q4.f55001d & 8) == 0) {
                    break;
                }
                abstractC4836q4 = abstractC4836q4.f55003f;
            }
            obj = abstractC4836q;
        }
        return (D0) obj;
    }

    public final C5365c g() {
        NodeCoordinator d7 = d();
        if (d7 != null) {
            if (!d7.P0().n) {
                d7 = null;
            }
            if (d7 != null) {
                return j0.h(d7).v(d7, true);
            }
        }
        return C5365c.f58659e;
    }

    public final C5365c h() {
        NodeCoordinator d7 = d();
        if (d7 != null) {
            if (!d7.P0().n) {
                d7 = null;
            }
            if (d7 != null) {
                return j0.f(d7);
            }
        }
        return C5365c.f58659e;
    }

    public final List i(boolean z5, boolean z6) {
        if (!z5 && this.f19669d.f19658d) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (!n()) {
            return q(arrayList, z6);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final C1111k k() {
        boolean n = n();
        C1111k c1111k = this.f19669d;
        if (!n) {
            return c1111k;
        }
        C1111k f6 = c1111k.f();
        p(new ArrayList(), f6);
        return f6;
    }

    public final C1117q l() {
        LayoutNode layoutNode;
        C1117q c1117q = this.f19671f;
        if (c1117q != null) {
            return c1117q;
        }
        LayoutNode layoutNode2 = this.f19668c;
        boolean z5 = this.f19667b;
        if (z5) {
            layoutNode = layoutNode2.v();
            while (layoutNode != null) {
                C1111k x10 = layoutNode.x();
                if (x10 != null && x10.f19657c) {
                    break;
                }
                layoutNode = layoutNode.v();
            }
        }
        layoutNode = null;
        if (layoutNode == null) {
            LayoutNode v10 = layoutNode2.v();
            while (true) {
                if (v10 == null) {
                    layoutNode = null;
                    break;
                }
                if (v10.f20938E.n(8)) {
                    layoutNode = v10;
                    break;
                }
                v10 = v10.v();
            }
        }
        if (layoutNode == null) {
            return null;
        }
        return t.a(layoutNode, z5);
    }

    public final C1111k m() {
        return this.f19669d;
    }

    public final boolean n() {
        return this.f19667b && this.f19669d.f19657c;
    }

    public final boolean o() {
        if (this.f19670e || !j(4, this).isEmpty()) {
            return false;
        }
        LayoutNode v10 = this.f19668c.v();
        while (true) {
            if (v10 == null) {
                v10 = null;
                break;
            }
            C1111k x10 = v10.x();
            if (x10 != null && x10.f19657c) {
                break;
            }
            v10 = v10.v();
        }
        return v10 == null;
    }

    public final void p(ArrayList arrayList, C1111k c1111k) {
        if (this.f19669d.f19658d) {
            return;
        }
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            C1117q c1117q = (C1117q) arrayList.get(size2);
            if (!c1117q.n()) {
                c1111k.r(c1117q.f19669d);
                c1117q.p(arrayList, c1111k);
            }
        }
    }

    public final List q(ArrayList arrayList, boolean z5) {
        if (this.f19670e) {
            return CollectionsKt.emptyList();
        }
        c(this.f19668c, arrayList);
        if (z5) {
            z zVar = v.f19732x;
            C1111k c1111k = this.f19669d;
            C1108h c1108h = (C1108h) t.d(c1111k, zVar);
            if (c1108h != null && c1111k.f19657c && !arrayList.isEmpty()) {
                arrayList.add(b(c1108h, new P(25, c1108h)));
            }
            z zVar2 = v.f19712a;
            if (c1111k.f19655a.c(zVar2) && !arrayList.isEmpty() && c1111k.f19657c) {
                List list = (List) t.d(c1111k, zVar2);
                String str = list != null ? (String) CollectionsKt.L(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new C0989t(str, 1)));
                }
            }
        }
        return arrayList;
    }
}
