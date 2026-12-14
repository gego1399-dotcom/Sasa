package Uj;

import M0.C0585d;
import Qk.AbstractC0744z;
import Rj.InterfaceC0849e;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import gk.AbstractC3410e;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n0 implements kotlin.jvm.internal.l {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f16354e;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0744z f16355a;

    /* renamed from: b, reason: collision with root package name */
    public final t0 f16356b;

    /* renamed from: c, reason: collision with root package name */
    public final t0 f16357c;

    /* renamed from: d, reason: collision with root package name */
    public final t0 f16358d;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f16354e = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(n0.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(n0.class), "arguments", "getArguments()Ljava/util/List;"))};
    }

    public n0(AbstractC0744z type, Function0 function0) {
        Intrinsics.d(type, "type");
        this.f16355a = type;
        t0 t0Var = function0 instanceof t0 ? (t0) function0 : null;
        this.f16356b = t0Var == null ? function0 != null ? v0.a(null, function0) : null : t0Var;
        this.f16357c = v0.a(null, new m0(this, 1));
        this.f16358d = v0.a(null, new C0585d(11, this, function0));
    }

    @Override // Rj.y
    public final boolean a() {
        return this.f16355a.y();
    }

    @Override // Rj.y
    public final InterfaceC0849e b() {
        Rj.x xVar = f16354e[0];
        return (InterfaceC0849e) this.f16357c.invoke();
    }

    public final InterfaceC0849e d(AbstractC0744z abstractC0744z) {
        AbstractC0744z b7;
        InterfaceC1188g j10 = abstractC0744z.x().j();
        if (j10 instanceof InterfaceC1186e) {
            Class l10 = A0.l((InterfaceC1186e) j10);
            if (l10 != null) {
                if (!l10.isArray()) {
                    if (Qk.c0.f(abstractC0744z)) {
                        return new A(l10);
                    }
                    Class cls = (Class) AbstractC3410e.f45496b.get(l10);
                    if (cls != null) {
                        l10 = cls;
                    }
                    return new A(l10);
                }
                Qk.U u = (Qk.U) CollectionsKt.t0(abstractC0744z.t());
                if (u == null || (b7 = u.b()) == null) {
                    return new A(l10);
                }
                InterfaceC0849e d7 = d(b7);
                if (d7 != null) {
                    return new A(A0.e(A2.k.A(com.bumptech.glide.c.v(d7))));
                }
                throw new r0("Cannot determine classifier for array element type: " + this);
            }
        } else {
            if (j10 instanceof InterfaceC1173Q) {
                return new p0(null, (InterfaceC1173Q) j10);
            }
            if (j10 instanceof Ok.t) {
                throw new NotImplementedError("An operation is not implemented: Type alias classifiers are not yet supported");
            }
        }
        return null;
    }

    @Override // Rj.y
    public final List e() {
        Rj.x xVar = f16354e[1];
        Object invoke = this.f16358d.invoke();
        Intrinsics.c(invoke, "<get-arguments>(...)");
        return (List) invoke;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.areEqual(this.f16355a, n0Var.f16355a) && Intrinsics.areEqual(b(), n0Var.b()) && Intrinsics.areEqual(e(), n0Var.e());
    }

    @Override // Rj.InterfaceC0846b
    public final List getAnnotations() {
        return A0.d(this.f16355a);
    }

    public final int hashCode() {
        int hashCode = this.f16355a.hashCode() * 31;
        InterfaceC0849e b7 = b();
        return e().hashCode() + ((hashCode + (b7 != null ? b7.hashCode() : 0)) * 31);
    }

    public final AbstractC0744z i() {
        return this.f16355a;
    }

    public final String toString() {
        Bk.t tVar = x0.f16403a;
        return x0.e(this.f16355a);
    }
}
