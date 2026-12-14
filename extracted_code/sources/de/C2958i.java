package de;

/* renamed from: de.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2958i implements be.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42397a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2957h f42398b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f42399c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ge.j f42400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f42401e;

    public /* synthetic */ C2958i(p pVar, C2957h c2957h, long j10, ge.j jVar, int i10) {
        this.f42397a = i10;
        this.f42401e = pVar;
        this.f42398b = c2957h;
        this.f42399c = j10;
        this.f42400d = jVar;
    }

    @Override // be.u
    public final void p(String str, String str2) {
        switch (this.f42397a) {
            case 0:
                Yd.c c2 = p.c(str, str2);
                p pVar = this.f42401e;
                C2957h c2957h = this.f42398b;
                p.d(pVar, "updateChildren", c2957h, c2);
                p.e(pVar, this.f42399c, c2957h, c2);
                pVar.i(this.f42400d, c2, c2957h);
                break;
            default:
                Yd.c c4 = p.c(str, str2);
                p pVar2 = this.f42401e;
                C2957h c2957h2 = this.f42398b;
                p.d(pVar2, "setValue", c2957h2, c4);
                p.e(pVar2, this.f42399c, c2957h2, c4);
                pVar2.i(this.f42400d, c4, c2957h2);
                break;
        }
    }
}
