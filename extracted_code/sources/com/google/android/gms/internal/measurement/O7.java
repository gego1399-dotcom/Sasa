package com.google.android.gms.internal.measurement;

import S0.C0871h0;
import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import md.AbstractRunnableC4227c;
import md.InterfaceC4249z;

/* loaded from: classes3.dex */
public final /* synthetic */ class O7 implements InterfaceC4249z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29854a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0871h0 f29855b;

    public /* synthetic */ O7(C0871h0 c0871h0, int i10) {
        this.f29854a = i10;
        this.f29855b = c0871h0;
    }

    @Override // md.InterfaceC4249z
    public final ListenableFuture call() {
        ListenableFuture q5;
        int i10 = this.f29854a;
        C0871h0 c0871h0 = this.f29855b;
        int i11 = 4;
        switch (i10) {
            case 0:
                md.Y y6 = (md.Y) c0871h0.f14818e;
                try {
                    return md.M.b(c0871h0.t((Uri) md.M.a((ListenableFuture) c0871h0.f14816c)));
                } catch (IOException e10) {
                    gd.o oVar = (gd.o) c0871h0.f14820g;
                    oVar.getClass();
                    if ((e10 instanceof C2351x7) || (e10.getCause() instanceof C2351x7)) {
                        return new md.O(e10);
                    }
                    R7 r7 = (R7) oVar.f45295a;
                    r7.getClass();
                    if (e10.getCause() instanceof C2364z0) {
                        md.P b7 = md.M.b(r7.f29949a);
                        N7 n72 = new N7(c0871h0, 2);
                        int i12 = AbstractC2332v8.f30472a;
                        q5 = AbstractRunnableC4227c.q(md.M.e(b7, new P6(i11, AbstractC2173f8.a(), n72), y6), IOException.class, new A6(i11, e10), md.D.f51784a);
                    } else {
                        q5 = new md.O(e10);
                    }
                    N7 n73 = new N7(c0871h0, 1);
                    int i13 = AbstractC2332v8.f30472a;
                    return md.M.e(q5, new P6(i11, AbstractC2173f8.a(), n73), y6);
                }
            default:
                N7 n74 = new N7(c0871h0, 3);
                int i14 = AbstractC2332v8.f30472a;
                return md.M.c(md.M.e((ListenableFuture) c0871h0.f14816c, new P6(i11, AbstractC2173f8.a(), n74), (md.Y) c0871h0.f14818e));
        }
    }
}
