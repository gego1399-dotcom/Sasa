package P;

import d1.C2836g;
import h1.InterfaceC3529h;
import java.util.List;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final C2836g f11828a;

    /* renamed from: b, reason: collision with root package name */
    public final d1.M f11829b;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f11832e;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC4633e f11834g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC3529h f11835h;

    /* renamed from: i, reason: collision with root package name */
    public final List f11836i;

    /* renamed from: j, reason: collision with root package name */
    public Km.f f11837j;

    /* renamed from: k, reason: collision with root package name */
    public q1.t f11838k;

    /* renamed from: c, reason: collision with root package name */
    public final int f11830c = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public final int f11831d = 1;

    /* renamed from: f, reason: collision with root package name */
    public final int f11833f = 1;

    public h0(C2836g c2836g, d1.M m, boolean z5, InterfaceC4633e interfaceC4633e, InterfaceC3529h interfaceC3529h, List list) {
        this.f11828a = c2836g;
        this.f11829b = m;
        this.f11832e = z5;
        this.f11834g = interfaceC4633e;
        this.f11835h = interfaceC3529h;
        this.f11836i = list;
    }

    public final void a(q1.t tVar) {
        Km.f fVar = this.f11837j;
        if (fVar == null || tVar != this.f11838k || fVar.a()) {
            this.f11838k = tVar;
            fVar = new Km.f(this.f11828a, d1.D.h(this.f11829b, tVar), this.f11836i, this.f11834g, this.f11835h);
        }
        this.f11837j = fVar;
    }
}
