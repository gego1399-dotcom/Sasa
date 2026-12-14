package com.facebook;

import Rd.A0;
import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import x8.AbstractC5192a;
import xc.C5196a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/AuthenticationToken;", "Landroid/os/Parcelable;", "qj/a", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class AuthenticationToken implements Parcelable {
    public static final Parcelable.Creator<AuthenticationToken> CREATOR = new C5196a(9);

    /* renamed from: a, reason: collision with root package name */
    public final String f26723a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26724b;

    /* renamed from: c, reason: collision with root package name */
    public final AuthenticationTokenHeader f26725c;

    /* renamed from: d, reason: collision with root package name */
    public final AuthenticationTokenClaims f26726d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26727e;

    public AuthenticationToken(String str, String expectedNonce) {
        Intrinsics.d(expectedNonce, "expectedNonce");
        A0.H(str, "token");
        A0.H(expectedNonce, "expectedNonce");
        boolean z5 = false;
        List Q12 = StringsKt.Q1(str, new String[]{"."}, 0, 6);
        if (Q12.size() != 3) {
            throw new IllegalArgumentException("Invalid IdToken string");
        }
        String str2 = (String) Q12.get(0);
        String str3 = (String) Q12.get(1);
        String str4 = (String) Q12.get(2);
        this.f26723a = str;
        this.f26724b = expectedNonce;
        AuthenticationTokenHeader authenticationTokenHeader = new AuthenticationTokenHeader(str2);
        this.f26725c = authenticationTokenHeader;
        this.f26726d = new AuthenticationTokenClaims(str3, expectedNonce);
        try {
            String B10 = AbstractC5192a.B(authenticationTokenHeader.f26748c);
            if (B10 != null) {
                z5 = AbstractC5192a.P(AbstractC5192a.A(B10), str2 + '.' + str3, str4);
            }
        } catch (IOException | InvalidKeySpecException unused) {
        }
        if (!z5) {
            throw new IllegalArgumentException("Invalid Signature");
        }
        this.f26727e = str4;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token_string", this.f26723a);
        jSONObject.put("expected_nonce", this.f26724b);
        AuthenticationTokenHeader authenticationTokenHeader = this.f26725c;
        authenticationTokenHeader.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("alg", authenticationTokenHeader.f26746a);
        jSONObject2.put("typ", authenticationTokenHeader.f26747b);
        jSONObject2.put("kid", authenticationTokenHeader.f26748c);
        jSONObject.put("header", jSONObject2);
        jSONObject.put("claims", this.f26726d.a());
        jSONObject.put("signature", this.f26727e);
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
        if (!(obj instanceof AuthenticationToken)) {
            return false;
        }
        AuthenticationToken authenticationToken = (AuthenticationToken) obj;
        return Intrinsics.areEqual(this.f26723a, authenticationToken.f26723a) && Intrinsics.areEqual(this.f26724b, authenticationToken.f26724b) && Intrinsics.areEqual(this.f26725c, authenticationToken.f26725c) && Intrinsics.areEqual(this.f26726d, authenticationToken.f26726d) && Intrinsics.areEqual(this.f26727e, authenticationToken.f26727e);
    }

    public final int hashCode() {
        return this.f26727e.hashCode() + ((this.f26726d.hashCode() + ((this.f26725c.hashCode() + C.e(C.e(527, 31, this.f26723a), 31, this.f26724b)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        dest.writeString(this.f26723a);
        dest.writeString(this.f26724b);
        dest.writeParcelable(this.f26725c, i10);
        dest.writeParcelable(this.f26726d, i10);
        dest.writeString(this.f26727e);
    }

    public AuthenticationToken(Parcel parcel) {
        String readString = parcel.readString();
        A0.J(readString, "token");
        this.f26723a = readString;
        String readString2 = parcel.readString();
        A0.J(readString2, "expectedNonce");
        this.f26724b = readString2;
        Parcelable readParcelable = parcel.readParcelable(AuthenticationTokenHeader.class.getClassLoader());
        if (readParcelable != null) {
            this.f26725c = (AuthenticationTokenHeader) readParcelable;
            Parcelable readParcelable2 = parcel.readParcelable(AuthenticationTokenClaims.class.getClassLoader());
            if (readParcelable2 != null) {
                this.f26726d = (AuthenticationTokenClaims) readParcelable2;
                String readString3 = parcel.readString();
                A0.J(readString3, "signature");
                this.f26727e = readString3;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
