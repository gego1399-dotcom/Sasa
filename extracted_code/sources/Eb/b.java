package Eb;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.I;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.zzd;

/* loaded from: classes3.dex */
public final class b implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4169a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f4169a) {
            case 0:
                int V1 = I.V1(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < V1) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        I.K1(parcel, readInt);
                    } else {
                        intent = (Intent) I.q0(parcel, readInt, Intent.CREATOR);
                    }
                }
                I.U0(parcel, V1);
                return new CloudMessage(intent);
            default:
                return new zzd(parcel.readStrongBinder());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        switch (this.f4169a) {
            case 0:
                return new CloudMessage[i10];
            default:
                return new zzd[i10];
        }
    }
}
