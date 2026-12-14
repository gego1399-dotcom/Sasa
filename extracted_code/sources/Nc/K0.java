package nc;

/* loaded from: classes3.dex */
public final class K0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52363a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4416t0 f52364b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f52365c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f52366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O0 f52367e;

    public /* synthetic */ K0(O0 o02, C4416t0 c4416t0, long j10, boolean z5, int i10) {
        this.f52363a = i10;
        this.f52364b = c4416t0;
        this.f52365c = j10;
        this.f52366d = z5;
        this.f52367e = o02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52363a) {
            case 0:
                O0 o02 = this.f52367e;
                C4416t0 c4416t0 = this.f52364b;
                o02.j0(c4416t0);
                o02.U(c4416t0, this.f52365c, this.f52366d);
                break;
            default:
                O0 o03 = this.f52367e;
                C4416t0 c4416t02 = this.f52364b;
                o03.j0(c4416t02);
                o03.U(c4416t02, this.f52365c, this.f52366d);
                break;
        }
    }
}
