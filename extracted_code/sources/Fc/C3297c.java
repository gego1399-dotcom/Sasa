package fc;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: fc.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3297c implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f44653a;

    public C3297c(IBinder iBinder) {
        this.f44653a = iBinder;
    }

    public final void E0(int i10, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f44653a.transact(i10, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f44653a;
    }
}
