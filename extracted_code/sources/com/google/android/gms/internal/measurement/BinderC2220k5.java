package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.measurement.k5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC2220k5 extends Q2 {

    /* renamed from: a, reason: collision with root package name */
    public final C4874j f30289a;

    public BinderC2220k5(C4874j c4874j) {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
        this.f30289a = c4874j;
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        C4874j c4874j = this.f30289a;
        switch (i10) {
            case 1:
                Status status = (Status) R2.a(parcel, Status.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status, c4874j);
                return true;
            case 2:
                Status status2 = (Status) R2.a(parcel, Status.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status2, c4874j);
                return true;
            case 3:
                Status status3 = (Status) R2.a(parcel, Status.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status3, c4874j);
                return true;
            case 4:
                Status status4 = (Status) R2.a(parcel, Status.CREATOR);
                zzjh zzjhVar = (zzjh) R2.a(parcel, zzjh.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status4, zzjhVar, c4874j);
                return true;
            case 5:
                Status status5 = (Status) R2.a(parcel, Status.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status5, c4874j);
                return true;
            case 6:
                Status status6 = (Status) R2.a(parcel, Status.CREATOR);
                zzjl zzjlVar = (zzjl) R2.a(parcel, zzjl.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status6, zzjlVar, c4874j);
                return true;
            case 7:
                Status status7 = (Status) R2.a(parcel, Status.CREATOR);
                zzjj zzjjVar = (zzjj) R2.a(parcel, zzjj.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status7, zzjjVar, c4874j);
                return true;
            case 8:
                Status status8 = (Status) R2.a(parcel, Status.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status8, c4874j);
                return true;
            case 9:
                Status status9 = (Status) R2.a(parcel, Status.CREATOR);
                zzjo zzjoVar = (zzjo) R2.a(parcel, zzjo.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status9, zzjoVar, c4874j);
                return true;
            case 10:
                Status status10 = (Status) R2.a(parcel, Status.CREATOR);
                zzjh zzjhVar2 = (zzjh) R2.a(parcel, zzjh.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status10, zzjhVar2, c4874j);
                return true;
            case 11:
                Status status11 = (Status) R2.a(parcel, Status.CREATOR);
                parcel.readLong();
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status11, (Object) null, c4874j);
                return true;
            case 12:
                Status status12 = (Status) R2.a(parcel, Status.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status12, c4874j);
                return true;
            case 13:
                Status status13 = (Status) R2.a(parcel, Status.CREATOR);
                zzjs zzjsVar = (zzjs) R2.a(parcel, zzjs.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status13, zzjsVar, c4874j);
                return true;
            case 14:
                Status status14 = (Status) R2.a(parcel, Status.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status14, c4874j);
                return true;
            case 15:
                Status status15 = (Status) R2.a(parcel, Status.CREATOR);
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status15, c4874j);
                return true;
            case 16:
                Status status16 = (Status) R2.a(parcel, Status.CREATOR);
                long readLong = parcel.readLong();
                R2.d(parcel);
                TaskUtil.setResultOrApiException(status16, Long.valueOf(readLong), c4874j);
                return true;
            default:
                return false;
        }
    }
}
