package B;

/* loaded from: classes3.dex */
public final class M0 implements h0.H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1050a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I0 f1051b;

    public /* synthetic */ M0(I0 i02, int i10) {
        this.f1050a = i10;
        this.f1051b = i02;
    }

    @Override // h0.H
    public final void dispose() {
        switch (this.f1050a) {
            case 0:
                I0 i02 = this.f1051b;
                i02.j();
                i02.f1015a.I2();
                break;
            default:
                I0 i03 = this.f1051b;
                i03.j();
                i03.f1015a.I2();
                break;
        }
    }
}
