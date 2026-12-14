package Kb;

import ac.AbstractC1141b;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.TelemetryData;

/* loaded from: classes3.dex */
public final class e extends Yb.a {
    public e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 1);
    }

    public final void K0(TelemetryData telemetryData) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f18701q);
        int i10 = AbstractC1141b.f19905a;
        if (telemetryData == null) {
            obtain.writeInt(0);
        } else {
            obtain.writeInt(1);
            telemetryData.writeToParcel(obtain, 0);
        }
        try {
            this.f18700b.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
