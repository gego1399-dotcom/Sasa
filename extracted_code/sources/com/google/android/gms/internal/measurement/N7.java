package com.google.android.gms.internal.measurement;

import S0.C0871h0;
import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import md.InterfaceC4223A;

/* loaded from: classes3.dex */
public final /* synthetic */ class N7 implements InterfaceC4223A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29845a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0871h0 f29846b;

    public /* synthetic */ N7(C0871h0 c0871h0, int i10) {
        this.f29845a = i10;
        this.f29846b = c0871h0;
    }

    @Override // md.InterfaceC4223A
    public final ListenableFuture apply(Object obj) {
        ListenableFuture listenableFuture;
        switch (this.f29845a) {
            case 0:
                C0871h0 c0871h0 = this.f29846b;
                synchronized (c0871h0.f14822i) {
                    listenableFuture = (ListenableFuture) c0871h0.f14824k;
                }
                return listenableFuture;
            case 1:
                C0871h0 c0871h02 = this.f29846b;
                return md.M.b(c0871h02.t((Uri) md.M.a((ListenableFuture) c0871h02.f14816c)));
            case 2:
                C0871h0 c0871h03 = this.f29846b;
                c0871h03.u((Uri) md.M.a((ListenableFuture) c0871h03.f14816c), obj);
                return md.P.f51802b;
            default:
                C0871h0 c0871h04 = this.f29846b;
                Uri uri = (Uri) obj;
                Uri build = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(".bak")).build();
                try {
                    C2282q7 c2282q7 = (C2282q7) c0871h04.f14819f;
                    i9 b7 = c2282q7.b(build);
                    if (((H7) b7.f30257a).b((Uri) b7.f30260d)) {
                        i9 b8 = c2282q7.b(build);
                        i9 b10 = c2282q7.b(uri);
                        H7 h72 = (H7) b8.f30257a;
                        if (h72 != ((H7) b10.f30257a)) {
                            throw new C2371z7("Cannot rename file across backends");
                        }
                        h72.g((Uri) b8.f30260d, (Uri) b10.f30260d);
                    }
                    return md.P.f51802b;
                } catch (IOException e10) {
                    return new md.O(e10);
                }
        }
    }
}
