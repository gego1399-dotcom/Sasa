package o2;

import S0.C0;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.util.Objects;

/* renamed from: o2.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC4484i extends Binder implements Xl.e {

    /* renamed from: a, reason: collision with root package name */
    public final v1.i f53359a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0 f53360b;

    public BinderC4484i(C0 c0, v1.i iVar) {
        this.f53360b = c0;
        attachInterface(this, Xl.e.f18506e);
        this.f53359a = iVar;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        long clearCallingIdentity;
        String str = Xl.e.f18506e;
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
        v1.i iVar = this.f53359a;
        C0 c0 = this.f53360b;
        if (i10 == 1) {
            String readString = parcel.readString();
            Objects.requireNonNull(readString);
            c0.w(iVar);
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                iVar.a(readString);
                return true;
            } finally {
            }
        }
        if (i10 != 2) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        int readInt = parcel.readInt();
        String readString2 = parcel.readString();
        Objects.requireNonNull(readString2);
        c0.w(iVar);
        clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            c0.p(iVar, readInt, readString2);
            return true;
        } finally {
        }
    }
}
