package e;

/* renamed from: e.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3081b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43064a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f43065b;

    public /* synthetic */ RunnableC3081b(n nVar, int i10) {
        this.f43064a = i10;
        this.f43065b = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43064a) {
            case 0:
                this.f43065b.invalidateMenu();
                break;
            default:
                n.g(this.f43065b);
                break;
        }
    }
}
