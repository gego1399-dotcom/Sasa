package com.oppwa.mobile.connect.checkout.dialog;

/* loaded from: classes4.dex */
public final /* synthetic */ class K implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38972a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseServiceActivity f38973b;

    public /* synthetic */ K(BaseServiceActivity baseServiceActivity, int i10) {
        this.f38972a = i10;
        this.f38973b = baseServiceActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f38972a) {
            case 0:
                this.f38973b.F();
                break;
            case 1:
                this.f38973b.x();
                break;
            case 2:
                this.f38973b.z();
                break;
            default:
                this.f38973b.G();
                break;
        }
    }
}
