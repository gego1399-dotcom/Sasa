package Ub;

import ac.AbstractBinderC1140a;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;

/* loaded from: classes3.dex */
public abstract class a extends AbstractBinderC1140a implements b {
    public a() {
        super("com.google.android.gms.dynamic.IFragmentWrapper", 1);
    }

    @Override // ac.AbstractBinderC1140a
    public final boolean F0(int i10, Parcel parcel, Parcel parcel2) {
        boolean z5;
        switch (i10) {
            case 2:
                c d7 = d();
                parcel2.writeNoException();
                cc.j.b(parcel2, d7);
                return true;
            case 3:
                Bundle c2 = c();
                parcel2.writeNoException();
                int i11 = cc.j.f23683a;
                if (c2 == null) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(1);
                    c2.writeToParcel(parcel2, 1);
                }
                return true;
            case 4:
                int f6 = f();
                parcel2.writeNoException();
                parcel2.writeInt(f6);
                return true;
            case 5:
                b a2 = a();
                parcel2.writeNoException();
                cc.j.b(parcel2, a2);
                return true;
            case 6:
                c w6 = w();
                parcel2.writeNoException();
                cc.j.b(parcel2, w6);
                return true;
            case 7:
                boolean C9 = C();
                parcel2.writeNoException();
                int i12 = cc.j.f23683a;
                parcel2.writeInt(C9 ? 1 : 0);
                return true;
            case 8:
                String x10 = x();
                parcel2.writeNoException();
                parcel2.writeString(x10);
                return true;
            case 9:
                b A9 = A();
                parcel2.writeNoException();
                cc.j.b(parcel2, A9);
                return true;
            case 10:
                int D10 = D();
                parcel2.writeNoException();
                parcel2.writeInt(D10);
                return true;
            case 11:
                boolean E10 = E();
                parcel2.writeNoException();
                int i13 = cc.j.f23683a;
                parcel2.writeInt(E10 ? 1 : 0);
                return true;
            case 12:
                c z6 = z();
                parcel2.writeNoException();
                cc.j.b(parcel2, z6);
                return true;
            case 13:
                boolean O6 = O();
                parcel2.writeNoException();
                int i14 = cc.j.f23683a;
                parcel2.writeInt(O6 ? 1 : 0);
                return true;
            case 14:
                boolean F5 = F();
                parcel2.writeNoException();
                int i15 = cc.j.f23683a;
                parcel2.writeInt(F5 ? 1 : 0);
                return true;
            case 15:
                boolean i02 = i0();
                parcel2.writeNoException();
                int i16 = cc.j.f23683a;
                parcel2.writeInt(i02 ? 1 : 0);
                return true;
            case 16:
                boolean W5 = W();
                parcel2.writeNoException();
                int i17 = cc.j.f23683a;
                parcel2.writeInt(W5 ? 1 : 0);
                return true;
            case 17:
                boolean a02 = a0();
                parcel2.writeNoException();
                int i18 = cc.j.f23683a;
                parcel2.writeInt(a02 ? 1 : 0);
                return true;
            case 18:
                boolean e02 = e0();
                parcel2.writeNoException();
                int i19 = cc.j.f23683a;
                parcel2.writeInt(e02 ? 1 : 0);
                return true;
            case 19:
                boolean x02 = x0();
                parcel2.writeNoException();
                int i20 = cc.j.f23683a;
                parcel2.writeInt(x02 ? 1 : 0);
                return true;
            case 20:
                c G02 = ObjectWrapper.G0(parcel.readStrongBinder());
                cc.j.c(parcel);
                J(G02);
                parcel2.writeNoException();
                return true;
            case 21:
                int i21 = cc.j.f23683a;
                z5 = parcel.readInt() != 0;
                cc.j.c(parcel);
                H(z5);
                parcel2.writeNoException();
                return true;
            case 22:
                int i22 = cc.j.f23683a;
                z5 = parcel.readInt() != 0;
                cc.j.c(parcel);
                I(z5);
                parcel2.writeNoException();
                return true;
            case 23:
                int i23 = cc.j.f23683a;
                z5 = parcel.readInt() != 0;
                cc.j.c(parcel);
                P(z5);
                parcel2.writeNoException();
                return true;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                int i24 = cc.j.f23683a;
                z5 = parcel.readInt() != 0;
                cc.j.c(parcel);
                T(z5);
                parcel2.writeNoException();
                return true;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                Intent intent = (Intent) cc.j.a(parcel, Intent.CREATOR);
                cc.j.c(parcel);
                s0(intent);
                parcel2.writeNoException();
                return true;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                Intent intent2 = (Intent) cc.j.a(parcel, Intent.CREATOR);
                int readInt = parcel.readInt();
                cc.j.c(parcel);
                d0(readInt, intent2);
                parcel2.writeNoException();
                return true;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                c G03 = ObjectWrapper.G0(parcel.readStrongBinder());
                cc.j.c(parcel);
                G(G03);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
