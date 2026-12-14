package d;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.os.ResultReceiver;

/* renamed from: d.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2815c extends Binder implements InterfaceC2814b {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f41535b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f41536a;

    public BinderC2815c(ResultReceiver resultReceiver) {
        this.f41536a = resultReceiver;
        attachInterface(this, InterfaceC2814b.f41534p);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String str = InterfaceC2814b.f41534p;
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i10 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        this.f41536a.a(parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
        return true;
    }
}
