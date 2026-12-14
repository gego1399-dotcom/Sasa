package qc;

import ac.AbstractBinderC1140a;
import ac.AbstractC1141b;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.L;
import com.google.android.gms.signin.internal.zak;

/* renamed from: qc.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC4654a extends AbstractBinderC1140a {
    @Override // ac.AbstractBinderC1140a
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        switch (i10) {
            case 3:
                AbstractC1141b.b(parcel);
                break;
            case 4:
                AbstractC1141b.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                AbstractC1141b.b(parcel);
                break;
            case 7:
                AbstractC1141b.b(parcel);
                break;
            case 8:
                zak zakVar = (zak) AbstractC1141b.a(parcel, zak.CREATOR);
                AbstractC1141b.b(parcel);
                A a2 = (A) this;
                a2.f28755q.post(new L(3, a2, zakVar));
                break;
            case 9:
                AbstractC1141b.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
