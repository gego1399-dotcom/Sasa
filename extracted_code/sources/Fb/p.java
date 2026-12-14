package Fb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.I;
import com.google.android.gms.common.api.ApiMetadata;
import com.google.android.gms.common.api.ComplianceOptions;
import com.google.android.gms.common.api.Scope;

/* loaded from: classes3.dex */
public final class p implements Parcelable.Creator {

    /* renamed from: b, reason: collision with root package name */
    public static final p f5109b = new p(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5110a;

    public /* synthetic */ p(int i10) {
        this.f5110a = i10;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f5110a) {
            case 0:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return ApiMetadata.getEmptyInstance();
                }
                int V1 = I.V1(parcel);
                boolean z5 = false;
                ComplianceOptions complianceOptions = null;
                while (parcel.dataPosition() < V1) {
                    int readInt = parcel.readInt();
                    char c2 = (char) readInt;
                    if (c2 == 1) {
                        complianceOptions = (ComplianceOptions) I.q0(parcel, readInt, ComplianceOptions.CREATOR);
                    } else if (c2 != 2) {
                        I.K1(parcel, readInt);
                    } else {
                        z5 = I.w1(parcel, readInt);
                    }
                }
                I.U0(parcel, V1);
                return new ApiMetadata(complianceOptions, z5);
            case 1:
                int V12 = I.V1(parcel);
                int i10 = 0;
                boolean z6 = true;
                int i11 = 0;
                int i12 = 0;
                while (parcel.dataPosition() < V12) {
                    int readInt2 = parcel.readInt();
                    char c4 = (char) readInt2;
                    if (c4 == 1) {
                        i10 = I.C1(parcel, readInt2);
                    } else if (c4 == 2) {
                        i11 = I.C1(parcel, readInt2);
                    } else if (c4 == 3) {
                        i12 = I.C1(parcel, readInt2);
                    } else if (c4 != 4) {
                        I.K1(parcel, readInt2);
                    } else {
                        z6 = I.w1(parcel, readInt2);
                    }
                }
                I.U0(parcel, V12);
                return new ComplianceOptions(i10, i11, i12, z6);
            default:
                int V13 = I.V1(parcel);
                String str = null;
                int i13 = 0;
                while (parcel.dataPosition() < V13) {
                    int readInt3 = parcel.readInt();
                    char c10 = (char) readInt3;
                    if (c10 == 1) {
                        i13 = I.C1(parcel, readInt3);
                    } else if (c10 != 2) {
                        I.K1(parcel, readInt3);
                    } else {
                        str = I.t0(parcel, readInt3);
                    }
                }
                I.U0(parcel, V13);
                return new Scope(i13, str);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        switch (this.f5110a) {
            case 0:
                return new ApiMetadata[i10];
            case 1:
                return new ComplianceOptions[i10];
            default:
                return new Scope[i10];
        }
    }
}
