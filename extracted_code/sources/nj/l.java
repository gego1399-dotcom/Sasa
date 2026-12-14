package nj;

/* loaded from: classes4.dex */
public final class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f53168b;

    public /* synthetic */ l(n nVar, int i10) {
        this.f53167a = i10;
        this.f53168b = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53167a) {
            case 0:
                n nVar = this.f53168b;
                int i10 = nVar.f53189k;
                if (i10 == 3 || i10 == 0) {
                    nVar.f53189k = 1;
                    nVar.h();
                    break;
                }
            default:
                n nVar2 = this.f53168b;
                int i11 = nVar2.f53189k;
                if (i11 == 1 || i11 == 2) {
                    nVar2.g();
                    nVar2.f53189k = 3;
                    nVar2.a("close", new Object[0]);
                    break;
                }
                break;
        }
    }
}
