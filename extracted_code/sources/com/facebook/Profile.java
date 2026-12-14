package com.facebook;

import Rd.A0;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import xc.C5196a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/Profile;", "Landroid/os/Parcelable;", "r0/m", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class Profile implements Parcelable {
    public static final Parcelable.Creator<Profile> CREATOR = new C5196a(13);

    /* renamed from: a, reason: collision with root package name */
    public final String f26773a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26774b;

    /* renamed from: c, reason: collision with root package name */
    public final String f26775c;

    /* renamed from: d, reason: collision with root package name */
    public final String f26776d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26777e;

    /* renamed from: f, reason: collision with root package name */
    public final Uri f26778f;

    /* renamed from: g, reason: collision with root package name */
    public final Uri f26779g;

    public Profile(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        A0.J(str, User.JsonKeys.ID);
        this.f26773a = str;
        this.f26774b = str2;
        this.f26775c = str3;
        this.f26776d = str4;
        this.f26777e = str5;
        this.f26778f = uri;
        this.f26779g = uri2;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(User.JsonKeys.ID, this.f26773a);
            jSONObject.put("first_name", this.f26774b);
            jSONObject.put("middle_name", this.f26775c);
            jSONObject.put("last_name", this.f26776d);
            jSONObject.put("name", this.f26777e);
            Uri uri = this.f26778f;
            if (uri != null) {
                jSONObject.put("link_uri", uri.toString());
            }
            Uri uri2 = this.f26779g;
            if (uri2 != null) {
                jSONObject.put("picture_uri", uri2.toString());
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        Uri uri2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Profile)) {
            return false;
        }
        String str5 = this.f26773a;
        return ((str5 == null && ((Profile) obj).f26773a == null) || Intrinsics.areEqual(str5, ((Profile) obj).f26773a)) && (((str = this.f26774b) == null && ((Profile) obj).f26774b == null) || Intrinsics.areEqual(str, ((Profile) obj).f26774b)) && ((((str2 = this.f26775c) == null && ((Profile) obj).f26775c == null) || Intrinsics.areEqual(str2, ((Profile) obj).f26775c)) && ((((str3 = this.f26776d) == null && ((Profile) obj).f26776d == null) || Intrinsics.areEqual(str3, ((Profile) obj).f26776d)) && ((((str4 = this.f26777e) == null && ((Profile) obj).f26777e == null) || Intrinsics.areEqual(str4, ((Profile) obj).f26777e)) && ((((uri = this.f26778f) == null && ((Profile) obj).f26778f == null) || Intrinsics.areEqual(uri, ((Profile) obj).f26778f)) && (((uri2 = this.f26779g) == null && ((Profile) obj).f26779g == null) || Intrinsics.areEqual(uri2, ((Profile) obj).f26779g))))));
    }

    public final int hashCode() {
        String str = this.f26773a;
        int hashCode = 527 + (str != null ? str.hashCode() : 0);
        String str2 = this.f26774b;
        if (str2 != null) {
            hashCode = (hashCode * 31) + str2.hashCode();
        }
        String str3 = this.f26775c;
        if (str3 != null) {
            hashCode = (hashCode * 31) + str3.hashCode();
        }
        String str4 = this.f26776d;
        if (str4 != null) {
            hashCode = (hashCode * 31) + str4.hashCode();
        }
        String str5 = this.f26777e;
        if (str5 != null) {
            hashCode = (hashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f26778f;
        if (uri != null) {
            hashCode = (hashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f26779g;
        if (uri2 != null) {
            return uri2.hashCode() + (hashCode * 31);
        }
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        dest.writeString(this.f26773a);
        dest.writeString(this.f26774b);
        dest.writeString(this.f26775c);
        dest.writeString(this.f26776d);
        dest.writeString(this.f26777e);
        Uri uri = this.f26778f;
        dest.writeString(uri == null ? null : uri.toString());
        Uri uri2 = this.f26779g;
        dest.writeString(uri2 != null ? uri2.toString() : null);
    }

    public Profile(JSONObject jSONObject) {
        this.f26773a = jSONObject.optString(User.JsonKeys.ID, null);
        this.f26774b = jSONObject.optString("first_name", null);
        this.f26775c = jSONObject.optString("middle_name", null);
        this.f26776d = jSONObject.optString("last_name", null);
        this.f26777e = jSONObject.optString("name", null);
        String optString = jSONObject.optString("link_uri", null);
        this.f26778f = optString == null ? null : Uri.parse(optString);
        String optString2 = jSONObject.optString("picture_uri", null);
        this.f26779g = optString2 != null ? Uri.parse(optString2) : null;
    }

    public Profile(Parcel parcel) {
        this.f26773a = parcel.readString();
        this.f26774b = parcel.readString();
        this.f26775c = parcel.readString();
        this.f26776d = parcel.readString();
        this.f26777e = parcel.readString();
        String readString = parcel.readString();
        this.f26778f = readString == null ? null : Uri.parse(readString);
        String readString2 = parcel.readString();
        this.f26779g = readString2 != null ? Uri.parse(readString2) : null;
    }
}
