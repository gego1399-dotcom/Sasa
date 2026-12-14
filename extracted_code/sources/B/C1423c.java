package b;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import v.BinderC5010b;
import v.g;
import v.n;

/* renamed from: b.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1423c implements InterfaceC1425e {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f22615a;

    public final boolean E0(g gVar, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(gVar);
            android.support.v4.media.session.a.N(obtain, bundle);
            this.f22615a.transact(13, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean F0(g gVar, Uri uri, Bundle bundle, List list) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(gVar);
            android.support.v4.media.session.a.N(obtain, uri);
            android.support.v4.media.session.a.N(obtain, bundle);
            if (list == null) {
                obtain.writeInt(-1);
            } else {
                int size = list.size();
                obtain.writeInt(size);
                for (int i10 = 0; i10 < size; i10++) {
                    android.support.v4.media.session.a.N(obtain, (Parcelable) list.get(i10));
                }
            }
            this.f22615a.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean G0(BinderC5010b binderC5010b, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(binderC5010b);
            android.support.v4.media.session.a.N(obtain, bundle);
            this.f22615a.transact(18, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean H0(g gVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(gVar);
            this.f22615a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final int I0(g gVar, String str, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(gVar);
            obtain.writeString(str);
            android.support.v4.media.session.a.N(obtain, bundle);
            this.f22615a.transact(8, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean J0(g gVar, Uri uri) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(gVar);
            android.support.v4.media.session.a.N(obtain, uri);
            this.f22615a.transact(7, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean K0(g gVar, Uri uri, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(gVar);
            android.support.v4.media.session.a.N(obtain, uri);
            android.support.v4.media.session.a.N(obtain, bundle);
            this.f22615a.transact(11, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean L0(g gVar, n nVar, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(gVar);
            obtain.writeStrongBinder(nVar);
            android.support.v4.media.session.a.N(obtain, bundle);
            this.f22615a.transact(14, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean M0(g gVar, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(gVar);
            android.support.v4.media.session.a.N(obtain, bundle);
            this.f22615a.transact(6, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean N0(g gVar, int i10, Uri uri, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeStrongInterface(gVar);
            obtain.writeInt(i10);
            android.support.v4.media.session.a.N(obtain, uri);
            android.support.v4.media.session.a.N(obtain, bundle);
            this.f22615a.transact(9, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean O0() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC1425e.m);
            obtain.writeLong(0L);
            this.f22615a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f22615a;
    }
}
