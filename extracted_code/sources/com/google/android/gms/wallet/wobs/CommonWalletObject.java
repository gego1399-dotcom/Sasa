package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.ArrayUtils;
import java.util.ArrayList;
import xc.C5196a;
import za.f;

/* loaded from: classes3.dex */
public class CommonWalletObject extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new C5196a(0);

    /* renamed from: a, reason: collision with root package name */
    public String f31033a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31034b;

    /* renamed from: c, reason: collision with root package name */
    public final String f31035c;

    /* renamed from: d, reason: collision with root package name */
    public final String f31036d;

    /* renamed from: e, reason: collision with root package name */
    public final String f31037e;

    /* renamed from: f, reason: collision with root package name */
    public final String f31038f;

    /* renamed from: g, reason: collision with root package name */
    public final String f31039g;

    /* renamed from: h, reason: collision with root package name */
    public final String f31040h;

    /* renamed from: i, reason: collision with root package name */
    public final int f31041i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f31042j;

    /* renamed from: k, reason: collision with root package name */
    public final TimeInterval f31043k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f31044l;
    public final String m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f31045o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f31046p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f31047q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f31048r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f31049s;

    public CommonWalletObject() {
        this.f31042j = ArrayUtils.newArrayList();
        this.f31044l = ArrayUtils.newArrayList();
        this.f31045o = ArrayUtils.newArrayList();
        this.f31047q = ArrayUtils.newArrayList();
        this.f31048r = ArrayUtils.newArrayList();
        this.f31049s = ArrayUtils.newArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f31033a, false);
        f.P0(parcel, 3, this.f31034b, false);
        f.P0(parcel, 4, this.f31035c, false);
        f.P0(parcel, 5, this.f31036d, false);
        f.P0(parcel, 6, this.f31037e, false);
        f.P0(parcel, 7, this.f31038f, false);
        f.P0(parcel, 8, this.f31039g, false);
        f.P0(parcel, 9, this.f31040h, false);
        f.U0(parcel, 10, 4);
        parcel.writeInt(this.f31041i);
        f.T0(parcel, 11, this.f31042j);
        f.O0(parcel, 12, this.f31043k, i10);
        f.T0(parcel, 13, this.f31044l);
        f.P0(parcel, 14, this.m, false);
        f.P0(parcel, 15, this.n, false);
        f.T0(parcel, 16, this.f31045o);
        f.U0(parcel, 17, 4);
        parcel.writeInt(this.f31046p ? 1 : 0);
        f.T0(parcel, 18, this.f31047q);
        f.T0(parcel, 19, this.f31048r);
        f.T0(parcel, 20, this.f31049s);
        f.W0(V0, parcel);
    }

    public CommonWalletObject(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, ArrayList arrayList, TimeInterval timeInterval, ArrayList arrayList2, String str9, String str10, ArrayList arrayList3, boolean z5, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6) {
        this.f31033a = str;
        this.f31034b = str2;
        this.f31035c = str3;
        this.f31036d = str4;
        this.f31037e = str5;
        this.f31038f = str6;
        this.f31039g = str7;
        this.f31040h = str8;
        this.f31041i = i10;
        this.f31042j = arrayList;
        this.f31043k = timeInterval;
        this.f31044l = arrayList2;
        this.m = str9;
        this.n = str10;
        this.f31045o = arrayList3;
        this.f31046p = z5;
        this.f31047q = arrayList4;
        this.f31048r = arrayList5;
        this.f31049s = arrayList6;
    }
}
