package G8;

import A.B;
import V7.C1003h;
import android.content.Context;
import androidx.lifecycle.m0;
import com.checkout.components.interfaces.component.ApmChangeHandler;
import com.checkout.components.interfaces.model.paymentsession.PaymentMethod;
import com.checkout.components.interfaces.model.paymentsession.PaymentSession;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import gl.C3434V;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final Context f5646a;

    /* renamed from: b, reason: collision with root package name */
    public final PaymentSession f5647b;

    /* renamed from: c, reason: collision with root package name */
    public final PaymentMethod f5648c;

    /* renamed from: d, reason: collision with root package name */
    public final p f5649d;

    /* renamed from: e, reason: collision with root package name */
    public final C3434V f5650e;

    /* renamed from: f, reason: collision with root package name */
    public final K8.c f5651f;

    /* renamed from: g, reason: collision with root package name */
    public final q1.t f5652g;

    /* renamed from: h, reason: collision with root package name */
    public final K8.b f5653h;

    /* renamed from: i, reason: collision with root package name */
    public final DesignTokens f5654i;

    /* renamed from: j, reason: collision with root package name */
    public final Locale f5655j;

    /* renamed from: k, reason: collision with root package name */
    public final Map f5656k;

    /* renamed from: l, reason: collision with root package name */
    public final Va.j f5657l;
    public final com.google.android.gms.auth.api.signin.internal.i m;
    public final W2.o n;

    /* renamed from: o, reason: collision with root package name */
    public final Function1 f5658o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f5659p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f5660q;

    /* renamed from: r, reason: collision with root package name */
    public final ApmChangeHandler f5661r;

    /* renamed from: s, reason: collision with root package name */
    public final m0 f5662s;

    /* renamed from: t, reason: collision with root package name */
    public final J8.a f5663t;

    public s(Context context, PaymentSession paymentSession, PaymentMethod paymentMethod, p pVar, C3434V c3434v, C4910c logger, q1.t tVar, K8.b bVar, DesignTokens designTokens, Locale locale, Map map, Va.j jVar, com.google.android.gms.auth.api.signin.internal.i iVar, W2.o oVar, Function1 function1, boolean z5, boolean z6, C1003h c1003h, m0 m0Var, J8.a aVar) {
        Intrinsics.d(context, "context");
        Intrinsics.d(paymentSession, "paymentSession");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(locale, "locale");
        this.f5646a = context;
        this.f5647b = paymentSession;
        this.f5648c = paymentMethod;
        this.f5649d = pVar;
        this.f5650e = c3434v;
        this.f5651f = logger;
        this.f5652g = tVar;
        this.f5653h = bVar;
        this.f5654i = designTokens;
        this.f5655j = locale;
        this.f5656k = map;
        this.f5657l = jVar;
        this.m = iVar;
        this.n = oVar;
        this.f5658o = function1;
        this.f5659p = z5;
        this.f5660q = z6;
        this.f5661r = c1003h;
        this.f5662s = m0Var;
        this.f5663t = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.areEqual(this.f5646a, sVar.f5646a) && Intrinsics.areEqual(this.f5647b, sVar.f5647b) && Intrinsics.areEqual(this.f5648c, sVar.f5648c) && Intrinsics.areEqual(this.f5649d, sVar.f5649d) && Intrinsics.areEqual(this.f5650e, sVar.f5650e) && Intrinsics.areEqual(this.f5651f, sVar.f5651f) && this.f5652g == sVar.f5652g && Intrinsics.areEqual(this.f5653h, sVar.f5653h) && Intrinsics.areEqual(this.f5654i, sVar.f5654i) && Intrinsics.areEqual(this.f5655j, sVar.f5655j) && Intrinsics.areEqual(this.f5656k, sVar.f5656k) && Intrinsics.areEqual(this.f5657l, sVar.f5657l) && Intrinsics.areEqual(this.m, sVar.m) && Intrinsics.areEqual(this.n, sVar.n) && Intrinsics.areEqual(this.f5658o, sVar.f5658o) && this.f5659p == sVar.f5659p && this.f5660q == sVar.f5660q && Intrinsics.areEqual(this.f5661r, sVar.f5661r) && Intrinsics.areEqual(this.f5662s, sVar.f5662s) && Intrinsics.areEqual(this.f5663t, sVar.f5663t);
    }

    public final int hashCode() {
        int hashCode = (this.f5648c.hashCode() + ((this.f5647b.hashCode() + (this.f5646a.hashCode() * 31)) * 31)) * 31;
        p pVar = this.f5649d;
        int hashCode2 = (this.f5653h.hashCode() + ((this.f5652g.hashCode() + ((this.f5651f.hashCode() + ((this.f5650e.hashCode() + ((hashCode + (pVar == null ? 0 : pVar.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        DesignTokens designTokens = this.f5654i;
        int hashCode3 = (this.f5655j.hashCode() + ((hashCode2 + (designTokens == null ? 0 : designTokens.hashCode())) * 31)) * 31;
        Map map = this.f5656k;
        int hashCode4 = (this.n.hashCode() + ((this.m.hashCode() + ((this.f5657l.hashCode() + ((hashCode3 + (map == null ? 0 : map.hashCode())) * 31)) * 31)) * 31)) * 31;
        Function1 function1 = this.f5658o;
        int h6 = B.h(B.h((hashCode4 + (function1 == null ? 0 : function1.hashCode())) * 31, 31, this.f5659p), 31, this.f5660q);
        ApmChangeHandler apmChangeHandler = this.f5661r;
        int hashCode5 = (h6 + (apmChangeHandler == null ? 0 : apmChangeHandler.hashCode())) * 31;
        m0 m0Var = this.f5662s;
        int hashCode6 = (hashCode5 + (m0Var == null ? 0 : m0Var.hashCode())) * 31;
        J8.a aVar = this.f5663t;
        return hashCode6 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "PaymentMethodConfig(type=" + this.f5648c.getType() + ", locale=" + this.f5655j + ")";
    }
}
