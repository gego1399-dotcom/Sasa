package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AccountType;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lc.m;
import org.json.JSONArray;
import org.json.JSONObject;
import y.C5264g;
import za.f;

@Deprecated
/* loaded from: classes3.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new m(5);
    public static final Clock m = DefaultClock.getInstance();

    /* renamed from: a, reason: collision with root package name */
    public final String f28601a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28602b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28603c;

    /* renamed from: d, reason: collision with root package name */
    public final String f28604d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f28605e;

    /* renamed from: f, reason: collision with root package name */
    public String f28606f;

    /* renamed from: g, reason: collision with root package name */
    public final long f28607g;

    /* renamed from: h, reason: collision with root package name */
    public final String f28608h;

    /* renamed from: i, reason: collision with root package name */
    public final List f28609i;

    /* renamed from: j, reason: collision with root package name */
    public final String f28610j;

    /* renamed from: k, reason: collision with root package name */
    public final String f28611k;

    /* renamed from: l, reason: collision with root package name */
    public final HashSet f28612l = new HashSet();

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, ArrayList arrayList, String str7, String str8) {
        this.f28601a = str;
        this.f28602b = str2;
        this.f28603c = str3;
        this.f28604d = str4;
        this.f28605e = uri;
        this.f28606f = str5;
        this.f28607g = j10;
        this.f28608h = str6;
        this.f28609i = arrayList;
        this.f28610j = str7;
        this.f28611k = str8;
    }

    public static GoogleSignInAccount L0(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        Uri parse = !TextUtils.isEmpty(optString) ? Uri.parse(optString) : null;
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(1, jSONArray.getString(i10)));
        }
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(jSONObject.optString(User.JsonKeys.ID), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, parse, null, parseLong, Preconditions.checkNotEmpty(jSONObject.getString("obfuscatedIdentifier")), new ArrayList((Collection) Preconditions.checkNotNull(hashSet)), jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null);
        googleSignInAccount.f28606f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public static GoogleSignInAccount M0(Account account, Set set) {
        return new GoogleSignInAccount(null, null, account.name, null, null, null, 0L, Preconditions.checkNotEmpty(account.name), new ArrayList((Collection) Preconditions.checkNotNull(set)), null, null);
    }

    public static GoogleSignInAccount createDefault() {
        return M0(new Account("<<default account>>", AccountType.GOOGLE), new HashSet());
    }

    public static GoogleSignInAccount fromAccount(Account account) {
        return M0(account, new C5264g(0));
    }

    public static GoogleSignInAccount fromAccountAndScopes(Account account, Scope scope, Scope... scopeArr) {
        Preconditions.checkNotNull(account);
        Preconditions.checkNotNull(scope);
        HashSet hashSet = new HashSet();
        hashSet.add(scope);
        hashSet.addAll(Arrays.asList(scopeArr));
        return M0(account, hashSet);
    }

    public final String K0() {
        return this.f28606f;
    }

    public final String R() {
        return this.f28603c;
    }

    public final String c0() {
        return this.f28602b;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f28608h.equals(this.f28608h) && googleSignInAccount.getRequestedScopes().equals(getRequestedScopes());
    }

    public final String f() {
        return this.f28604d;
    }

    public final String getId() {
        return this.f28601a;
    }

    public Set<Scope> getRequestedScopes() {
        HashSet hashSet = new HashSet(this.f28609i);
        hashSet.addAll(this.f28612l);
        return hashSet;
    }

    public final int hashCode() {
        return ((this.f28608h.hashCode() + 527) * 31) + getRequestedScopes().hashCode();
    }

    public boolean isExpired() {
        return m.currentTimeMillis() / 1000 >= this.f28607g + (-300);
    }

    public GoogleSignInAccount requestExtraScopes(Scope... scopeArr) {
        if (scopeArr != null) {
            Collections.addAll(this.f28612l, scopeArr);
        }
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f28601a, false);
        f.P0(parcel, 3, this.f28602b, false);
        f.P0(parcel, 4, this.f28603c, false);
        f.P0(parcel, 5, this.f28604d, false);
        f.O0(parcel, 6, this.f28605e, i10);
        f.P0(parcel, 7, this.f28606f, false);
        f.U0(parcel, 8, 8);
        parcel.writeLong(this.f28607g);
        f.P0(parcel, 9, this.f28608h, false);
        f.T0(parcel, 10, this.f28609i);
        f.P0(parcel, 11, this.f28610j, false);
        f.P0(parcel, 12, this.f28611k, false);
        f.W0(V0, parcel);
    }

    public final Uri x0() {
        return this.f28605e;
    }
}
