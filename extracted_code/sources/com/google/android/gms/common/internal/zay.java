package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;

/* loaded from: classes3.dex */
public final class zay extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zay> CREATOR = new m(12);

    /* renamed from: a, reason: collision with root package name */
    public final int f29109a;

    /* renamed from: b, reason: collision with root package name */
    public final Account f29110b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29111c;

    /* renamed from: d, reason: collision with root package name */
    public final GoogleSignInAccount f29112d;

    public zay(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f29109a = i10;
        this.f29110b = account;
        this.f29111c = i11;
        this.f29112d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29109a);
        za.f.O0(parcel, 2, this.f29110b, i10);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f29111c);
        za.f.O0(parcel, 4, this.f29112d, i10);
        za.f.W0(V0, parcel);
    }
}
