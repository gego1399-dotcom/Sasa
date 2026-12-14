package v;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import b.InterfaceC1421a;
import i1.ExecutorC3638A;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import ug.f0;

/* renamed from: v.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC5010b extends Binder implements InterfaceC1421a {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorC3638A f56503a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4479d f56504b;

    public BinderC5010b(C4479d c4479d) {
        this.f56504b = c4479d;
        attachInterface(this, InterfaceC1421a.f22613k);
        this.f56503a = new ExecutorC3638A(1, new Handler(Looper.getMainLooper()));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        long clearCallingIdentity;
        Bundle EMPTY = Bundle.EMPTY;
        String str = InterfaceC1421a.f22613k;
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i10 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        ExecutorC3638A executorC3638A = this.f56503a;
        C4479d c4479d = this.f56504b;
        if (i10 == 2) {
            int readInt = parcel.readInt();
            Bundle bundle = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
            if (c4479d != null) {
                clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    executorC3638A.execute(new e.l(c4479d, readInt, bundle, 9));
                    return true;
                } finally {
                }
            }
        } else if (i10 == 3) {
            String readString = parcel.readString();
            Bundle bundle2 = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
            if (c4479d != null) {
                clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    executorC3638A.execute(new f0(c4479d, readString, bundle2));
                    return true;
                } finally {
                }
            }
        } else {
            if (i10 == 4) {
                String callbackName = parcel.readString();
                Bundle args = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
                if (c4479d != null) {
                    clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        Intrinsics.d(callbackName, "callbackName");
                        Intrinsics.d(args, "args");
                        Intrinsics.c(EMPTY, "EMPTY");
                    } finally {
                    }
                }
                parcel2.writeNoException();
                if (EMPTY == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                EMPTY.writeToParcel(parcel2, 1);
                return true;
            }
            if (i10 != 5) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            Bundle bundle3 = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
            if (c4479d != null) {
                clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    executorC3638A.execute(new q9.j(9, c4479d, bundle3));
                    return true;
                } finally {
                }
            }
        }
        return true;
    }
}
