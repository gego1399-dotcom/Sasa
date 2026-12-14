package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26680a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Sh.c f26681b;

    public /* synthetic */ b(Sh.c cVar, int i10) {
        this.f26680a = i10;
        this.f26681b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit up$lambda$3$lambda$2$lambda$1;
        Unit up$lambda$22$lambda$21$lambda$20;
        Unit up$lambda$25$lambda$24$lambda$23;
        Unit up$lambda$19$lambda$18$lambda$17;
        switch (this.f26680a) {
            case 0:
                up$lambda$3$lambda$2$lambda$1 = AdPlayerPlatformApi.Companion.setUp$lambda$3$lambda$2$lambda$1(this.f26681b, (Result) obj);
                return up$lambda$3$lambda$2$lambda$1;
            case 1:
                up$lambda$22$lambda$21$lambda$20 = AdtechSDKApi.Companion.setUp$lambda$22$lambda$21$lambda$20(this.f26681b, (Result) obj);
                return up$lambda$22$lambda$21$lambda$20;
            case 2:
                up$lambda$25$lambda$24$lambda$23 = AdtechSDKApi.Companion.setUp$lambda$25$lambda$24$lambda$23(this.f26681b, (Result) obj);
                return up$lambda$25$lambda$24$lambda$23;
            default:
                up$lambda$19$lambda$18$lambda$17 = AdtechSDKApi.Companion.setUp$lambda$19$lambda$18$lambda$17(this.f26681b, (Result) obj);
                return up$lambda$19$lambda$18$lambda$17;
        }
    }
}
