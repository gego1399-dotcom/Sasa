package com.google.android.gms.auth.api.signin.internal;

import Rh.C;
import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class Storage {

    /* renamed from: c, reason: collision with root package name */
    public static final ReentrantLock f28651c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public static Storage f28652d;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f28653a = new ReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f28654b;

    public Storage(Context context) {
        this.f28654b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static final String c(String str, String str2) {
        return C.u(new StringBuilder(String.valueOf(str2).length() + 20), str, ":", str2);
    }

    public static Storage getInstance(Context context) {
        Preconditions.checkNotNull(context);
        ReentrantLock reentrantLock = f28651c;
        reentrantLock.lock();
        try {
            if (f28652d == null) {
                f28652d = new Storage(context.getApplicationContext());
            }
            Storage storage = f28652d;
            reentrantLock.unlock();
            return storage;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void a(String str, String str2) {
        ReentrantLock reentrantLock = this.f28653a;
        reentrantLock.lock();
        try {
            this.f28654b.edit().putString(str, str2).apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final String b(String str) {
        ReentrantLock reentrantLock = this.f28653a;
        reentrantLock.lock();
        try {
            return this.f28654b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }

    public void clear() {
        ReentrantLock reentrantLock = this.f28653a;
        reentrantLock.lock();
        try {
            this.f28654b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    public GoogleSignInAccount getSavedDefaultGoogleSignInAccount() {
        String b7;
        String b8 = b("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(b8) && (b7 = b(c("googleSignInAccount", b8))) != null) {
            try {
                return GoogleSignInAccount.L0(b7);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public GoogleSignInOptions getSavedDefaultGoogleSignInOptions() {
        String b7;
        String b8 = b("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(b8) && (b7 = b(c("googleSignInOptions", b8))) != null) {
            try {
                return GoogleSignInOptions.f(b7);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public String getSavedRefreshToken() {
        return b("refreshToken");
    }

    public void saveDefaultGoogleSignInAccount(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        Preconditions.checkNotNull(googleSignInAccount);
        Preconditions.checkNotNull(googleSignInOptions);
        a("defaultGoogleSignInAccount", googleSignInAccount.f28608h);
        Preconditions.checkNotNull(googleSignInAccount);
        Preconditions.checkNotNull(googleSignInOptions);
        String str = googleSignInAccount.f28608h;
        String c2 = c("googleSignInAccount", str);
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = googleSignInAccount.f28601a;
            if (str2 != null) {
                jSONObject.put(User.JsonKeys.ID, str2);
            }
            String str3 = googleSignInAccount.f28602b;
            if (str3 != null) {
                jSONObject.put("tokenId", str3);
            }
            String str4 = googleSignInAccount.f28603c;
            if (str4 != null) {
                jSONObject.put("email", str4);
            }
            String str5 = googleSignInAccount.f28604d;
            if (str5 != null) {
                jSONObject.put("displayName", str5);
            }
            String str6 = googleSignInAccount.f28610j;
            if (str6 != null) {
                jSONObject.put("givenName", str6);
            }
            String str7 = googleSignInAccount.f28611k;
            if (str7 != null) {
                jSONObject.put("familyName", str7);
            }
            Uri uri = googleSignInAccount.f28605e;
            if (uri != null) {
                jSONObject.put("photoUrl", uri.toString());
            }
            String str8 = googleSignInAccount.f28606f;
            if (str8 != null) {
                jSONObject.put("serverAuthCode", str8);
            }
            jSONObject.put("expirationTime", googleSignInAccount.f28607g);
            jSONObject.put("obfuscatedIdentifier", str);
            JSONArray jSONArray = new JSONArray();
            List list = googleSignInAccount.f28609i;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, C1.g.f2228b);
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.getScopeUri());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            a(c2, jSONObject.toString());
            String c4 = c("googleSignInOptions", str);
            String str9 = googleSignInOptions.f28625h;
            String str10 = googleSignInOptions.f28624g;
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList arrayList = googleSignInOptions.f28619b;
                Collections.sort(arrayList, GoogleSignInOptions.f28617q);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(((Scope) it.next()).getScopeUri());
                }
                jSONObject2.put("scopes", jSONArray2);
                Account account = googleSignInOptions.f28620c;
                if (account != null) {
                    jSONObject2.put("accountName", account.name);
                }
                jSONObject2.put("idTokenRequested", googleSignInOptions.f28621d);
                jSONObject2.put("forceCodeForRefreshToken", googleSignInOptions.f28623f);
                jSONObject2.put("serverAuthRequested", googleSignInOptions.f28622e);
                if (!TextUtils.isEmpty(str10)) {
                    jSONObject2.put("serverClientId", str10);
                }
                if (!TextUtils.isEmpty(str9)) {
                    jSONObject2.put("hostedDomain", str9);
                }
                a(c4, jSONObject2.toString());
            } catch (JSONException e10) {
                throw new RuntimeException(e10);
            }
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }
}
