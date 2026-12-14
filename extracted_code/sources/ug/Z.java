package ug;

import android.bluetooth.le.BluetoothLeAdvertiser;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import mi.K0;

/* loaded from: classes4.dex */
public final /* synthetic */ class Z implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55609a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f55610b;

    public /* synthetic */ Z(h0 h0Var, int i10) {
        this.f55609a = i10;
        this.f55610b = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Unit unit;
        int i10 = this.f55609a;
        h0 h0Var = this.f55610b;
        switch (i10) {
            case 0:
                try {
                    Result.Companion companion = Result.INSTANCE;
                    BluetoothLeAdvertiser bluetoothLeAdvertiser = h0Var.f55672g;
                    if (bluetoothLeAdvertiser != null) {
                        bluetoothLeAdvertiser.stopAdvertising(h0Var.f55679p);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m66constructorimpl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m66constructorimpl(ResultKt.createFailure(th2));
                }
                h0Var.g();
                EnumC4949v enumC4949v = EnumC4949v.f55775c;
                h0Var.f55677l = enumC4949v;
                h0Var.f55670e.a(enumC4949v, null, new K0(17));
                break;
            default:
                h0Var.f55670e.a(EnumC4949v.f55777e, null, new K0(25));
                break;
        }
    }
}
