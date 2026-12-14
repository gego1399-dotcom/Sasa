package Q0;

import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.C0871h0;
import S0.H0;
import S0.I0;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import j0.C3901b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import y.AbstractC5273p;
import y.C5243A;

/* loaded from: classes3.dex */
public final class H implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final C5243A f12558a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f12559b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12560c;

    public H(I i10, Object obj) {
        this.f12559b = i10;
        this.f12560c = obj;
        int[] iArr = AbstractC5273p.f57940a;
        this.f12558a = new C5243A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [B9.e] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // Q0.l0
    public final void a(B9.e eVar) {
        C0871h0 c0871h0;
        AbstractC4836q abstractC4836q;
        H0 h02;
        LayoutNode layoutNode = (LayoutNode) this.f12559b.f12570j.g(this.f12560c);
        if (layoutNode == null || (c0871h0 = layoutNode.f20938E) == null || (abstractC4836q = (AbstractC4836q) c0871h0.f14820g) == null) {
            return;
        }
        if (!abstractC4836q.f54998a.n) {
            P0.a.b("visitSubtreeIf called on an unattached node");
        }
        j0.e eVar2 = new j0.e(new AbstractC4836q[16]);
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a;
        AbstractC4836q abstractC4836q3 = abstractC4836q2.f55003f;
        if (abstractC4836q3 == null) {
            AbstractC0880o.a(eVar2, abstractC4836q2);
        } else {
            eVar2.b(abstractC4836q3);
        }
        while (true) {
            int i10 = eVar2.f49737c;
            if (i10 == 0) {
                return;
            }
            AbstractC4836q abstractC4836q4 = (AbstractC4836q) eVar2.n(i10 - 1);
            if ((abstractC4836q4.f55001d & 262144) != 0) {
                for (AbstractC4836q abstractC4836q5 = abstractC4836q4; abstractC4836q5 != null; abstractC4836q5 = abstractC4836q5.f55003f) {
                    if ((abstractC4836q5.f55000c & 262144) != 0) {
                        AbstractC0881p abstractC0881p = abstractC4836q5;
                        ?? r7 = 0;
                        while (abstractC0881p != 0) {
                            if (abstractC0881p instanceof I0) {
                                I0 i02 = (I0) abstractC0881p;
                                if (Intrinsics.areEqual("androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", i02.g())) {
                                    eVar.invoke(i02);
                                    h02 = H0.f14654b;
                                } else {
                                    h02 = H0.f14653a;
                                }
                                if (h02 == H0.f14655c) {
                                    return;
                                }
                                if (h02 == H0.f14654b) {
                                    break;
                                }
                            } else if ((abstractC0881p.f55000c & 262144) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                AbstractC4836q abstractC4836q6 = abstractC0881p.f14868p;
                                int i11 = 0;
                                abstractC0881p = abstractC0881p;
                                r7 = r7;
                                while (abstractC4836q6 != null) {
                                    if ((abstractC4836q6.f55000c & 262144) != 0) {
                                        i11++;
                                        r7 = r7;
                                        if (i11 == 1) {
                                            abstractC0881p = abstractC4836q6;
                                        } else {
                                            if (r7 == 0) {
                                                r7 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC0881p != 0) {
                                                r7.b(abstractC0881p);
                                                abstractC0881p = 0;
                                            }
                                            r7.b(abstractC4836q6);
                                        }
                                    }
                                    abstractC4836q6 = abstractC4836q6.f55003f;
                                    abstractC0881p = abstractC0881p;
                                    r7 = r7;
                                }
                                if (i11 == 1) {
                                }
                            }
                            abstractC0881p = AbstractC0880o.b(r7);
                        }
                    }
                }
            }
            AbstractC0880o.a(eVar2, abstractC4836q4);
        }
    }

    @Override // Q0.l0
    public final int b() {
        List<LayoutNode> children$ui_release;
        LayoutNode layoutNode = (LayoutNode) this.f12559b.f12570j.g(this.f12560c);
        if (layoutNode == null || (children$ui_release = layoutNode.getChildren$ui_release()) == null) {
            return 0;
        }
        return children$ui_release.size();
    }

    @Override // Q0.l0
    public final void c(int i10, long j10) {
        I i11 = this.f12559b;
        LayoutNode layoutNode = (LayoutNode) i11.f12570j.g(this.f12560c);
        if (layoutNode == null || !layoutNode.J()) {
            return;
        }
        int size = layoutNode.getChildren$ui_release().size();
        if (i10 < 0 || i10 >= size) {
            P0.a.d("Index (" + i10 + ") is out of bound of [0, " + size + ')');
        }
        if (layoutNode.K()) {
            P0.a.a("Pre-measure called on node that is not placed");
        }
        LayoutNode layoutNode2 = i11.f12561a;
        layoutNode2.f20963p = true;
        ((AndroidComposeView) S0.N.a(layoutNode)).s(layoutNode.getChildren$ui_release().get(i10), j10);
        Unit unit = Unit.INSTANCE;
        layoutNode2.f20963p = false;
        this.f12558a.a(i10);
    }

    @Override // Q0.l0
    public final void dispose() {
        I i10 = this.f12559b;
        LayoutNode layoutNode = i10.f12561a;
        i10.e();
        LayoutNode layoutNode2 = (LayoutNode) i10.f12570j.k(this.f12560c);
        if (layoutNode2 != null) {
            if (i10.f12573o <= 0) {
                P0.a.b("No pre-composed items to dispose");
            }
            int k10 = ((j0.e) ((C3901b) layoutNode.n()).f49727b).k(layoutNode2);
            if (k10 < ((j0.e) ((C3901b) layoutNode.n()).f49727b).f49737c - i10.f12573o) {
                P0.a.b("Item is not in pre-composed item range");
            }
            i10.n++;
            i10.f12573o--;
            B b7 = (B) i10.f12566f.g(layoutNode2);
            if (b7 != null) {
                I.c(b7);
            }
            int i11 = (((j0.e) ((C3901b) layoutNode.n()).f49727b).f49737c - i10.f12573o) - i10.n;
            i10.g(k10, i11);
            i10.d(i11);
        }
    }
}
