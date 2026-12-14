package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wallet.wobs.LoyaltyPoints;
import com.google.android.gms.wallet.wobs.TimeInterval;
import java.util.ArrayList;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class LoyaltyWalletObject extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LoyaltyWalletObject> CREATOR = new x1(24);

    /* renamed from: a, reason: collision with root package name */
    public final String f30957a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30958b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30959c;

    /* renamed from: d, reason: collision with root package name */
    public final String f30960d;

    /* renamed from: e, reason: collision with root package name */
    public final String f30961e;

    /* renamed from: f, reason: collision with root package name */
    public final String f30962f;

    /* renamed from: g, reason: collision with root package name */
    public final String f30963g;

    /* renamed from: h, reason: collision with root package name */
    public final String f30964h;

    /* renamed from: i, reason: collision with root package name */
    public final String f30965i;

    /* renamed from: j, reason: collision with root package name */
    public final String f30966j;

    /* renamed from: k, reason: collision with root package name */
    public final int f30967k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f30968l;
    public final TimeInterval m;
    public final ArrayList n;

    /* renamed from: o, reason: collision with root package name */
    public final String f30969o;

    /* renamed from: p, reason: collision with root package name */
    public final String f30970p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f30971q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f30972r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f30973s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f30974t;
    public final ArrayList u;

    /* renamed from: v, reason: collision with root package name */
    public final LoyaltyPoints f30975v;

    public LoyaltyWalletObject(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, ArrayList arrayList, TimeInterval timeInterval, ArrayList arrayList2, String str11, String str12, ArrayList arrayList3, boolean z5, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, LoyaltyPoints loyaltyPoints) {
        this.f30957a = str;
        this.f30958b = str2;
        this.f30959c = str3;
        this.f30960d = str4;
        this.f30961e = str5;
        this.f30962f = str6;
        this.f30963g = str7;
        this.f30964h = str8;
        this.f30965i = str9;
        this.f30966j = str10;
        this.f30967k = i10;
        this.f30968l = arrayList;
        this.m = timeInterval;
        this.n = arrayList2;
        this.f30969o = str11;
        this.f30970p = str12;
        this.f30971q = arrayList3;
        this.f30972r = z5;
        this.f30973s = arrayList4;
        this.f30974t = arrayList5;
        this.u = arrayList6;
        this.f30975v = loyaltyPoints;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f30957a, false);
        f.P0(parcel, 3, this.f30958b, false);
        f.P0(parcel, 4, this.f30959c, false);
        f.P0(parcel, 5, this.f30960d, false);
        f.P0(parcel, 6, this.f30961e, false);
        f.P0(parcel, 7, this.f30962f, false);
        f.P0(parcel, 8, this.f30963g, false);
        f.P0(parcel, 9, this.f30964h, false);
        f.P0(parcel, 10, this.f30965i, false);
        f.P0(parcel, 11, this.f30966j, false);
        f.U0(parcel, 12, 4);
        parcel.writeInt(this.f30967k);
        f.T0(parcel, 13, this.f30968l);
        f.O0(parcel, 14, this.m, i10);
        f.T0(parcel, 15, this.n);
        f.P0(parcel, 16, this.f30969o, false);
        f.P0(parcel, 17, this.f30970p, false);
        f.T0(parcel, 18, this.f30971q);
        f.U0(parcel, 19, 4);
        parcel.writeInt(this.f30972r ? 1 : 0);
        f.T0(parcel, 20, this.f30973s);
        f.T0(parcel, 21, this.f30974t);
        f.T0(parcel, 22, this.u);
        f.O0(parcel, 23, this.f30975v, i10);
        f.W0(V0, parcel);
    }
}
