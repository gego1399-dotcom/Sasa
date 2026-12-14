package com.facebook;

import Rd.A0;
import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.a;
import org.json.JSONException;
import org.json.JSONObject;
import xc.C5196a;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/AuthenticationTokenHeader;", "Landroid/os/Parcelable;", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class AuthenticationTokenHeader implements Parcelable {
    public static final Parcelable.Creator<AuthenticationTokenHeader> CREATOR = new C5196a(11);

    /* renamed from: a, reason: collision with root package name */
    public final String f26746a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26747b;

    /* renamed from: c, reason: collision with root package name */
    public final String f26748c;

    public AuthenticationTokenHeader(String encodedHeaderString) {
        Intrinsics.d(encodedHeaderString, "encodedHeaderString");
        A0.H(encodedHeaderString, "encodedHeaderString");
        byte[] decodedBytes = Base64.decode(encodedHeaderString, 0);
        Intrinsics.c(decodedBytes, "decodedBytes");
        Charset charset = a.f50919a;
        try {
            JSONObject jSONObject = new JSONObject(new String(decodedBytes, charset));
            String alg = jSONObject.optString("alg");
            Intrinsics.c(alg, "alg");
            boolean z5 = alg.length() > 0 && Intrinsics.areEqual(alg, "RS256");
            String optString = jSONObject.optString("kid");
            Intrinsics.c(optString, "jsonObj.optString(\"kid\")");
            boolean z6 = optString.length() > 0;
            String optString2 = jSONObject.optString("typ");
            Intrinsics.c(optString2, "jsonObj.optString(\"typ\")");
            boolean z10 = optString2.length() > 0;
            if (z5 && z6 && z10) {
                byte[] decodedBytes2 = Base64.decode(encodedHeaderString, 0);
                Intrinsics.c(decodedBytes2, "decodedBytes");
                JSONObject jSONObject2 = new JSONObject(new String(decodedBytes2, charset));
                String string = jSONObject2.getString("alg");
                Intrinsics.c(string, "jsonObj.getString(\"alg\")");
                this.f26746a = string;
                String string2 = jSONObject2.getString("typ");
                Intrinsics.c(string2, "jsonObj.getString(\"typ\")");
                this.f26747b = string2;
                String string3 = jSONObject2.getString("kid");
                Intrinsics.c(string3, "jsonObj.getString(\"kid\")");
                this.f26748c = string3;
                return;
            }
        } catch (JSONException unused) {
        }
        throw new IllegalArgumentException("Invalid Header");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenHeader)) {
            return false;
        }
        AuthenticationTokenHeader authenticationTokenHeader = (AuthenticationTokenHeader) obj;
        return Intrinsics.areEqual(this.f26746a, authenticationTokenHeader.f26746a) && Intrinsics.areEqual(this.f26747b, authenticationTokenHeader.f26747b) && Intrinsics.areEqual(this.f26748c, authenticationTokenHeader.f26748c);
    }

    public final int hashCode() {
        return this.f26748c.hashCode() + C.e(C.e(527, 31, this.f26746a), 31, this.f26747b);
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f26746a);
        jSONObject.put("typ", this.f26747b);
        jSONObject.put("kid", this.f26748c);
        String jSONObject2 = jSONObject.toString();
        Intrinsics.c(jSONObject2, "headerJsonObject.toString()");
        return jSONObject2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        dest.writeString(this.f26746a);
        dest.writeString(this.f26747b);
        dest.writeString(this.f26748c);
    }

    public AuthenticationTokenHeader(Parcel parcel) {
        String readString = parcel.readString();
        A0.J(readString, "alg");
        this.f26746a = readString;
        String readString2 = parcel.readString();
        A0.J(readString2, "typ");
        this.f26747b = readString2;
        String readString3 = parcel.readString();
        A0.J(readString3, "kid");
        this.f26748c = readString3;
    }
}
