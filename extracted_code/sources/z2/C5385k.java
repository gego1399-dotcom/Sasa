package z2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.StreamKey;

/* renamed from: z2.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5385k implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58899a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f58899a) {
            case 0:
                return new DrmInitData(parcel);
            default:
                return new StreamKey(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f58899a) {
            case 0:
                return new DrmInitData[i10];
            default:
                return new StreamKey[i10];
        }
    }
}
