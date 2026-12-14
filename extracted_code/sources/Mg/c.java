package Mg;

import android.app.Activity;
import android.view.View;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.inappmessage.InAppMessageModal;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.braze.ui.inappmessage.IInAppMessageViewFactory;
import com.braze.ui.inappmessage.views.InAppMessageModalView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c implements IInAppMessageViewFactory {
    @Override // com.braze.ui.inappmessage.IInAppMessageViewFactory
    public final View createInAppMessageView(Activity activity, IInAppMessage inAppMessage) {
        View createInAppMessageView;
        View createInAppMessageView2;
        Intrinsics.d(activity, "activity");
        Intrinsics.d(inAppMessage, "inAppMessage");
        if (!(inAppMessage instanceof InAppMessageModal)) {
            IInAppMessageViewFactory defaultInAppMessageViewFactory = BrazeInAppMessageManager.INSTANCE.getInstance().getDefaultInAppMessageViewFactory(inAppMessage);
            return (defaultInAppMessageViewFactory == null || (createInAppMessageView = defaultInAppMessageViewFactory.createInAppMessageView(activity, inAppMessage)) == null) ? new View(activity) : createInAppMessageView;
        }
        IInAppMessageViewFactory defaultInAppMessageViewFactory2 = BrazeInAppMessageManager.INSTANCE.getInstance().getDefaultInAppMessageViewFactory(inAppMessage);
        if (defaultInAppMessageViewFactory2 == null || (createInAppMessageView2 = defaultInAppMessageViewFactory2.createInAppMessageView(activity, inAppMessage)) == null) {
            return new View(activity);
        }
        boolean z5 = createInAppMessageView2 instanceof InAppMessageModalView;
        View view = createInAppMessageView2;
        if (z5) {
            InAppMessageModalView inAppMessageModalView = (InAppMessageModalView) createInAppMessageView2;
            View messageCloseButtonView = inAppMessageModalView.getMessageCloseButtonView();
            view = inAppMessageModalView;
            if (messageCloseButtonView != null) {
                messageCloseButtonView.setBackground(new b());
                view = inAppMessageModalView;
            }
        }
        return view;
    }
}
