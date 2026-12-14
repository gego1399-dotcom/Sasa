package com.google.android.gms.internal.auth;

import android.os.Parcel;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.nio.charset.Charset;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.auth.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2065j0 implements RemoteCall, H {

    /* renamed from: c, reason: collision with root package name */
    public static final X f29410c = new X(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29411a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f29412b;

    public /* synthetic */ C2065j0(int i10, Object obj) {
        this.f29411a = i10;
        this.f29412b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        switch (this.f29411a) {
            case 1:
                ProxyRequest proxyRequest = (ProxyRequest) this.f29412b;
                BinderC2060h binderC2060h = new BinderC2060h(0, (C4874j) obj2);
                C2058g c2058g = (C2058g) ((C2054e) obj).getService();
                Parcel H02 = c2058g.H0();
                AbstractC2078q.d(H02, binderC2060h);
                AbstractC2078q.c(H02, proxyRequest);
                c2058g.J0(1, H02);
                break;
            default:
                zzbw zzbwVar = (zzbw) this.f29412b;
                U0 u02 = (U0) ((T0) obj).getService();
                X0 x02 = new X0(0, (C4874j) obj2);
                Parcel H03 = u02.H0();
                AbstractC2078q.d(H03, x02);
                AbstractC2078q.c(H03, zzbwVar);
                u02.J0(2, H03);
                break;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:8|(4:10|(1:12)|13|14)|15|(4:17|(1:19)|13|14)|20|(1:22)|23|24|25|26|27|28|(1:30)(1:82)|31|(6:33|34|35|36|37|(2:38|(3:40|(3:55|56|57)(7:42|43|(2:45|(1:48))|49|(1:51)|52|53)|54)(4:58|59|60|61)))(1:81)|62|14) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0073, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0074, code lost:
    
        android.util.Log.e("HermeticFileOverrides", "no data dir", r0);
        r6 = com.google.android.gms.internal.auth.E.f29351a;
     */
    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.gms.internal.auth.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b() {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C2065j0.b():java.lang.Object");
    }

    public /* synthetic */ C2065j0(GoogleApi googleApi, AbstractSafeParcelable abstractSafeParcelable, int i10) {
        this.f29411a = i10;
        this.f29412b = abstractSafeParcelable;
    }

    public C2065j0() {
        InterfaceC2073n0 interfaceC2073n0;
        this.f29411a = 0;
        try {
            interfaceC2073n0 = (InterfaceC2073n0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC2073n0 = f29410c;
        }
        C2063i0 c2063i0 = new C2063i0(X.f29392b, interfaceC2073n0);
        Charset charset = AbstractC2049b0.f29397a;
        this.f29412b = c2063i0;
    }
}
