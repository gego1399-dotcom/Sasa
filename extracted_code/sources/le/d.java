package le;

/* loaded from: classes3.dex */
public final class d extends com.bumptech.glide.d {

    /* renamed from: e, reason: collision with root package name */
    public boolean f51394e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f51395f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f51396g;

    public d(f fVar, e eVar) {
        this.f51396g = fVar;
        this.f51395f = eVar;
    }

    @Override // com.bumptech.glide.d
    public final void Q(Object obj, Object obj2) {
        c cVar = (c) obj;
        r rVar = (r) obj2;
        boolean z5 = this.f51394e;
        e eVar = this.f51395f;
        if (!z5) {
            c cVar2 = c.f51391d;
            if (cVar.compareTo(cVar2) > 0) {
                this.f51394e = true;
                eVar.S(cVar2, this.f51396g.j0());
            }
        }
        eVar.S(cVar, rVar);
    }
}
