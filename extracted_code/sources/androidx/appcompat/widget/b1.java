package androidx.appcompat.widget;

/* loaded from: classes3.dex */
public final /* synthetic */ class b1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20491a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f20492b;

    public /* synthetic */ b1(Toolbar toolbar, int i10) {
        this.f20491a = i10;
        this.f20492b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20491a) {
            case 0:
                this.f20492b.collapseActionView();
                break;
            default:
                this.f20492b.invalidateMenu();
                break;
        }
    }
}
