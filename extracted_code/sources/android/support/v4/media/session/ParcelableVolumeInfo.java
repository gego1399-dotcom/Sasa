package android.support.v4.media.session;

import V3.C0984n;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C0984n(10);

    /* renamed from: a, reason: collision with root package name */
    public int f20184a;

    /* renamed from: b, reason: collision with root package name */
    public int f20185b;

    /* renamed from: c, reason: collision with root package name */
    public int f20186c;

    /* renamed from: d, reason: collision with root package name */
    public int f20187d;

    /* renamed from: e, reason: collision with root package name */
    public int f20188e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f20184a);
        parcel.writeInt(this.f20186c);
        parcel.writeInt(this.f20187d);
        parcel.writeInt(this.f20188e);
        parcel.writeInt(this.f20185b);
    }
}
