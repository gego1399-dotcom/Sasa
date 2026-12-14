package ie;

import de.AbstractC2955f;
import de.C2957h;
import h1.AbstractC3533l;
import le.l;

/* renamed from: ie.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3760c implements InterfaceC3761d {

    /* renamed from: a, reason: collision with root package name */
    public final int f47143a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC2955f f47144b;

    /* renamed from: c, reason: collision with root package name */
    public final Yd.b f47145c;

    /* renamed from: d, reason: collision with root package name */
    public final String f47146d;

    public C3760c(int i10, AbstractC2955f abstractC2955f, Yd.b bVar, String str) {
        this.f47143a = i10;
        this.f47144b = abstractC2955f;
        this.f47145c = bVar;
        this.f47146d = str;
    }

    @Override // ie.InterfaceC3761d
    public final void a() {
        this.f47144b.d(this);
    }

    @Override // ie.InterfaceC3761d
    public final String toString() {
        Yd.b bVar = this.f47145c;
        l lVar = bVar.f18716a;
        int i10 = this.f47143a;
        if (i10 == 5) {
            StringBuilder sb2 = new StringBuilder();
            C2957h c2957h = (C2957h) bVar.f18717b.f656c;
            if (i10 != 5) {
                c2957h = c2957h.y();
            }
            sb2.append(c2957h);
            sb2.append(": ");
            sb2.append(AbstractC3533l.B(i10));
            sb2.append(": ");
            sb2.append(lVar.f51406a.e0(true));
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        C2957h c2957h2 = (C2957h) bVar.f18717b.f656c;
        if (i10 != 5) {
            c2957h2 = c2957h2.y();
        }
        sb3.append(c2957h2);
        sb3.append(": ");
        sb3.append(AbstractC3533l.B(i10));
        sb3.append(": { ");
        sb3.append(bVar.f18717b.X());
        sb3.append(": ");
        sb3.append(lVar.f51406a.e0(true));
        sb3.append(" }");
        return sb3.toString();
    }
}
