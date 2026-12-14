package vc;

import android.os.Parcel;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.wallet.button.ButtonOptions;
import ic.AbstractC3748a;

/* renamed from: vc.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5051b extends Yb.a {
    public final Ub.c K0(Ub.c cVar, ButtonOptions buttonOptions) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f18701q);
        int i10 = AbstractC3748a.f47117a;
        if (cVar == null) {
            obtain.writeStrongBinder(null);
        } else {
            obtain.writeStrongBinder(cVar.asBinder());
        }
        AbstractC3748a.c(obtain, buttonOptions);
        obtain = Parcel.obtain();
        try {
            this.f18700b.transact(1, obtain, obtain, 0);
            obtain.readException();
            obtain.recycle();
            return ObjectWrapper.G0(obtain.readStrongBinder());
        } catch (RuntimeException e10) {
            throw e10;
        } finally {
            obtain.recycle();
        }
    }
}
