package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import xc.C5196a;
import za.f;

/* loaded from: classes3.dex */
public class TokenData extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenData> CREATOR = new C5196a(14);

    /* renamed from: a, reason: collision with root package name */
    public final int f28575a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28576b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f28577c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f28578d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f28579e;

    /* renamed from: f, reason: collision with root package name */
    public final List f28580f;

    /* renamed from: g, reason: collision with root package name */
    public final String f28581g;

    public TokenData(int i10, String str, Long l10, boolean z5, boolean z6, ArrayList arrayList, String str2) {
        this.f28575a = i10;
        this.f28576b = Preconditions.checkNotEmpty(str);
        this.f28577c = l10;
        this.f28578d = z5;
        this.f28579e = z6;
        this.f28580f = arrayList;
        this.f28581g = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.f28576b, tokenData.f28576b) && Objects.equal(this.f28577c, tokenData.f28577c) && this.f28578d == tokenData.f28578d && this.f28579e == tokenData.f28579e && Objects.equal(this.f28580f, tokenData.f28580f) && Objects.equal(this.f28581g, tokenData.f28581g);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f28576b, this.f28577c, Boolean.valueOf(this.f28578d), Boolean.valueOf(this.f28579e), this.f28580f, this.f28581g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f28575a);
        f.P0(parcel, 2, this.f28576b, false);
        f.N0(parcel, 3, this.f28577c);
        f.U0(parcel, 4, 4);
        parcel.writeInt(this.f28578d ? 1 : 0);
        f.U0(parcel, 5, 4);
        parcel.writeInt(this.f28579e ? 1 : 0);
        f.R0(parcel, 6, this.f28580f);
        f.P0(parcel, 7, this.f28581g, false);
        f.W0(V0, parcel);
    }
}
