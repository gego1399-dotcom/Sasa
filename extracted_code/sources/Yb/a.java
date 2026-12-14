package Yb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes3.dex */
public abstract class a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18699a;

    /* renamed from: b, reason: collision with root package name */
    public final IBinder f18700b;

    /* renamed from: q, reason: collision with root package name */
    public final String f18701q;

    public /* synthetic */ a(IBinder iBinder, String str, int i10) {
        this.f18699a = i10;
        this.f18700b = iBinder;
        this.f18701q = str;
    }

    public void E0(int i10, Parcel parcel) {
        try {
            this.f18700b.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public void F0(int i10, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f18700b.transact(i10, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public Parcel G0(int i10, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f18700b.transact(i10, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e10) {
                obtain.recycle();
                throw e10;
            }
        } finally {
            parcel.recycle();
        }
    }

    public Parcel H0() {
        switch (this.f18699a) {
            case 2:
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(this.f18701q);
                return obtain;
            default:
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(this.f18701q);
                return obtain2;
        }
    }

    public Parcel I0(int i10, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f18700b.transact(i10, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e10) {
                obtain.recycle();
                throw e10;
            }
        } finally {
            parcel.recycle();
        }
    }

    public void J0(int i10, Parcel parcel) {
        Parcel obtain;
        switch (this.f18699a) {
            case 2:
                obtain = Parcel.obtain();
                try {
                    this.f18700b.transact(i10, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
            default:
                obtain = Parcel.obtain();
                try {
                    this.f18700b.transact(i10, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f18699a) {
        }
        return this.f18700b;
    }
}
