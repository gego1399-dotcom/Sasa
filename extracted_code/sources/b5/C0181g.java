package B5;

import android.content.Intent;
import com.braze.Braze;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0181g implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1565a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f1566b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Braze f1567c;

    public /* synthetic */ C0181g(Intent intent, Braze braze, int i10) {
        this.f1565a = i10;
        this.f1566b = intent;
        this.f1567c = braze;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit handleInAppMessageTestPush$lambda$179;
        Unit logPushNotificationOpened$lambda$62;
        switch (this.f1565a) {
            case 0:
                handleInAppMessageTestPush$lambda$179 = Braze.handleInAppMessageTestPush$lambda$179(this.f1566b, this.f1567c);
                return handleInAppMessageTestPush$lambda$179;
            default:
                logPushNotificationOpened$lambda$62 = Braze.logPushNotificationOpened$lambda$62(this.f1566b, this.f1567c);
                return logPushNotificationOpened$lambda$62;
        }
    }
}
