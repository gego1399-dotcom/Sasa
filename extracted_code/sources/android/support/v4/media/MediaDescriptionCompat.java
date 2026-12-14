package android.support.v4.media;

import V3.C0984n;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C0984n(4);

    /* renamed from: a, reason: collision with root package name */
    public final String f20168a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f20169b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f20170c;

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f20171d;

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f20172e;

    /* renamed from: f, reason: collision with root package name */
    public final Uri f20173f;

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f20174g;

    /* renamed from: h, reason: collision with root package name */
    public final Uri f20175h;

    /* renamed from: i, reason: collision with root package name */
    public Object f20176i;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f20168a = str;
        this.f20169b = charSequence;
        this.f20170c = charSequence2;
        this.f20171d = charSequence3;
        this.f20172e = bitmap;
        this.f20173f = uri;
        this.f20174g = bundle;
        this.f20175h = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f20169b) + ", " + ((Object) this.f20170c) + ", " + ((Object) this.f20171d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Object obj = this.f20176i;
        if (obj == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f20168a);
            builder.setTitle(this.f20169b);
            builder.setSubtitle(this.f20170c);
            builder.setDescription(this.f20171d);
            builder.setIconBitmap(this.f20172e);
            builder.setIconUri(this.f20173f);
            builder.setExtras(this.f20174g);
            builder.setMediaUri(this.f20175h);
            obj = builder.build();
            this.f20176i = obj;
        }
        ((MediaDescription) obj).writeToParcel(parcel, i10);
    }
}
