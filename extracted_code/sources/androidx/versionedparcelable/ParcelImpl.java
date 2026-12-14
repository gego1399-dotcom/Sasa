package androidx.versionedparcelable;

import A4.b;
import A4.c;
import android.os.Parcel;
import android.os.Parcelable;
import lc.m;

/* loaded from: classes3.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new m(1);

    /* renamed from: a, reason: collision with root package name */
    public final c f22570a;

    public ParcelImpl(Parcel parcel) {
        this.f22570a = new b(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        new b(parcel).k(this.f22570a);
    }
}
