package o2;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes3.dex */
public final class n extends Binder implements Xl.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f53370a;

    public n(o oVar) {
        this.f53370a = oVar;
        attachInterface(this, Xl.f.f18507f);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String str = Xl.f.f18507f;
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i10 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i10 == 16777215) {
            parcel2.writeNoException();
            parcel2.writeInt(1);
            return true;
        }
        if (i10 != 2) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        int readInt = parcel.readInt();
        String readString = parcel.readString();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.f53370a.c(new v(readInt, readString));
            Binder.restoreCallingIdentity(clearCallingIdentity);
            parcel2.writeNoException();
            return true;
        } catch (Throwable th2) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th2;
        }
    }
}
