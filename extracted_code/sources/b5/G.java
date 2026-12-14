package B5;

import com.braze.Braze;
import com.braze.events.InAppMessageEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class G implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1496a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f1497b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InAppMessageEvent f1498c;

    public /* synthetic */ G(Braze braze, InAppMessageEvent inAppMessageEvent, int i10) {
        this.f1496a = i10;
        this.f1497b = braze;
        this.f1498c = inAppMessageEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit reenqueueInAppMessage$lambda$191;
        Unit retryInAppMessage$lambda$189;
        switch (this.f1496a) {
            case 0:
                reenqueueInAppMessage$lambda$191 = Braze.reenqueueInAppMessage$lambda$191(this.f1497b, this.f1498c);
                return reenqueueInAppMessage$lambda$191;
            default:
                retryInAppMessage$lambda$189 = Braze.retryInAppMessage$lambda$189(this.f1497b, this.f1498c);
                return retryInAppMessage$lambda$189;
        }
    }
}
