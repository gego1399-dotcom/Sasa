package t6;

import com.braze.events.BrazeUserChangeEvent;
import com.braze.events.IEventSubscriber;
import com.braze.events.InAppMessageEvent;
import com.braze.events.SdkDataWipeEvent;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;

/* renamed from: t6.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4861d implements IEventSubscriber {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55126a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeInAppMessageManager f55127b;

    public /* synthetic */ C4861d(BrazeInAppMessageManager brazeInAppMessageManager, int i10) {
        this.f55126a = i10;
        this.f55127b = brazeInAppMessageManager;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) {
        switch (this.f55126a) {
            case 0:
                BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$5(this.f55127b, (SdkDataWipeEvent) obj);
                break;
            case 1:
                BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57(this.f55127b, (BrazeUserChangeEvent) obj);
                break;
            default:
                BrazeInAppMessageManager.createInAppMessageEventSubscriber$lambda$53(this.f55127b, (InAppMessageEvent) obj);
                break;
        }
    }
}
