package B5;

import android.app.Activity;
import android.content.Intent;
import com.braze.BrazeActivityLifecycleCallbackListener;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class M implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f1512b;

    public /* synthetic */ M(Activity activity, int i10) {
        this.f1511a = i10;
        this.f1512b = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String onActivityStopped$lambda$5;
        String onActivityStarted$lambda$4;
        String onActivityCreated$lambda$10;
        String unregisterInAppMessageManager$lambda$19;
        String unregisterInAppMessageManager$lambda$21;
        switch (this.f1511a) {
            case 0:
                onActivityStopped$lambda$5 = BrazeActivityLifecycleCallbackListener.onActivityStopped$lambda$5(this.f1512b);
                return onActivityStopped$lambda$5;
            case 1:
                onActivityStarted$lambda$4 = BrazeActivityLifecycleCallbackListener.onActivityStarted$lambda$4(this.f1512b);
                return onActivityStarted$lambda$4;
            case 2:
                onActivityCreated$lambda$10 = BrazeActivityLifecycleCallbackListener.onActivityCreated$lambda$10(this.f1512b);
                return onActivityCreated$lambda$10;
            case 3:
                Activity activity = this.f1512b;
                Intent launchIntentForPackage = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setPackage(null);
                }
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setFlags(67108864);
                }
                activity.startActivity(launchIntentForPackage);
                return Unit.INSTANCE;
            case 4:
                unregisterInAppMessageManager$lambda$19 = BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$19(this.f1512b);
                return unregisterInAppMessageManager$lambda$19;
            default:
                unregisterInAppMessageManager$lambda$21 = BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$21(this.f1512b);
                return unregisterInAppMessageManager$lambda$21;
        }
    }
}
