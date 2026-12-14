package nc;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.adjust.sdk.Constants;
import com.huawei.hms.support.api.entity.core.CommonCode;

/* loaded from: classes3.dex */
public final /* synthetic */ class A0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0 f52247b;

    public /* synthetic */ A0(O0 o02, int i10) {
        this.f52246a = i10;
        this.f52247b = o02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52246a) {
            case 0:
                this.f52247b.g0();
                break;
            case 1:
                C4426y0 c4426y0 = this.f52247b.f52412r;
                C4390i0 c4390i0 = c4426y0.f52891a;
                C4384g0 c4384g0 = c4390i0.f52674h;
                O0 o02 = c4390i0.n;
                Z z5 = c4390i0.f52672f;
                C4390i0.m(c4384g0);
                c4384g0.B();
                if (c4426y0.d()) {
                    if (c4426y0.c()) {
                        C4390i0.k(z5);
                        z5.f52553x.d(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString(Constants.MEDIUM, "(not set)");
                        bundle.putString("_cis", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                        bundle.putLong("_cc", 1L);
                        C4390i0.l(o02);
                        o02.I("auto", "_cmpx", bundle);
                    } else {
                        C4390i0.k(z5);
                        A2.d dVar = z5.f52553x;
                        String c2 = dVar.c();
                        if (TextUtils.isEmpty(c2)) {
                            S s6 = c4390i0.f52673g;
                            C4390i0.m(s6);
                            s6.f52429h.b("Cache still valid but referrer not found");
                        } else {
                            long g8 = z5.f52554y.g() / 3600000;
                            Uri parse = Uri.parse(c2);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(parse.getPath(), bundle2);
                            for (String str : parse.getQueryParameterNames()) {
                                bundle2.putString(str, parse.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", (g8 - 1) * 3600000);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            C4390i0.l(o02);
                            o02.I(str2, "_cmp", (Bundle) pair.second);
                        }
                        dVar.d(null);
                    }
                    C4390i0.k(z5);
                    z5.f52554y.h(0L);
                    break;
                }
                break;
            case 2:
                O0 o03 = this.f52247b;
                o03.B();
                C4390i0 c4390i02 = (C4390i0) o03.f50144b;
                Z z6 = c4390i02.f52672f;
                S s10 = c4390i02.f52673g;
                C4390i0.k(z6);
                Y y6 = z6.u;
                if (y6.a()) {
                    C4390i0.m(s10);
                    s10.n.b("Deferred Deep Link already retrieved. Not fetching again.");
                    break;
                } else {
                    I2.w0 w0Var = z6.f52551v;
                    long g9 = w0Var.g();
                    w0Var.h(1 + g9);
                    if (g9 >= 5) {
                        C4390i0.m(s10);
                        s10.f52431j.b("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        y6.b(true);
                        break;
                    } else {
                        if (o03.f52414t == null) {
                            o03.f52414t = new B0(o03, c4390i02, 2);
                        }
                        o03.f52414t.b(0L);
                        break;
                    }
                }
            default:
                this.f52247b.g0();
                break;
        }
    }
}
