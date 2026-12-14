package t6;

import com.braze.models.inappmessage.IInAppMessage;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.braze.ui.inappmessage.InAppMessageManagerBase;
import kotlin.jvm.functions.Function0;

/* renamed from: t6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4858a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IInAppMessage f55123b;

    public /* synthetic */ C4858a(IInAppMessage iInAppMessage, int i10) {
        this.f55122a = i10;
        this.f55123b = iInAppMessage;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String requestDisplayInAppMessage$lambda$33;
        String displayInAppMessage$lambda$37;
        String displayInAppMessage$lambda$52;
        String defaultInAppMessageViewFactory$lambda$1;
        switch (this.f55122a) {
            case 0:
                requestDisplayInAppMessage$lambda$33 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$33(this.f55123b);
                return requestDisplayInAppMessage$lambda$33;
            case 1:
                displayInAppMessage$lambda$37 = BrazeInAppMessageManager.displayInAppMessage$lambda$37(this.f55123b);
                return displayInAppMessage$lambda$37;
            case 2:
                displayInAppMessage$lambda$52 = BrazeInAppMessageManager.displayInAppMessage$lambda$52(this.f55123b);
                return displayInAppMessage$lambda$52;
            default:
                defaultInAppMessageViewFactory$lambda$1 = InAppMessageManagerBase.getDefaultInAppMessageViewFactory$lambda$1(this.f55123b);
                return defaultInAppMessageViewFactory$lambda$1;
        }
    }
}
