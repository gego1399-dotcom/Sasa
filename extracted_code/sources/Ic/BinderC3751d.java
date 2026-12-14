package ic;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.wallet.PaymentData;
import tc.C4874j;
import uc.AbstractC4918a;

/* renamed from: ic.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC3751d extends Binder implements InterfaceC3750c, IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47118a;

    /* renamed from: b, reason: collision with root package name */
    public final C4874j f47119b;

    public BinderC3751d(int i10, C4874j c4874j) {
        this.f47118a = i10;
        attachInterface(this, "com.google.android.gms.wallet.internal.IWalletServiceCallbacks");
        this.f47119b = c4874j;
    }

    public final void E0(Status status, boolean z5) {
    }

    public final void F0(Status status, PaymentData paymentData) {
    }

    public final void G0(int i10, boolean z5) {
    }

    @Override // ic.InterfaceC3750c
    public void M(Status status, boolean z5) {
        switch (this.f47118a) {
            case 0:
                TaskUtil.setResultOrApiException(status, Boolean.valueOf(z5), this.f47119b);
                break;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // ic.InterfaceC3750c
    public void h0(int i10, boolean z5) {
        switch (this.f47118a) {
            case 0:
                TaskUtil.setResultOrApiException(new Status(i10, null, null, null), Boolean.valueOf(z5), this.f47119b);
                break;
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        boolean z5;
        if (i10 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i10, parcel, parcel2, i11)) {
            return true;
        }
        switch (i10) {
            case 1:
                parcel.readInt();
                AbstractC3748a.b(parcel);
                return true;
            case 2:
                parcel.readInt();
                AbstractC3748a.b(parcel);
                return true;
            case 3:
                int readInt = parcel.readInt();
                int i12 = AbstractC3748a.f47117a;
                z5 = parcel.readInt() != 0;
                AbstractC3748a.b(parcel);
                h0(readInt, z5);
                return true;
            case 4:
                parcel.readInt();
                AbstractC3748a.b(parcel);
                return true;
            case 5:
            default:
                return false;
            case 6:
                parcel.readInt();
                int i13 = AbstractC3748a.f47117a;
                parcel.readInt();
                AbstractC3748a.b(parcel);
                return true;
            case 7:
                AbstractC3748a.b(parcel);
                return true;
            case 8:
                AbstractC3748a.b(parcel);
                return true;
            case 9:
                Status status = (Status) AbstractC3748a.a(parcel, Status.CREATOR);
                z5 = parcel.readInt() != 0;
                AbstractC3748a.b(parcel);
                M(status, z5);
                return true;
            case 10:
                AbstractC3748a.b(parcel);
                return true;
            case 11:
                AbstractC3748a.b(parcel);
                return true;
            case 12:
                AbstractC3748a.b(parcel);
                return true;
            case 13:
                AbstractC3748a.b(parcel);
                return true;
            case 14:
                Status status2 = (Status) AbstractC3748a.a(parcel, Status.CREATOR);
                PaymentData paymentData = (PaymentData) AbstractC3748a.a(parcel, PaymentData.CREATOR);
                AbstractC3748a.b(parcel);
                r(status2, paymentData);
                return true;
            case 15:
                AbstractC3748a.b(parcel);
                return true;
            case 16:
                AbstractC3748a.b(parcel);
                return true;
            case 17:
                AbstractC3748a.b(parcel);
                return true;
            case 18:
                parcel.readInt();
                AbstractC3748a.b(parcel);
                return true;
            case 19:
                AbstractC3748a.b(parcel);
                return true;
            case 20:
                AbstractC3748a.b(parcel);
                return true;
        }
    }

    @Override // ic.InterfaceC3750c
    public void r(Status status, PaymentData paymentData) {
        switch (this.f47118a) {
            case 1:
                int i10 = AbstractC4918a.f55459c;
                boolean f6 = status.f();
                C4874j c4874j = this.f47119b;
                if (!f6) {
                    c4874j.a(ApiExceptionUtil.fromStatus(status));
                    break;
                } else {
                    c4874j.b(paymentData);
                    break;
                }
        }
    }
}
