package v;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import b.InterfaceC1426f;

/* loaded from: classes3.dex */
public final class n extends Binder implements InterfaceC1426f {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f56543a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f56544b;

    public n(p pVar) {
        this.f56544b = pVar;
        attachInterface(this, InterfaceC1426f.n);
        this.f56543a = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        final boolean z5;
        String str = InterfaceC1426f.n;
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i10 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        final p pVar = this.f56544b;
        Handler handler = this.f56543a;
        if (i10 == 2) {
            z5 = parcel.readInt() != 0;
            final Bundle bundle = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
            final int i12 = 1;
            handler.post(new Runnable() { // from class: v.m
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i12) {
                        case 0:
                            pVar.onSessionEnded(z5, bundle);
                            break;
                        default:
                            pVar.onVerticalScrollEvent(z5, bundle);
                            break;
                    }
                }
            });
            return true;
        }
        if (i10 == 3) {
            handler.post(new e.l(pVar, parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null), 10));
            return true;
        }
        if (i10 != 4) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        z5 = parcel.readInt() != 0;
        final Bundle bundle2 = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
        final int i13 = 0;
        handler.post(new Runnable() { // from class: v.m
            @Override // java.lang.Runnable
            public final void run() {
                switch (i13) {
                    case 0:
                        pVar.onSessionEnded(z5, bundle2);
                        break;
                    default:
                        pVar.onVerticalScrollEvent(z5, bundle2);
                        break;
                }
            }
        });
        return true;
    }
}
