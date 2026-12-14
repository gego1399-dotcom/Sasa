package fc;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.recaptchabase.ExecuteResult;
import com.google.android.gms.recaptchabase.InitResult;
import kotlin.jvm.internal.Intrinsics;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class e extends Binder implements InterfaceC3296b, IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44654a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4874j f44655b;

    public e(int i10, C4874j c4874j) {
        this.f44654a = i10;
        this.f44655b = c4874j;
        attachInterface(this, "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseCallbacks");
    }

    private final void E0(Status status, ExecuteResult executeResult) {
    }

    private final void F0(Status status, InitResult initResult) {
    }

    @Override // fc.InterfaceC3296b
    public final void B(Status status, InitResult initResult) {
        switch (this.f44654a) {
            case 0:
                break;
            default:
                Intrinsics.d(status, "status");
                TaskUtil.setResultOrApiException(status, initResult, this.f44655b);
                break;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i10, parcel, parcel2, i11)) {
            return true;
        }
        if (i10 == 1) {
            Status status = (Status) AbstractC3295a.a(parcel, Status.CREATOR);
            InitResult initResult = (InitResult) AbstractC3295a.a(parcel, InitResult.CREATOR);
            int dataAvail = parcel.dataAvail();
            if (dataAvail > 0) {
                throw new BadParcelableException(j0.f.f(dataAvail, "Parcel data not fully consumed, unread size: "));
            }
            B(status, initResult);
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        Status status2 = (Status) AbstractC3295a.a(parcel, Status.CREATOR);
        ExecuteResult executeResult = (ExecuteResult) AbstractC3295a.a(parcel, ExecuteResult.CREATOR);
        int dataAvail2 = parcel.dataAvail();
        if (dataAvail2 > 0) {
            throw new BadParcelableException(j0.f.f(dataAvail2, "Parcel data not fully consumed, unread size: "));
        }
        s(status2, executeResult);
        return true;
    }

    @Override // fc.InterfaceC3296b
    public final void s(Status status, ExecuteResult executeResult) {
        switch (this.f44654a) {
            case 0:
                Intrinsics.d(status, "status");
                TaskUtil.setResultOrApiException(status, executeResult, this.f44655b);
                break;
        }
    }
}
