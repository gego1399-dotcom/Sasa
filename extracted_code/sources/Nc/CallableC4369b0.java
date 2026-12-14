package nc;

import com.checkout.components.wallet.BuildConfig;
import com.google.android.gms.internal.measurement.C2131b6;
import com.google.android.gms.internal.measurement.C2200i5;
import dc.C2912h0;
import io.sentry.SentryBaseEvent;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: nc.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class CallableC4369b0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52572a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4372c0 f52573b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f52574c;

    public /* synthetic */ CallableC4369b0(C4372c0 c4372c0, String str, int i10) {
        this.f52572a = i10;
        this.f52573b = c4372c0;
        this.f52574c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f52572a) {
            case 0:
                return new C2200i5(new CallableC4369b0(this.f52573b, this.f52574c, 1));
            case 1:
                C4372c0 c4372c0 = this.f52573b;
                C4395k c4395k = c4372c0.f52883c.f52282d;
                E1.U(c4395k);
                String str = this.f52574c;
                X F02 = c4395k.F0(str);
                HashMap hashMap = new HashMap();
                hashMap.put(SentryBaseEvent.JsonKeys.PLATFORM, BuildConfig.PLATFORM_TYPE);
                hashMap.put("package_name", str);
                ((C4390i0) c4372c0.f50144b).f52671e.H();
                hashMap.put("gmp_version", 161000L);
                if (F02 != null) {
                    String O6 = F02.O();
                    if (O6 != null) {
                        hashMap.put("app_version", O6);
                    }
                    hashMap.put("app_version_int", Long.valueOf(F02.Q()));
                    hashMap.put("dynamite_version", Long.valueOf(F02.b()));
                }
                return hashMap;
            default:
                C2912h0 c2912h0 = new C2912h0(18, this.f52573b, this.f52574c);
                C2131b6 c2131b6 = new C2131b6("internal.remoteConfig", 0);
                c2131b6.f29991b.put("getValue", new C2200i5(c2131b6, c2912h0));
                return c2131b6;
        }
    }
}
