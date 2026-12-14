package androidx.media3.common;

import C2.P;
import android.os.Parcel;
import android.os.Parcelable;
import z2.C5385k;

/* loaded from: classes3.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new C5385k(1);

    /* renamed from: a, reason: collision with root package name */
    public final int f21778a;

    /* renamed from: b, reason: collision with root package name */
    public final int f21779b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21780c;

    static {
        P.L(0);
        P.L(1);
        P.L(2);
    }

    public StreamKey(int i10, int i11, int i12) {
        this.f21778a = i10;
        this.f21779b = i11;
        this.f21780c = i12;
    }

    @Override // java.lang.Comparable
    public final int compareTo(StreamKey streamKey) {
        StreamKey streamKey2 = streamKey;
        int i10 = this.f21778a - streamKey2.f21778a;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f21779b - streamKey2.f21779b;
        return i11 == 0 ? this.f21780c - streamKey2.f21780c : i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.f21778a == streamKey.f21778a && this.f21779b == streamKey.f21779b && this.f21780c == streamKey.f21780c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f21778a * 31) + this.f21779b) * 31) + this.f21780c;
    }

    public final String toString() {
        return this.f21778a + "." + this.f21779b + "." + this.f21780c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f21778a);
        parcel.writeInt(this.f21779b);
        parcel.writeInt(this.f21780c);
    }

    public StreamKey(Parcel parcel) {
        this.f21778a = parcel.readInt();
        this.f21779b = parcel.readInt();
        this.f21780c = parcel.readInt();
    }
}
