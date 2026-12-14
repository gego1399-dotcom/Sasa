package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new m(7);

    /* renamed from: a, reason: collision with root package name */
    public final String f28637a;

    /* renamed from: b, reason: collision with root package name */
    public final GoogleSignInAccount f28638b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28639c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f28638b = googleSignInAccount;
        this.f28637a = Preconditions.checkNotEmpty(str, "8.3 and 8.4 SDKs require non-null email");
        this.f28639c = Preconditions.checkNotEmpty(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 4, this.f28637a, false);
        f.O0(parcel, 7, this.f28638b, i10);
        f.P0(parcel, 8, this.f28639c, false);
        f.W0(V0, parcel);
    }
}
