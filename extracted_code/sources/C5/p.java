package C5;

import com.braze.brazeplugin.BrazePlugin;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2612a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f2613b;

    public /* synthetic */ p(HashMap hashMap, int i10) {
        this.f2612a = i10;
        this.f2613b = hashMap;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit handleSdkAuthenticationError$lambda$63;
        Unit handlePushEvent$lambda$12;
        Unit processBanners$lambda$5;
        Unit processInAppMessage$lambda$1;
        switch (this.f2612a) {
            case 0:
                handleSdkAuthenticationError$lambda$63 = BrazePlugin.handleSdkAuthenticationError$lambda$63(this.f2613b, (BrazePlugin) obj);
                return handleSdkAuthenticationError$lambda$63;
            case 1:
                handlePushEvent$lambda$12 = BrazePlugin.Companion.handlePushEvent$lambda$12(this.f2613b, (BrazePlugin) obj);
                return handlePushEvent$lambda$12;
            case 2:
                processBanners$lambda$5 = BrazePlugin.Companion.processBanners$lambda$5(this.f2613b, (BrazePlugin) obj);
                return processBanners$lambda$5;
            default:
                processInAppMessage$lambda$1 = BrazePlugin.Companion.processInAppMessage$lambda$1(this.f2613b, (BrazePlugin) obj);
                return processInAppMessage$lambda$1;
        }
    }
}
