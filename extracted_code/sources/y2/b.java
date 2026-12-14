package Y2;

import S0.C0;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18589a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f18590b;

    public /* synthetic */ b(c cVar, int i10) {
        this.f18589a = i10;
        this.f18590b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18589a) {
            case 0:
                C0 c0 = this.f18590b.f18593c;
                if (((c) c0.f14641f) != null) {
                    c0.g();
                    break;
                }
                break;
            default:
                C0 c02 = this.f18590b.f18593c;
                if (((c) c02.f14641f) != null && (c02.f14636a & 3) != 0) {
                    c02.g();
                    break;
                }
                break;
        }
    }
}
