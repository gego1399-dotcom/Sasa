package Bi;

import Aj.k;
import Fi.InterfaceC0391p;
import Fi.M;
import Fi.r;
import Fi.v;
import pi.C4595f;

/* loaded from: classes4.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final C4595f f2032a;

    /* renamed from: b, reason: collision with root package name */
    public final v f2033b;

    /* renamed from: c, reason: collision with root package name */
    public final M f2034c;

    /* renamed from: d, reason: collision with root package name */
    public final r f2035d;

    /* renamed from: e, reason: collision with root package name */
    public final Mi.f f2036e;

    public a(C4595f c4595f, d dVar) {
        this.f2032a = c4595f;
        this.f2033b = dVar.f2044b;
        this.f2034c = dVar.f2043a;
        this.f2035d = dVar.f2045c;
        this.f2036e = dVar.f2048f;
    }

    @Override // Fi.u
    public final InterfaceC0391p a() {
        return this.f2035d;
    }

    @Override // Bi.b
    public final Mi.f getAttributes() {
        return this.f2036e;
    }

    @Override // Bi.b, dl.G
    public final k getCoroutineContext() {
        return this.f2032a.getCoroutineContext();
    }

    @Override // Bi.b
    public final v getMethod() {
        return this.f2033b;
    }

    @Override // Bi.b
    public final M getUrl() {
        return this.f2034c;
    }
}
