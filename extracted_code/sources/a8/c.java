package A8;

import Em.X;
import Gl.A;
import Ig.M;
import com.checkout.components.core.data.remote.CardCvvTokenizeApi;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.wallet.BuildConfig;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import t8.AbstractC4863b;
import t8.AbstractC4864c;
import w8.AbstractC5088a;
import w8.C5089b;
import y8.InterfaceC5325a;

/* loaded from: classes3.dex */
public final class c implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f698a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4725d f699b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4725d f700c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4725d f701d;

    public /* synthetic */ c(Object obj, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, InterfaceC4725d interfaceC4725d3, int i10) {
        this.f698a = i10;
        this.f699b = interfaceC4725d;
        this.f700c = interfaceC4725d2;
        this.f701d = interfaceC4725d3;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        String str;
        String str2;
        int i10 = this.f698a;
        InterfaceC4725d interfaceC4725d = this.f701d;
        InterfaceC4725d interfaceC4725d2 = this.f700c;
        InterfaceC4725d interfaceC4725d3 = this.f699b;
        switch (i10) {
            case 0:
                M moshi = (M) interfaceC4725d3.get();
                A httpClient = (A) interfaceC4725d2.get();
                C5089b environmentConfig = (C5089b) interfaceC4725d.get();
                Intrinsics.d(moshi, "moshi");
                Intrinsics.d(httpClient, "httpClient");
                Intrinsics.d(environmentConfig, "environmentConfig");
                X x10 = new X(0);
                int i11 = AbstractC5088a.f56938a[environmentConfig.f56939a.ordinal()];
                if (i11 == 1) {
                    str = "https://checkout-android-components-insights.checkout.com";
                } else {
                    if (i11 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "https://checkout-android-components-insights.sandbox.checkout.com";
                }
                x10.e(str);
                x10.a(new Gm.a(moshi));
                x10.f4418b = httpClient;
                Object b7 = x10.f().b(InterfaceC5325a.class);
                Intrinsics.c(b7, "create(...)");
                return (InterfaceC5325a) b7;
            default:
                M moshi2 = (M) interfaceC4725d3.get();
                A httpClient2 = (A) interfaceC4725d2.get();
                Environment environment = (Environment) interfaceC4725d.get();
                Intrinsics.d(moshi2, "moshi");
                Intrinsics.d(httpClient2, "httpClient");
                Intrinsics.d(environment, "environment");
                X x11 = new X(0);
                Object obj = AbstractC4864c.f55144a;
                int i12 = AbstractC4863b.f55143a[environment.ordinal()];
                if (i12 == 1) {
                    str2 = BuildConfig.API_URL_SANDBOX;
                } else {
                    if (i12 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str2 = BuildConfig.API_URL_PRODUCTION;
                }
                x11.e(str2);
                x11.a(new Gm.a(moshi2));
                x11.f4418b = httpClient2;
                Object b8 = x11.f().b(CardCvvTokenizeApi.class);
                Intrinsics.c(b8, "create(...)");
                return (CardCvvTokenizeApi) b8;
        }
    }
}
