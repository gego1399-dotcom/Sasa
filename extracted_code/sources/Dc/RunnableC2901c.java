package dc;

/* renamed from: dc.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC2901c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42061a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2899b f42062b;

    public /* synthetic */ RunnableC2901c(C2899b c2899b, int i10) {
        this.f42061a = i10;
        this.f42062b = c2899b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42061a) {
            case 0:
                ((C2921m) this.f42062b.f42053d).i3();
                break;
            default:
                ((C2921m) this.f42062b.f42053d).f3(null);
                break;
        }
    }
}
