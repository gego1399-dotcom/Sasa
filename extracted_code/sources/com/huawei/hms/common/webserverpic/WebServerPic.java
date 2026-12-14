package com.huawei.hms.common.webserverpic;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.common.internal.safeparcel.SafeParcelWriter;
import com.huawei.hms.flutter.map.constants.Param;
import j0.f;
import java.util.Locale;

/* loaded from: classes4.dex */
public class WebServerPic {
    public static final Parcelable.Creator<WebServerPic> CREATOR = new WebServerPicCreator();

    /* renamed from: a, reason: collision with root package name */
    private final Uri f33897a;

    /* renamed from: b, reason: collision with root package name */
    private final int f33898b;

    /* renamed from: c, reason: collision with root package name */
    private final int f33899c;

    public WebServerPic(Uri uri, int i10, int i11) throws IllegalArgumentException {
        this.f33897a = uri;
        this.f33898b = i10;
        this.f33899c = i11;
        if (uri == null) {
            throw new IllegalArgumentException("url is not able to be null");
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("width and height should be positive or 0");
        }
    }

    public final int getHeight() {
        return this.f33899c;
    }

    public final Uri getUrl() {
        return this.f33897a;
    }

    public final int getWidth() {
        return this.f33898b;
    }

    public final String toString() {
        Locale locale = Locale.ENGLISH;
        int i10 = this.f33898b;
        int i11 = this.f33899c;
        String uri = this.f33897a.toString();
        StringBuilder k10 = f.k(i10, i11, "Image ", Param.f34045X, " ");
        k10.append(uri);
        return k10.toString();
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        Preconditions.checkNotNull(parcel);
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, getUrl(), i10, false);
        SafeParcelWriter.writeInt(parcel, 2, getWidth());
        SafeParcelWriter.writeInt(parcel, 3, getHeight());
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public WebServerPic(Uri uri) throws IllegalArgumentException {
        this(uri, 0, 0);
    }
}
