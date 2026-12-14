package B5;

import com.braze.Braze;
import com.braze.events.InAppMessageEvent;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class F implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InAppMessageEvent f1495b;

    public /* synthetic */ F(InAppMessageEvent inAppMessageEvent, int i10) {
        this.f1494a = i10;
        this.f1495b = inAppMessageEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String reenqueueInAppMessage$lambda$190;
        String retryInAppMessage$lambda$188;
        switch (this.f1494a) {
            case 0:
                reenqueueInAppMessage$lambda$190 = Braze.reenqueueInAppMessage$lambda$190(this.f1495b);
                return reenqueueInAppMessage$lambda$190;
            default:
                retryInAppMessage$lambda$188 = Braze.retryInAppMessage$lambda$188(this.f1495b);
                return retryInAppMessage$lambda$188;
        }
    }
}
