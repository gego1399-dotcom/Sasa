package ug;

import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseSettings;

/* renamed from: ug.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4927a0 extends AdvertiseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f55612a;

    public C4927a0(h0 h0Var) {
        this.f55612a = h0Var;
    }

    @Override // android.bluetooth.le.AdvertiseCallback
    public final void onStartFailure(int i10) {
        super.onStartFailure(i10);
        h0 h0Var = this.f55612a;
        h0Var.f55671f.post(new H1.j(i10, 9, h0Var));
    }

    @Override // android.bluetooth.le.AdvertiseCallback
    public final void onStartSuccess(AdvertiseSettings advertiseSettings) {
        super.onStartSuccess(advertiseSettings);
        EnumC4949v enumC4949v = EnumC4949v.f55777e;
        h0 h0Var = this.f55612a;
        h0Var.f55677l = enumC4949v;
        h0Var.f55671f.post(new Z(h0Var, 1));
    }
}
