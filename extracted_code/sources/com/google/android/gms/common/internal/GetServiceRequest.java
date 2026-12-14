package com.google.android.gms.common.internal;

import Fb.r;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new r(5);

    /* renamed from: o, reason: collision with root package name */
    public static final Scope[] f29031o = new Scope[0];

    /* renamed from: p, reason: collision with root package name */
    public static final Feature[] f29032p = new Feature[0];

    /* renamed from: a, reason: collision with root package name */
    public final int f29033a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29034b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29035c;

    /* renamed from: d, reason: collision with root package name */
    public String f29036d;

    /* renamed from: e, reason: collision with root package name */
    public IBinder f29037e;

    /* renamed from: f, reason: collision with root package name */
    public Scope[] f29038f;

    /* renamed from: g, reason: collision with root package name */
    public Bundle f29039g;

    /* renamed from: h, reason: collision with root package name */
    public Account f29040h;

    /* renamed from: i, reason: collision with root package name */
    public Feature[] f29041i;

    /* renamed from: j, reason: collision with root package name */
    public Feature[] f29042j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f29043k;

    /* renamed from: l, reason: collision with root package name */
    public final int f29044l;
    public boolean m;
    public final String n;

    public GetServiceRequest(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z5, int i13, boolean z6, String str2) {
        scopeArr = scopeArr == null ? f29031o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        Feature[] featureArr3 = f29032p;
        featureArr = featureArr == null ? featureArr3 : featureArr;
        featureArr2 = featureArr2 == null ? featureArr3 : featureArr2;
        this.f29033a = i10;
        this.f29034b = i11;
        this.f29035c = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f29036d = "com.google.android.gms";
        } else {
            this.f29036d = str;
        }
        if (i10 < 2) {
            this.f29040h = iBinder != null ? AccountAccessor.getAccountBinderSafe(AccountAccessor.G0(iBinder)) : null;
        } else {
            this.f29037e = iBinder;
            this.f29040h = account;
        }
        this.f29038f = scopeArr;
        this.f29039g = bundle;
        this.f29041i = featureArr;
        this.f29042j = featureArr2;
        this.f29043k = z5;
        this.f29044l = i13;
        this.m = z6;
        this.n = str2;
    }

    public String getAttributionTag() {
        return this.n;
    }

    public String getCallingPackage() {
        return this.f29036d;
    }

    public Feature[] getClientApiFeatures() {
        return this.f29042j;
    }

    public int getClientLibraryVersion() {
        return this.f29035c;
    }

    public Bundle getExtraArgs() {
        return this.f29039g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        r.a(this, parcel, i10);
    }
}
