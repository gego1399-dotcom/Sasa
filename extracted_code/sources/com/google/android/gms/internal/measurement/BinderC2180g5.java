package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.measurement.g5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2180g5 extends Q2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4874j f30214a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC2180g5(C2230l5 c2230l5, C4874j c4874j) {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
        this.f30214a = c4874j;
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        Status status = (Status) R2.a(parcel, Status.CREATOR);
        byte[] createByteArray = parcel.createByteArray();
        R2.d(parcel);
        C4874j c4874j = this.f30214a;
        if (!status.f()) {
            TaskUtil.setResultOrApiException(status, (Object) null, c4874j);
            return true;
        }
        try {
            C2155e0 c2155e0 = C2155e0.f30189a;
            int i11 = O.f29847a;
            TaskUtil.setResultOrApiException(status, C2211j6.u(createByteArray, C2155e0.f30190b), c4874j);
            return true;
        } catch (C2364z0 e10) {
            c4874j.a(e10);
            return true;
        }
    }
}
