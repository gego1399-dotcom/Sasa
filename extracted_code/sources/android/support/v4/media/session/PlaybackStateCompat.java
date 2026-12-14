package android.support.v4.media.session;

import Rh.C;
import V3.C0984n;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C0984n(11);

    /* renamed from: a, reason: collision with root package name */
    public final int f20189a;

    /* renamed from: b, reason: collision with root package name */
    public final long f20190b;

    /* renamed from: c, reason: collision with root package name */
    public final long f20191c;

    /* renamed from: d, reason: collision with root package name */
    public final float f20192d;

    /* renamed from: e, reason: collision with root package name */
    public final long f20193e;

    /* renamed from: f, reason: collision with root package name */
    public final int f20194f;

    /* renamed from: g, reason: collision with root package name */
    public final CharSequence f20195g;

    /* renamed from: h, reason: collision with root package name */
    public final long f20196h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f20197i;

    /* renamed from: j, reason: collision with root package name */
    public final long f20198j;

    /* renamed from: k, reason: collision with root package name */
    public final Bundle f20199k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new b();

        /* renamed from: a, reason: collision with root package name */
        public final String f20200a;

        /* renamed from: b, reason: collision with root package name */
        public final CharSequence f20201b;

        /* renamed from: c, reason: collision with root package name */
        public final int f20202c;

        /* renamed from: d, reason: collision with root package name */
        public final Bundle f20203d;

        public CustomAction(Parcel parcel) {
            this.f20200a = parcel.readString();
            this.f20201b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f20202c = parcel.readInt();
            this.f20203d = parcel.readBundle(a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f20201b) + ", mIcon=" + this.f20202c + ", mExtras=" + this.f20203d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f20200a);
            TextUtils.writeToParcel(this.f20201b, parcel, i10);
            parcel.writeInt(this.f20202c);
            parcel.writeBundle(this.f20203d);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f20189a = parcel.readInt();
        this.f20190b = parcel.readLong();
        this.f20192d = parcel.readFloat();
        this.f20196h = parcel.readLong();
        this.f20191c = parcel.readLong();
        this.f20193e = parcel.readLong();
        this.f20195g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f20197i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f20198j = parcel.readLong();
        this.f20199k = parcel.readBundle(a.class.getClassLoader());
        this.f20194f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f20189a);
        sb2.append(", position=");
        sb2.append(this.f20190b);
        sb2.append(", buffered position=");
        sb2.append(this.f20191c);
        sb2.append(", speed=");
        sb2.append(this.f20192d);
        sb2.append(", updated=");
        sb2.append(this.f20196h);
        sb2.append(", actions=");
        sb2.append(this.f20193e);
        sb2.append(", error code=");
        sb2.append(this.f20194f);
        sb2.append(", error message=");
        sb2.append(this.f20195g);
        sb2.append(", custom actions=");
        sb2.append(this.f20197i);
        sb2.append(", active item id=");
        return C.l(this.f20198j, "}", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f20189a);
        parcel.writeLong(this.f20190b);
        parcel.writeFloat(this.f20192d);
        parcel.writeLong(this.f20196h);
        parcel.writeLong(this.f20191c);
        parcel.writeLong(this.f20193e);
        TextUtils.writeToParcel(this.f20195g, parcel, i10);
        parcel.writeTypedList(this.f20197i);
        parcel.writeLong(this.f20198j);
        parcel.writeBundle(this.f20199k);
        parcel.writeInt(this.f20194f);
    }
}
