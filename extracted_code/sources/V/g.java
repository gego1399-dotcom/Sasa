package v;

import a.AbstractC1046a;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import b.InterfaceC1422b;
import com.shakebugs.shake.internal.T1;

/* loaded from: classes3.dex */
public final class g extends Binder implements InterfaceC1422b {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f56524a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC5009a f56525b;

    public g(AbstractC5009a abstractC5009a) {
        this.f56525b = abstractC5009a;
        attachInterface(this, InterfaceC1422b.f22614l);
        this.f56524a = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String str = InterfaceC1422b.f22614l;
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i10 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        Handler handler = this.f56524a;
        AbstractC5009a abstractC5009a = this.f56525b;
        switch (i10) {
            case 2:
                int readInt = parcel.readInt();
                Bundle bundle = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new Dc.a(readInt, bundle, this));
                    return true;
                }
                return true;
            case 3:
                String readString = parcel.readString();
                Bundle bundle2 = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new RunnableC5012d(this, readString, bundle2, 0));
                    return true;
                }
                return true;
            case 4:
                Bundle bundle3 = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new RunnableC5011c(1, bundle3, this));
                }
                parcel2.writeNoException();
                return true;
            case 5:
                String readString2 = parcel.readString();
                Bundle bundle4 = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new RunnableC5012d(this, readString2, bundle4, 1));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                int readInt2 = parcel.readInt();
                Uri uri = (Uri) AbstractC1046a.f(parcel, Uri.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                Bundle bundle5 = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new RunnableC5013e(this, readInt2, uri, z5, bundle5));
                    return true;
                }
                return true;
            case 7:
                Bundle extraCallbackWithResult = abstractC5009a == null ? null : abstractC5009a.extraCallbackWithResult(parcel.readString(), (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                if (extraCallbackWithResult == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                extraCallbackWithResult.writeToParcel(parcel2, 1);
                return true;
            case 8:
                int readInt3 = parcel.readInt();
                int readInt4 = parcel.readInt();
                Bundle bundle6 = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new T1(this, readInt3, readInt4, bundle6));
                    return true;
                }
                return true;
            case 9:
                Bundle bundle7 = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new RunnableC5011c(2, bundle7, this));
                    return true;
                }
                return true;
            case 10:
                int readInt5 = parcel.readInt();
                int readInt6 = parcel.readInt();
                int readInt7 = parcel.readInt();
                int readInt8 = parcel.readInt();
                int readInt9 = parcel.readInt();
                Bundle bundle8 = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new RunnableC5014f(this, readInt5, readInt6, readInt7, readInt8, readInt9, bundle8));
                    return true;
                }
                return true;
            case 11:
                Bundle bundle9 = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new RunnableC5011c(3, bundle9, this));
                    return true;
                }
                return true;
            case 12:
                Bundle bundle10 = (Bundle) AbstractC1046a.f(parcel, Bundle.CREATOR);
                if (abstractC5009a != null) {
                    handler.post(new RunnableC5011c(0, bundle10, this));
                    return true;
                }
                return true;
            default:
                return super.onTransact(i10, parcel, parcel2, i11);
        }
    }
}
