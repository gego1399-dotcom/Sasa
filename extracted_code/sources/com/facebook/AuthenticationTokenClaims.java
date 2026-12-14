package com.facebook;

import A.B;
import Rd.A0;
import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.z;
import org.json.JSONArray;
import org.json.JSONObject;
import xc.C5196a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/AuthenticationTokenClaims;", "Landroid/os/Parcelable;", "r0/j", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class AuthenticationTokenClaims implements Parcelable {
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = new C5196a(10);

    /* renamed from: a, reason: collision with root package name */
    public final String f26728a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26729b;

    /* renamed from: c, reason: collision with root package name */
    public final String f26730c;

    /* renamed from: d, reason: collision with root package name */
    public final String f26731d;

    /* renamed from: e, reason: collision with root package name */
    public final long f26732e;

    /* renamed from: f, reason: collision with root package name */
    public final long f26733f;

    /* renamed from: g, reason: collision with root package name */
    public final String f26734g;

    /* renamed from: h, reason: collision with root package name */
    public final String f26735h;

    /* renamed from: i, reason: collision with root package name */
    public final String f26736i;

    /* renamed from: j, reason: collision with root package name */
    public final String f26737j;

    /* renamed from: k, reason: collision with root package name */
    public final String f26738k;

    /* renamed from: l, reason: collision with root package name */
    public final String f26739l;
    public final String m;
    public final Set n;

    /* renamed from: o, reason: collision with root package name */
    public final String f26740o;

    /* renamed from: p, reason: collision with root package name */
    public final Map f26741p;

    /* renamed from: q, reason: collision with root package name */
    public final Map f26742q;

    /* renamed from: r, reason: collision with root package name */
    public final Map f26743r;

    /* renamed from: s, reason: collision with root package name */
    public final String f26744s;

    /* renamed from: t, reason: collision with root package name */
    public final String f26745t;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(new java.net.URL(r2).getHost(), "www.facebook.com") != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AuthenticationTokenClaims(java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.<init>(java.lang.String, java.lang.String):void");
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f26728a);
        jSONObject.put("iss", this.f26729b);
        jSONObject.put("aud", this.f26730c);
        jSONObject.put("nonce", this.f26731d);
        jSONObject.put("exp", this.f26732e);
        jSONObject.put("iat", this.f26733f);
        String str = this.f26734g;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f26735h;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.f26736i;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.f26737j;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.f26738k;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f26739l;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.m;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        Set set = this.n;
        if (set != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) set));
        }
        String str8 = this.f26740o;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        Map map = this.f26741p;
        if (map != null) {
            jSONObject.put("user_age_range", new JSONObject(map));
        }
        Map map2 = this.f26742q;
        if (map2 != null) {
            jSONObject.put("user_hometown", new JSONObject(map2));
        }
        Map map3 = this.f26743r;
        if (map3 != null) {
            jSONObject.put("user_location", new JSONObject(map3));
        }
        String str9 = this.f26744s;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.f26745t;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenClaims)) {
            return false;
        }
        AuthenticationTokenClaims authenticationTokenClaims = (AuthenticationTokenClaims) obj;
        return Intrinsics.areEqual(this.f26728a, authenticationTokenClaims.f26728a) && Intrinsics.areEqual(this.f26729b, authenticationTokenClaims.f26729b) && Intrinsics.areEqual(this.f26730c, authenticationTokenClaims.f26730c) && Intrinsics.areEqual(this.f26731d, authenticationTokenClaims.f26731d) && this.f26732e == authenticationTokenClaims.f26732e && this.f26733f == authenticationTokenClaims.f26733f && Intrinsics.areEqual(this.f26734g, authenticationTokenClaims.f26734g) && Intrinsics.areEqual(this.f26735h, authenticationTokenClaims.f26735h) && Intrinsics.areEqual(this.f26736i, authenticationTokenClaims.f26736i) && Intrinsics.areEqual(this.f26737j, authenticationTokenClaims.f26737j) && Intrinsics.areEqual(this.f26738k, authenticationTokenClaims.f26738k) && Intrinsics.areEqual(this.f26739l, authenticationTokenClaims.f26739l) && Intrinsics.areEqual(this.m, authenticationTokenClaims.m) && Intrinsics.areEqual(this.n, authenticationTokenClaims.n) && Intrinsics.areEqual(this.f26740o, authenticationTokenClaims.f26740o) && Intrinsics.areEqual(this.f26741p, authenticationTokenClaims.f26741p) && Intrinsics.areEqual(this.f26742q, authenticationTokenClaims.f26742q) && Intrinsics.areEqual(this.f26743r, authenticationTokenClaims.f26743r) && Intrinsics.areEqual(this.f26744s, authenticationTokenClaims.f26744s) && Intrinsics.areEqual(this.f26745t, authenticationTokenClaims.f26745t);
    }

    public final int hashCode() {
        int e10 = C.e(B.f(B.f(C.e(C.e(C.e(C.e(527, 31, this.f26728a), 31, this.f26729b), 31, this.f26730c), 31, this.f26731d), 31, this.f26732e), 31, this.f26733f), 31, this.f26734g);
        String str = this.f26735h;
        int hashCode = (e10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26736i;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26737j;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26738k;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f26739l;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Set set = this.n;
        int hashCode7 = (hashCode6 + (set == null ? 0 : set.hashCode())) * 31;
        String str7 = this.f26740o;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map map = this.f26741p;
        int hashCode9 = (hashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.f26742q;
        int hashCode10 = (hashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map map3 = this.f26743r;
        int hashCode11 = (hashCode10 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str8 = this.f26744s;
        int hashCode12 = (hashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f26745t;
        return hashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        String jSONObject = a().toString();
        Intrinsics.c(jSONObject, "claimsJsonObject.toString()");
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        dest.writeString(this.f26728a);
        dest.writeString(this.f26729b);
        dest.writeString(this.f26730c);
        dest.writeString(this.f26731d);
        dest.writeLong(this.f26732e);
        dest.writeLong(this.f26733f);
        dest.writeString(this.f26734g);
        dest.writeString(this.f26735h);
        dest.writeString(this.f26736i);
        dest.writeString(this.f26737j);
        dest.writeString(this.f26738k);
        dest.writeString(this.f26739l);
        dest.writeString(this.m);
        Set set = this.n;
        if (set == null) {
            dest.writeStringList(null);
        } else {
            dest.writeStringList(new ArrayList(set));
        }
        dest.writeString(this.f26740o);
        dest.writeMap(this.f26741p);
        dest.writeMap(this.f26742q);
        dest.writeMap(this.f26743r);
        dest.writeString(this.f26744s);
        dest.writeString(this.f26745t);
    }

    public AuthenticationTokenClaims(Parcel parcel) {
        String readString = parcel.readString();
        A0.J(readString, "jti");
        this.f26728a = readString;
        String readString2 = parcel.readString();
        A0.J(readString2, "iss");
        this.f26729b = readString2;
        String readString3 = parcel.readString();
        A0.J(readString3, "aud");
        this.f26730c = readString3;
        String readString4 = parcel.readString();
        A0.J(readString4, "nonce");
        this.f26731d = readString4;
        this.f26732e = parcel.readLong();
        this.f26733f = parcel.readLong();
        String readString5 = parcel.readString();
        A0.J(readString5, "sub");
        this.f26734g = readString5;
        this.f26735h = parcel.readString();
        this.f26736i = parcel.readString();
        this.f26737j = parcel.readString();
        this.f26738k = parcel.readString();
        this.f26739l = parcel.readString();
        this.m = parcel.readString();
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        this.n = createStringArrayList != null ? Collections.unmodifiableSet(new HashSet(createStringArrayList)) : null;
        this.f26740o = parcel.readString();
        HashMap readHashMap = parcel.readHashMap(j.class.getClassLoader());
        readHashMap = readHashMap == null ? null : readHashMap;
        this.f26741p = readHashMap != null ? Collections.unmodifiableMap(readHashMap) : null;
        HashMap readHashMap2 = parcel.readHashMap(z.class.getClassLoader());
        readHashMap2 = readHashMap2 == null ? null : readHashMap2;
        this.f26742q = readHashMap2 != null ? Collections.unmodifiableMap(readHashMap2) : null;
        HashMap readHashMap3 = parcel.readHashMap(z.class.getClassLoader());
        readHashMap3 = readHashMap3 == null ? null : readHashMap3;
        this.f26743r = readHashMap3 != null ? Collections.unmodifiableMap(readHashMap3) : null;
        this.f26744s = parcel.readString();
        this.f26745t = parcel.readString();
    }
}
