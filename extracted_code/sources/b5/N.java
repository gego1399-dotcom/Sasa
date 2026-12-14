package B5;

import android.app.Activity;
import com.braze.BrazeActivityLifecycleCallbackListener;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class N implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f1514b;

    public /* synthetic */ N(Activity activity, int i10) {
        this.f1513a = i10;
        this.f1514b = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String onActivityPaused$lambda$8;
        String onActivityResumed$lambda$7;
        String registerInAppMessageManager$lambda$10;
        switch (this.f1513a) {
            case 0:
                onActivityPaused$lambda$8 = BrazeActivityLifecycleCallbackListener.onActivityPaused$lambda$8(this.f1514b);
                return onActivityPaused$lambda$8;
            case 1:
                onActivityResumed$lambda$7 = BrazeActivityLifecycleCallbackListener.onActivityResumed$lambda$7(this.f1514b);
                return onActivityResumed$lambda$7;
            default:
                registerInAppMessageManager$lambda$10 = BrazeInAppMessageManager.registerInAppMessageManager$lambda$10(this.f1514b);
                return registerInAppMessageManager$lambda$10;
        }
    }
}
