package v1;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public Object f56599a;

    /* renamed from: b, reason: collision with root package name */
    public m f56600b;

    /* renamed from: c, reason: collision with root package name */
    public o f56601c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f56602d;

    public final void a(Object obj) {
        this.f56602d = true;
        m mVar = this.f56600b;
        if (mVar == null || !mVar.f56605b.i(obj)) {
            return;
        }
        this.f56599a = null;
        this.f56600b = null;
        this.f56601c = null;
    }

    public final void b(Throwable th2) {
        this.f56602d = true;
        m mVar = this.f56600b;
        if (mVar == null || !mVar.f56605b.j(th2)) {
            return;
        }
        this.f56599a = null;
        this.f56600b = null;
        this.f56601c = null;
    }

    public final void finalize() {
        o oVar;
        m mVar = this.f56600b;
        if (mVar != null) {
            l lVar = mVar.f56605b;
            if (!lVar.isDone()) {
                lVar.j(new j("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f56599a));
            }
        }
        if (this.f56602d || (oVar = this.f56601c) == null) {
            return;
        }
        oVar.i(null);
    }
}
