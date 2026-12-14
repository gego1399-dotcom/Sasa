package P;

import a0.C1067V;
import i1.C3652h;
import i1.C3653i;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final Z f11888a;

    /* renamed from: b, reason: collision with root package name */
    public final C1067V f11889b;

    /* renamed from: c, reason: collision with root package name */
    public final i1.w f11890c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11891d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f11892e;

    /* renamed from: f, reason: collision with root package name */
    public final a0.b0 f11893f;

    /* renamed from: g, reason: collision with root package name */
    public final i1.q f11894g;

    /* renamed from: h, reason: collision with root package name */
    public final D0 f11895h;

    /* renamed from: i, reason: collision with root package name */
    public final M f11896i;

    /* renamed from: j, reason: collision with root package name */
    public final T f11897j;

    /* renamed from: k, reason: collision with root package name */
    public final Function1 f11898k;

    /* renamed from: l, reason: collision with root package name */
    public final int f11899l;

    public o0(Z z5, C1067V c1067v, i1.w wVar, boolean z6, boolean z10, a0.b0 b0Var, i1.q qVar, D0 d02, M m, Function1 function1, int i10) {
        T t9 = W.f11741a;
        this.f11888a = z5;
        this.f11889b = c1067v;
        this.f11890c = wVar;
        this.f11891d = z6;
        this.f11892e = z10;
        this.f11893f = b0Var;
        this.f11894g = qVar;
        this.f11895h = d02;
        this.f11896i = m;
        this.f11897j = t9;
        this.f11898k = function1;
        this.f11899l = i10;
    }

    public final void a(List list) {
        C3652h c3652h = this.f11888a.f11753d;
        ArrayList I02 = CollectionsKt.I0(list);
        I02.add(0, new C3653i());
        this.f11898k.invoke(c3652h.a(I02));
    }
}
