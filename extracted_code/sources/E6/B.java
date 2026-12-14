package E6;

import java.util.HashMap;

/* loaded from: classes3.dex */
public final class B implements com.bumptech.glide.load.data.d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3963a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3964b;

    public B() {
        this.f3963a = new HashMap();
        this.f3964b = new HashMap();
    }

    @Override // com.bumptech.glide.load.data.d
    public void c(Exception exc) {
        I i10 = (I) this.f3964b;
        I6.p pVar = (I6.p) this.f3963a;
        I6.p pVar2 = i10.f3998f;
        if (pVar2 == null || pVar2 != pVar) {
            return;
        }
        I i11 = (I) this.f3964b;
        I6.p pVar3 = (I6.p) this.f3963a;
        j jVar = i11.f3994b;
        C0292f c0292f = i11.f3999g;
        com.bumptech.glide.load.data.e eVar = pVar3.f7553c;
        jVar.c(c0292f, exc, eVar, eVar.d());
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(Object obj) {
        I i10 = (I) this.f3964b;
        I6.p pVar = (I6.p) this.f3963a;
        I6.p pVar2 = i10.f3998f;
        if (pVar2 == null || pVar2 != pVar) {
            return;
        }
        I i11 = (I) this.f3964b;
        I6.p pVar3 = (I6.p) this.f3963a;
        l lVar = i11.f3993a.f4030p;
        if (obj != null && lVar.a(pVar3.f7553c.d())) {
            i11.f3997e = obj;
            i11.f3994b.k(2);
        } else {
            j jVar = i11.f3994b;
            C6.f fVar = pVar3.f7551a;
            com.bumptech.glide.load.data.e eVar = pVar3.f7553c;
            jVar.b(fVar, obj, eVar, eVar.d(), i11.f3999g);
        }
    }

    public B(I i10, I6.p pVar) {
        this.f3964b = i10;
        this.f3963a = pVar;
    }
}
