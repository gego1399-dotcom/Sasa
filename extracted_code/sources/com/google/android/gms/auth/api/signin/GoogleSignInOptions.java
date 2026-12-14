package com.google.android.gms.auth.api.signin;

import C1.g;
import Fb.b;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.HashAccumulator;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AccountType;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import lc.m;
import org.json.JSONArray;
import org.json.JSONObject;
import za.f;

@Deprecated
/* loaded from: classes3.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements b, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: k, reason: collision with root package name */
    public static final GoogleSignInOptions f28613k;

    /* renamed from: l, reason: collision with root package name */
    public static final GoogleSignInOptions f28614l;
    public static final Scope m;
    public static final Scope n;

    /* renamed from: o, reason: collision with root package name */
    public static final Scope f28615o;

    /* renamed from: p, reason: collision with root package name */
    public static final Scope f28616p;

    /* renamed from: q, reason: collision with root package name */
    public static final g f28617q;

    /* renamed from: a, reason: collision with root package name */
    public final int f28618a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f28619b;

    /* renamed from: c, reason: collision with root package name */
    public final Account f28620c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f28621d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f28622e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f28623f;

    /* renamed from: g, reason: collision with root package name */
    public final String f28624g;

    /* renamed from: h, reason: collision with root package name */
    public final String f28625h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f28626i;

    /* renamed from: j, reason: collision with root package name */
    public final String f28627j;

    static {
        Scope scope = new Scope(1, "profile");
        m = new Scope(1, "email");
        Scope scope2 = new Scope(1, Scopes.OPEN_ID);
        n = scope2;
        Scope scope3 = new Scope(1, Scopes.GAMES_LITE);
        f28615o = scope3;
        f28616p = new Scope(1, "https://www.googleapis.com/auth/games");
        Builder builder = new Builder();
        builder.f28628a.add(scope2);
        builder.f28628a.add(scope);
        f28613k = builder.a();
        Builder builder2 = new Builder();
        builder2.d(scope3, new Scope[0]);
        f28614l = builder2.a();
        CREATOR = new m(6);
        f28617q = new g(2);
    }

    public GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z5, boolean z6, boolean z10, String str, String str2, HashMap hashMap, String str3) {
        this.f28618a = i10;
        this.f28619b = arrayList;
        this.f28620c = account;
        this.f28621d = z5;
        this.f28622e = z6;
        this.f28623f = z10;
        this.f28624g = str;
        this.f28625h = str2;
        this.f28626i = new ArrayList(hashMap.values());
        this.f28627j = str3;
    }

    public static HashMap R(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                hashMap.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.getType()), googleSignInOptionsExtensionParcelable);
            }
        }
        return hashMap;
    }

    public static GoogleSignInOptions f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(1, jSONArray.getString(i10)));
        }
        String optString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(optString) ? new Account(optString, AccountType.GOOGLE) : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0048, code lost:
    
        if (r2.equals(r6.getAccount()) != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.String r0 = r5.f28624g
            r1 = 0
            if (r6 != 0) goto L6
            return r1
        L6:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r6 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r6     // Catch: java.lang.ClassCastException -> L8c
            java.util.ArrayList r2 = r5.f28626i     // Catch: java.lang.ClassCastException -> L8c
            boolean r2 = r2.isEmpty()     // Catch: java.lang.ClassCastException -> L8c
            if (r2 == 0) goto L8c
            java.util.ArrayList r2 = r6.f28626i     // Catch: java.lang.ClassCastException -> L8c
            boolean r2 = r2.isEmpty()     // Catch: java.lang.ClassCastException -> L8c
            if (r2 != 0) goto L1a
            goto L8c
        L1a:
            java.util.ArrayList r2 = r5.f28619b     // Catch: java.lang.ClassCastException -> L8c
            int r3 = r2.size()     // Catch: java.lang.ClassCastException -> L8c
            java.util.ArrayList r4 = r6.getScopes()     // Catch: java.lang.ClassCastException -> L8c
            int r4 = r4.size()     // Catch: java.lang.ClassCastException -> L8c
            if (r3 != r4) goto L8c
            java.util.ArrayList r3 = r6.getScopes()     // Catch: java.lang.ClassCastException -> L8c
            boolean r2 = r2.containsAll(r3)     // Catch: java.lang.ClassCastException -> L8c
            if (r2 != 0) goto L35
            goto L8c
        L35:
            android.accounts.Account r2 = r5.f28620c     // Catch: java.lang.ClassCastException -> L8c
            if (r2 != 0) goto L40
            android.accounts.Account r2 = r6.getAccount()     // Catch: java.lang.ClassCastException -> L8c
            if (r2 != 0) goto L8c
            goto L4a
        L40:
            android.accounts.Account r3 = r6.getAccount()     // Catch: java.lang.ClassCastException -> L8c
            boolean r2 = r2.equals(r3)     // Catch: java.lang.ClassCastException -> L8c
            if (r2 == 0) goto L8c
        L4a:
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.ClassCastException -> L8c
            if (r2 == 0) goto L5b
            java.lang.String r0 = r6.getServerClientId()     // Catch: java.lang.ClassCastException -> L8c
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.ClassCastException -> L8c
            if (r0 == 0) goto L8c
            goto L66
        L5b:
            java.lang.String r2 = r6.getServerClientId()     // Catch: java.lang.ClassCastException -> L8c
            boolean r0 = r0.equals(r2)     // Catch: java.lang.ClassCastException -> L8c
            if (r0 != 0) goto L66
            goto L8c
        L66:
            boolean r0 = r5.f28623f     // Catch: java.lang.ClassCastException -> L8c
            boolean r2 = r6.isForceCodeForRefreshToken()     // Catch: java.lang.ClassCastException -> L8c
            if (r0 != r2) goto L8c
            boolean r0 = r5.f28621d     // Catch: java.lang.ClassCastException -> L8c
            boolean r2 = r6.isIdTokenRequested()     // Catch: java.lang.ClassCastException -> L8c
            if (r0 != r2) goto L8c
            boolean r0 = r5.f28622e     // Catch: java.lang.ClassCastException -> L8c
            boolean r2 = r6.isServerAuthCodeRequested()     // Catch: java.lang.ClassCastException -> L8c
            if (r0 != r2) goto L8c
            java.lang.String r0 = r5.f28627j     // Catch: java.lang.ClassCastException -> L8c
            java.lang.String r6 = r6.getLogSessionId()     // Catch: java.lang.ClassCastException -> L8c
            boolean r6 = android.text.TextUtils.equals(r0, r6)     // Catch: java.lang.ClassCastException -> L8c
            if (r6 == 0) goto L8c
            r6 = 1
            return r6
        L8c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.GoogleSignInOptions.equals(java.lang.Object):boolean");
    }

    public Account getAccount() {
        return this.f28620c;
    }

    public ArrayList<GoogleSignInOptionsExtensionParcelable> getExtensions() {
        return this.f28626i;
    }

    public String getLogSessionId() {
        return this.f28627j;
    }

    public ArrayList<Scope> getScopes() {
        return new ArrayList<>(this.f28619b);
    }

    public String getServerClientId() {
        return this.f28624g;
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f28619b;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((Scope) arrayList2.get(i10)).getScopeUri());
        }
        Collections.sort(arrayList);
        HashAccumulator hashAccumulator = new HashAccumulator();
        hashAccumulator.addObject(arrayList);
        hashAccumulator.addObject(this.f28620c);
        hashAccumulator.addObject(this.f28624g);
        hashAccumulator.f28643a = (((((hashAccumulator.f28643a * 31) + (this.f28623f ? 1 : 0)) * 31) + (this.f28621d ? 1 : 0)) * 31) + (this.f28622e ? 1 : 0);
        hashAccumulator.addObject(this.f28627j);
        return hashAccumulator.hash();
    }

    public boolean isForceCodeForRefreshToken() {
        return this.f28623f;
    }

    public boolean isIdTokenRequested() {
        return this.f28621d;
    }

    public boolean isServerAuthCodeRequested() {
        return this.f28622e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f28618a);
        f.T0(parcel, 2, getScopes());
        f.O0(parcel, 3, getAccount(), i10);
        boolean isIdTokenRequested = isIdTokenRequested();
        f.U0(parcel, 4, 4);
        parcel.writeInt(isIdTokenRequested ? 1 : 0);
        boolean isServerAuthCodeRequested = isServerAuthCodeRequested();
        f.U0(parcel, 5, 4);
        parcel.writeInt(isServerAuthCodeRequested ? 1 : 0);
        boolean isForceCodeForRefreshToken = isForceCodeForRefreshToken();
        f.U0(parcel, 6, 4);
        parcel.writeInt(isForceCodeForRefreshToken ? 1 : 0);
        f.P0(parcel, 7, getServerClientId(), false);
        f.P0(parcel, 8, this.f28625h, false);
        f.T0(parcel, 9, getExtensions());
        f.P0(parcel, 10, getLogSessionId(), false);
        f.W0(V0, parcel);
    }

    @Deprecated
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public final HashSet f28628a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f28629b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f28630c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f28631d;

        /* renamed from: e, reason: collision with root package name */
        public String f28632e;

        /* renamed from: f, reason: collision with root package name */
        public Account f28633f;

        /* renamed from: g, reason: collision with root package name */
        public String f28634g;

        /* renamed from: h, reason: collision with root package name */
        public final HashMap f28635h;

        /* renamed from: i, reason: collision with root package name */
        public String f28636i;

        public Builder() {
            this.f28628a = new HashSet();
            this.f28635h = new HashMap();
        }

        public final GoogleSignInOptions a() {
            Scope scope = GoogleSignInOptions.f28616p;
            HashSet hashSet = this.f28628a;
            if (hashSet.contains(scope)) {
                Scope scope2 = GoogleSignInOptions.f28615o;
                if (hashSet.contains(scope2)) {
                    hashSet.remove(scope2);
                }
            }
            if (this.f28631d && (this.f28633f == null || !hashSet.isEmpty())) {
                hashSet.add(GoogleSignInOptions.n);
            }
            return new GoogleSignInOptions(3, new ArrayList(hashSet), this.f28633f, this.f28631d, this.f28629b, this.f28630c, this.f28632e, this.f28634g, this.f28635h, this.f28636i);
        }

        public final void b() {
            this.f28628a.add(GoogleSignInOptions.m);
        }

        public final void c(String str) {
            boolean z5 = true;
            this.f28631d = true;
            Preconditions.checkNotEmpty(str);
            String str2 = this.f28632e;
            if (str2 != null && !str2.equals(str)) {
                z5 = false;
            }
            Preconditions.checkArgument(z5, "two different server client ids provided");
            this.f28632e = str;
        }

        public final void d(Scope scope, Scope... scopeArr) {
            HashSet hashSet = this.f28628a;
            hashSet.add(scope);
            hashSet.addAll(Arrays.asList(scopeArr));
        }

        public final void e(String str, boolean z5) {
            boolean z6 = true;
            this.f28629b = true;
            Preconditions.checkNotEmpty(str);
            String str2 = this.f28632e;
            if (str2 != null && !str2.equals(str)) {
                z6 = false;
            }
            Preconditions.checkArgument(z6, "two different server client ids provided");
            this.f28632e = str;
            this.f28630c = z5;
        }

        public final void f(String str) {
            this.f28633f = new Account(Preconditions.checkNotEmpty(str), AccountType.GOOGLE);
        }

        public final void g(String str) {
            this.f28634g = Preconditions.checkNotEmpty(str);
        }

        public Builder setLogSessionId(String str) {
            this.f28636i = str;
            return this;
        }

        public Builder(GoogleSignInOptions googleSignInOptions) {
            this.f28628a = new HashSet();
            this.f28635h = new HashMap();
            Preconditions.checkNotNull(googleSignInOptions);
            this.f28628a = new HashSet(googleSignInOptions.f28619b);
            this.f28629b = googleSignInOptions.f28622e;
            this.f28630c = googleSignInOptions.f28623f;
            this.f28631d = googleSignInOptions.f28621d;
            this.f28632e = googleSignInOptions.f28624g;
            this.f28633f = googleSignInOptions.f28620c;
            this.f28634g = googleSignInOptions.f28625h;
            this.f28635h = GoogleSignInOptions.R(googleSignInOptions.f28626i);
            this.f28636i = googleSignInOptions.f28627j;
        }
    }
}
