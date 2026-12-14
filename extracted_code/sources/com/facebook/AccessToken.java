package com.facebook;

import Fb.r;
import Rd.A0;
import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.shakebugs.shake.chat.ChatNotification;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import ya.EnumC5330d;
import ya.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/AccessToken;", "Landroid/os/Parcelable;", "Vb/c", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes.dex */
public final class AccessToken implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    public final Date f26712a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f26713b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f26714c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f26715d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26716e;

    /* renamed from: f, reason: collision with root package name */
    public final EnumC5330d f26717f;

    /* renamed from: g, reason: collision with root package name */
    public final Date f26718g;

    /* renamed from: h, reason: collision with root package name */
    public final String f26719h;

    /* renamed from: i, reason: collision with root package name */
    public final String f26720i;

    /* renamed from: j, reason: collision with root package name */
    public final Date f26721j;

    /* renamed from: k, reason: collision with root package name */
    public final String f26722k;

    /* renamed from: l, reason: collision with root package name */
    public static final Date f26711l = new Date(Long.MAX_VALUE);
    public static final Date m = new Date();
    public static final EnumC5330d n = EnumC5330d.FACEBOOK_APPLICATION_WEB;
    public static final Parcelable.Creator<AccessToken> CREATOR = new r(12);

    public AccessToken(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC5330d enumC5330d, Date date, Date date2, Date date3, String str) {
        Intrinsics.d(accessToken, "accessToken");
        Intrinsics.d(applicationId, "applicationId");
        Intrinsics.d(userId, "userId");
        A0.H(accessToken, "accessToken");
        A0.H(applicationId, "applicationId");
        A0.H(userId, "userId");
        Date date4 = f26711l;
        this.f26712a = date == null ? date4 : date;
        Set unmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        Intrinsics.c(unmodifiableSet, "unmodifiableSet(if (permissions != null) HashSet(permissions) else HashSet())");
        this.f26713b = unmodifiableSet;
        Set unmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        Intrinsics.c(unmodifiableSet2, "unmodifiableSet(\n            if (declinedPermissions != null) HashSet(declinedPermissions) else HashSet())");
        this.f26714c = unmodifiableSet2;
        Set unmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        Intrinsics.c(unmodifiableSet3, "unmodifiableSet(\n            if (expiredPermissions != null) HashSet(expiredPermissions) else HashSet())");
        this.f26715d = unmodifiableSet3;
        this.f26716e = accessToken;
        enumC5330d = enumC5330d == null ? n : enumC5330d;
        if (str != null && str.equals("instagram")) {
            int ordinal = enumC5330d.ordinal();
            if (ordinal == 1) {
                enumC5330d = EnumC5330d.INSTAGRAM_APPLICATION_WEB;
            } else if (ordinal == 4) {
                enumC5330d = EnumC5330d.INSTAGRAM_WEB_VIEW;
            } else if (ordinal == 5) {
                enumC5330d = EnumC5330d.INSTAGRAM_CUSTOM_CHROME_TAB;
            }
        }
        this.f26717f = enumC5330d;
        this.f26718g = date2 == null ? m : date2;
        this.f26719h = applicationId;
        this.f26720i = userId;
        this.f26721j = (date3 == null || date3.getTime() == 0) ? date4 : date3;
        this.f26722k = str == null ? "facebook" : str;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f26716e);
        jSONObject.put("expires_at", this.f26712a.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.f26713b));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f26714c));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f26715d));
        jSONObject.put("last_refresh", this.f26718g.getTime());
        jSONObject.put("source", this.f26717f.name());
        jSONObject.put("application_id", this.f26719h);
        jSONObject.put(ChatNotification.USER, this.f26720i);
        jSONObject.put("data_access_expiration_time", this.f26721j.getTime());
        String str = this.f26722k;
        if (str != null) {
            jSONObject.put("graph_domain", str);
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
        if (!(obj instanceof AccessToken)) {
            return false;
        }
        AccessToken accessToken = (AccessToken) obj;
        String str = accessToken.f26722k;
        if (Intrinsics.areEqual(this.f26712a, accessToken.f26712a) && Intrinsics.areEqual(this.f26713b, accessToken.f26713b) && Intrinsics.areEqual(this.f26714c, accessToken.f26714c) && Intrinsics.areEqual(this.f26715d, accessToken.f26715d) && Intrinsics.areEqual(this.f26716e, accessToken.f26716e) && this.f26717f == accessToken.f26717f && Intrinsics.areEqual(this.f26718g, accessToken.f26718g) && Intrinsics.areEqual(this.f26719h, accessToken.f26719h) && Intrinsics.areEqual(this.f26720i, accessToken.f26720i) && Intrinsics.areEqual(this.f26721j, accessToken.f26721j)) {
            String str2 = this.f26722k;
            if (str2 == null ? str == null : Intrinsics.areEqual(str2, str)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f26721j.hashCode() + C.e(C.e((this.f26718g.hashCode() + ((this.f26717f.hashCode() + C.e((this.f26715d.hashCode() + ((this.f26714c.hashCode() + ((this.f26713b.hashCode() + ((this.f26712a.hashCode() + 527) * 31)) * 31)) * 31)) * 31, 31, this.f26716e)) * 31)) * 31, 31, this.f26719h), 31, this.f26720i)) * 31;
        String str = this.f26722k;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{AccessToken token:ACCESS_TOKEN_REMOVED permissions:[");
        HashSet hashSet = o.f58431a;
        synchronized (o.f58431a) {
        }
        sb2.append(TextUtils.join(", ", this.f26713b));
        sb2.append("]}");
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "builder.toString()");
        return sb3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        dest.writeLong(this.f26712a.getTime());
        dest.writeStringList(new ArrayList(this.f26713b));
        dest.writeStringList(new ArrayList(this.f26714c));
        dest.writeStringList(new ArrayList(this.f26715d));
        dest.writeString(this.f26716e);
        dest.writeString(this.f26717f.name());
        dest.writeLong(this.f26718g.getTime());
        dest.writeString(this.f26719h);
        dest.writeString(this.f26720i);
        dest.writeLong(this.f26721j.getTime());
        dest.writeString(this.f26722k);
    }

    public AccessToken(Parcel parcel) {
        EnumC5330d enumC5330d;
        this.f26712a = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.c(unmodifiableSet, "unmodifiableSet(HashSet(permissionsList))");
        this.f26713b = unmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.c(unmodifiableSet2, "unmodifiableSet(HashSet(permissionsList))");
        this.f26714c = unmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.c(unmodifiableSet3, "unmodifiableSet(HashSet(permissionsList))");
        this.f26715d = unmodifiableSet3;
        String readString = parcel.readString();
        A0.J(readString, "token");
        this.f26716e = readString;
        String readString2 = parcel.readString();
        if (readString2 != null) {
            enumC5330d = EnumC5330d.valueOf(readString2);
        } else {
            enumC5330d = n;
        }
        this.f26717f = enumC5330d;
        this.f26718g = new Date(parcel.readLong());
        String readString3 = parcel.readString();
        A0.J(readString3, "applicationId");
        this.f26719h = readString3;
        String readString4 = parcel.readString();
        A0.J(readString4, "userId");
        this.f26720i = readString4;
        this.f26721j = new Date(parcel.readLong());
        this.f26722k = parcel.readString();
    }
}
