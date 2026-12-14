package A0;

import A.AbstractC0032a;
import A.C0038g;
import Q0.b0;
import S0.D0;
import a1.InterfaceC1098A;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class S extends AbstractC4836q implements S0.C, D0 {

    /* renamed from: o, reason: collision with root package name */
    public float f268o;

    /* renamed from: p, reason: collision with root package name */
    public float f269p;

    /* renamed from: q, reason: collision with root package name */
    public float f270q;

    /* renamed from: r, reason: collision with root package name */
    public float f271r;

    /* renamed from: s, reason: collision with root package name */
    public float f272s;

    /* renamed from: t, reason: collision with root package name */
    public long f273t;
    public Q u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f274v;

    /* renamed from: w, reason: collision with root package name */
    public long f275w;

    /* renamed from: x, reason: collision with root package name */
    public long f276x;

    /* renamed from: y, reason: collision with root package name */
    public int f277y;

    /* renamed from: z, reason: collision with root package name */
    public A.P f278z;

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        b0 L10 = l10.L(j10);
        return o3.Q(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, new C0038g(2, L10, this));
    }

    @Override // S0.D0
    public final boolean e() {
        return false;
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb2.append(this.f268o);
        sb2.append(", scaleY=");
        sb2.append(this.f269p);
        sb2.append(", alpha = ");
        sb2.append(this.f270q);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f271r);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=");
        sb2.append(this.f272s);
        sb2.append(", transformOrigin=");
        sb2.append((Object) W.d(this.f273t));
        sb2.append(", shape=");
        sb2.append(this.u);
        sb2.append(", clip=");
        sb2.append(this.f274v);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        AbstractC0032a.l(this.f275w, ", spotShadowColor=", sb2);
        AbstractC0032a.l(this.f276x, ", compositingStrategy=CompositingStrategy(value=0), blendMode=", sb2);
        sb2.append((Object) M.C(this.f277y));
        sb2.append(", colorFilter=null)");
        return sb2.toString();
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
