package c3;

/* loaded from: classes.dex */
public final /* synthetic */ class O implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W f23297b;

    public /* synthetic */ O(W w6, int i10) {
        this.f23296a = i10;
        this.f23297b = w6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23296a) {
            case 0:
                this.f23297b.f23335K = true;
                break;
            case 1:
                this.f23297b.z();
                break;
            default:
                W w6 = this.f23297b;
                if (!w6.f23341Q) {
                    InterfaceC1581z interfaceC1581z = w6.f23358s;
                    interfaceC1581z.getClass();
                    interfaceC1581z.j(w6);
                    break;
                }
                break;
        }
    }
}
