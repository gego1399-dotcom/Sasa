package Ib;

import ac.AbstractBinderC1140a;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: Ib.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC0513b extends AbstractBinderC1140a implements InterfaceC0514c {
    public static InterfaceC0514c G0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
        return queryLocalInterface instanceof InterfaceC0514c ? (InterfaceC0514c) queryLocalInterface : new z(iBinder, "com.google.android.gms.common.internal.ICancelToken", 0);
    }
}
