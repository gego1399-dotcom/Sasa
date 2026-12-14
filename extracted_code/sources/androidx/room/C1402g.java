package androidx.room;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: androidx.room.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1402g implements InterfaceC1403h {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f22467a;

    @Override // androidx.room.InterfaceC1403h
    public final void C0(InterfaceC1401f interfaceC1401f, int i10) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1403h.f22468j);
            obtain.writeStrongInterface(interfaceC1401f);
            obtain.writeInt(i10);
            this.f22467a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.room.InterfaceC1403h
    public final void S(int i10, String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1403h.f22468j);
            obtain.writeInt(i10);
            obtain.writeStringArray(strArr);
            this.f22467a.transact(3, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f22467a;
    }

    @Override // androidx.room.InterfaceC1403h
    public final int g0(InterfaceC1401f interfaceC1401f, String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1403h.f22468j);
            obtain.writeStrongInterface(interfaceC1401f);
            obtain.writeString(str);
            this.f22467a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
