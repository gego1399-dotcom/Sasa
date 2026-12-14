package android.support.v4.media;

import V3.C0984n;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C0984n(6);

    /* renamed from: a, reason: collision with root package name */
    public final int f20178a;

    /* renamed from: b, reason: collision with root package name */
    public final float f20179b;

    public RatingCompat(int i10, float f6) {
        this.f20178a = i10;
        this.f20179b = f6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f20178a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.f20178a);
        sb2.append(" rating=");
        float f6 = this.f20179b;
        sb2.append(f6 < BitmapDescriptorFactory.HUE_RED ? "unrated" : String.valueOf(f6));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f20178a);
        parcel.writeFloat(this.f20179b);
    }
}
