package K2;

/* renamed from: K2.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0551p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9031a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0557w f9032b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Exception f9033c;

    public /* synthetic */ RunnableC0551p(C0557w c0557w, Exception exc, int i10) {
        this.f9031a = i10;
        this.f9032b = c0557w;
        this.f9033c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f9031a;
        Exception exc = this.f9033c;
        C0557w c0557w = this.f9032b;
        switch (i10) {
            case 0:
                I2.C c2 = c0557w.f9056b;
                String str = C2.P.f2293a;
                J2.d dVar = c2.f6940a.f7011t;
                J2.a k10 = dVar.k();
                dVar.l(k10, 1029, new J2.c(k10, exc, 8));
                break;
            default:
                I2.C c4 = c0557w.f9056b;
                String str2 = C2.P.f2293a;
                J2.d dVar2 = c4.f6940a.f7011t;
                J2.a k11 = dVar2.k();
                dVar2.l(k11, 1014, new J2.c(k11, exc, 22));
                break;
        }
    }
}
