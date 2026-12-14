package dc;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class X extends c1 implements W {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f42029a = 0;

    @Override // dc.c1
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        U v10;
        if (i10 == 1) {
            ((BinderC2928p0) this).F0(parcel.readString(), parcel.readString(), parcel.readString());
        } else if (i10 == 2) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                v10 = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.tagmanager.internal.ITagManagerLoadContainerCallback");
                v10 = queryLocalInterface instanceof U ? (U) queryLocalInterface : new V(readStrongBinder);
            }
            ((BinderC2928p0) this).f0(readString, readString2, readString3, v10);
        } else if (i10 == 3) {
            ((BinderC2928p0) this).X();
        } else if (i10 == 101) {
            ((BinderC2928p0) this).z0(parcel.readString(), (Bundle) i1.a(parcel, Bundle.CREATOR), parcel.readString(), parcel.readLong(), parcel.readInt() != 0);
        } else {
            if (i10 != 102) {
                return false;
            }
            ((BinderC2928p0) this).o();
        }
        parcel2.writeNoException();
        return true;
    }
}
