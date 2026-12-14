package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.RemoteCall;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class K6 implements RemoteCall {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f29782c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static volatile hd.q0 f29783d;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29784a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29785b;

    public /* synthetic */ K6(String str, int i10) {
        this.f29784a = i10;
        this.f29785b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        int i10 = this.f29784a;
        String str = this.f29785b;
        C4874j c4874j = (C4874j) obj2;
        C2260o5 c2260o5 = (C2260o5) obj;
        switch (i10) {
            case 1:
                int i11 = C2230l5.m;
                BinderC2220k5 binderC2220k5 = new BinderC2220k5(c4874j);
                C2250n5 c2250n5 = (C2250n5) c2260o5.getService();
                Parcel I02 = c2250n5.I0();
                R2.c(I02, binderC2220k5);
                I02.writeString(str);
                I02.writeString("");
                I02.writeString(null);
                c2250n5.L0(11, I02);
                break;
            default:
                int i12 = C2230l5.m;
                BinderC2220k5 binderC2220k52 = new BinderC2220k5(c4874j);
                C2250n5 c2250n52 = (C2250n5) c2260o5.getService();
                Parcel I03 = c2250n52.I0();
                R2.c(I03, binderC2220k52);
                I03.writeString(str);
                c2250n52.L0(5, I03);
                break;
        }
    }

    public K6(Context context, L6 l62) {
        this.f29784a = 0;
        this.f29785b = l62.t() ? AbstractC2349x5.b(context, l62.s()) : l62.s();
    }
}
