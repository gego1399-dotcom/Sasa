package K2;

/* renamed from: K2.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0554t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9044a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0557w f9045b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E6.v f9046c;

    public /* synthetic */ RunnableC0554t(C0557w c0557w, E6.v vVar, int i10) {
        this.f9044a = i10;
        this.f9045b = c0557w;
        this.f9046c = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f9044a;
        E6.v vVar = this.f9046c;
        C0557w c0557w = this.f9045b;
        switch (i10) {
            case 0:
                I2.C c2 = c0557w.f9056b;
                String str = C2.P.f2293a;
                J2.d dVar = c2.f6940a.f7011t;
                J2.a k10 = dVar.k();
                dVar.l(k10, 1032, new J2.c(k10, vVar, 27));
                break;
            default:
                I2.C c4 = c0557w.f9056b;
                String str2 = C2.P.f2293a;
                J2.d dVar2 = c4.f6940a.f7011t;
                J2.a k11 = dVar2.k();
                dVar2.l(k11, 1031, new J2.c(k11, vVar, 19));
                break;
        }
    }
}
