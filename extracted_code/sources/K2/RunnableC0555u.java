package K2;

/* renamed from: K2.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0555u implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9047a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9048b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f9049c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9051e;

    public /* synthetic */ RunnableC0555u(int i10, long j10, long j11, Object obj, String str) {
        this.f9047a = i10;
        this.f9051e = obj;
        this.f9048b = str;
        this.f9049c = j10;
        this.f9050d = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f9047a;
        C0557w c0557w = (C0557w) this.f9051e;
        switch (i10) {
            case 0:
                I2.C c2 = c0557w.f9056b;
                String str = C2.P.f2293a;
                J2.d dVar = c2.f6940a.f7011t;
                J2.a k10 = dVar.k();
                dVar.l(k10, 1008, new A0.x(k10, this.f9048b, this.f9050d, this.f9049c));
                break;
            default:
                I2.C c4 = c0557w.f9056b;
                String str2 = C2.P.f2293a;
                J2.d dVar2 = c4.f6940a.f7011t;
                J2.a k11 = dVar2.k();
                dVar2.l(k11, 1016, new J2.c(k11, this.f9048b, this.f9050d, this.f9049c));
                break;
        }
    }
}
