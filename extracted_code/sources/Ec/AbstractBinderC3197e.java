package ec;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: ec.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC3197e extends Yb.h implements f {
    public static f I0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
        return queryLocalInterface instanceof f ? (f) queryLocalInterface : new C3196d(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", 3);
    }
}
