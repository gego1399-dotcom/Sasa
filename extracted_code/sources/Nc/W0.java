package nc;

/* loaded from: classes.dex */
public final class W0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0 f52470a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V0 f52471b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f52472c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f52473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y0 f52474e;

    public W0(Y0 y02, V0 v02, V0 v03, long j10, boolean z5) {
        this.f52470a = v02;
        this.f52471b = v03;
        this.f52472c = j10;
        this.f52473d = z5;
        this.f52474e = y02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f52474e.H(this.f52470a, this.f52471b, this.f52472c, this.f52473d, null);
    }
}
