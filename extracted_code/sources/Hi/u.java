package hi;

/* loaded from: classes4.dex */
public final class u implements Sh.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f46431a;

    public u(p pVar) {
        this.f46431a = pVar;
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        p pVar = this.f46431a;
        pVar.f46418a = null;
        pVar.b();
    }

    @Override // Sh.i
    public final void onListen(Object obj, Sh.g gVar) {
        p pVar = this.f46431a;
        pVar.f46418a = (Sh.h) gVar;
        pVar.b();
    }
}
