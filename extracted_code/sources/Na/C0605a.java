package Na;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Na.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0605a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f10647a;

    public C0605a(IBinder iBinder) {
        this.f10647a = iBinder;
    }

    public final String E0() {
        Parcel obtain = Parcel.obtain();
        Intrinsics.c(obtain, "obtain()");
        Parcel obtain2 = Parcel.obtain();
        Intrinsics.c(obtain2, "obtain()");
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            this.f10647a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean F0() {
        Parcel obtain = Parcel.obtain();
        Intrinsics.c(obtain, "obtain()");
        Parcel obtain2 = Parcel.obtain();
        Intrinsics.c(obtain2, "obtain()");
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            obtain.writeInt(1);
            this.f10647a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f10647a;
    }
}
