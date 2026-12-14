package androidx.room;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: androidx.room.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1400e implements InterfaceC1401f {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f22465a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f22465a;
    }

    @Override // androidx.room.InterfaceC1401f
    public final void j(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1401f.f22466i);
            obtain.writeStringArray(strArr);
            this.f22465a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
