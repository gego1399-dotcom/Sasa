package B5;

import com.braze.Braze;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0190p implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1589a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f1590b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1591c;

    public /* synthetic */ C0190p(Braze braze, String str, int i10) {
        this.f1589a = i10;
        this.f1590b = braze;
        this.f1591c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit logPushMaxCampaign$lambda$199;
        Unit sdkAuthenticationSignature$lambda$159;
        Unit logFeatureFlagImpression$lambda$83;
        switch (this.f1589a) {
            case 0:
                logPushMaxCampaign$lambda$199 = Braze.logPushMaxCampaign$lambda$199(this.f1590b, this.f1591c);
                return logPushMaxCampaign$lambda$199;
            case 1:
                sdkAuthenticationSignature$lambda$159 = Braze.setSdkAuthenticationSignature$lambda$159(this.f1590b, this.f1591c);
                return sdkAuthenticationSignature$lambda$159;
            default:
                logFeatureFlagImpression$lambda$83 = Braze.logFeatureFlagImpression$lambda$83(this.f1590b, this.f1591c);
                return logFeatureFlagImpression$lambda$83;
        }
    }
}
