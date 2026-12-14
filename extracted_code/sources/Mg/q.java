package Mg;

import com.braze.brazeplugin.BrazePlugin;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.ui.inappmessage.InAppMessageOperation;
import com.braze.ui.inappmessage.listeners.DefaultInAppMessageManagerListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class q extends DefaultInAppMessageManagerListener {
    @Override // com.braze.ui.inappmessage.listeners.DefaultInAppMessageManagerListener, com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final InAppMessageOperation beforeInAppMessageDisplayed(IInAppMessage inAppMessage) {
        Intrinsics.d(inAppMessage, "inAppMessage");
        BrazePlugin.INSTANCE.processInAppMessage(inAppMessage);
        return inAppMessage.getExtras().get("APP_STORE_REVIEW") != null ? InAppMessageOperation.DISCARD : InAppMessageOperation.DISPLAY_NOW;
    }
}
