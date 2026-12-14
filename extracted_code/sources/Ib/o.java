package Ib;

import ac.AbstractBinderC1140a;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes3.dex */
public abstract class o extends AbstractBinderC1140a implements p {
    public static p G0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return queryLocalInterface instanceof p ? (p) queryLocalInterface : new n(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi", 0);
    }
}
