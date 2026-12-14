package cd;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes3.dex */
public final class b implements d, IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f23693a;

    public b(IBinder iBinder) {
        this.f23693a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f23693a;
    }

    @Override // cd.d
    public final void b(String str, Bundle bundle, com.google.android.play.core.review.c cVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        obtain.writeString(str);
        int i10 = AbstractC1601a.f23692a;
        obtain.writeInt(1);
        bundle.writeToParcel(obtain, 0);
        obtain.writeStrongBinder(cVar);
        try {
            this.f23693a.transact(2, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
