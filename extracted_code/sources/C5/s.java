package C5;

import com.braze.brazeplugin.IntegrationInitializer;
import com.braze.events.BannersUpdatedEvent;
import com.braze.events.BrazePushEvent;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.events.FeatureFlagsUpdatedEvent;
import com.braze.events.IEventSubscriber;

/* loaded from: classes.dex */
public final /* synthetic */ class s implements IEventSubscriber {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2619a;

    public /* synthetic */ s(int i10) {
        this.f2619a = i10;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) {
        switch (this.f2619a) {
            case 0:
                IntegrationInitializer.subscribeToPushNotificationEvents$lambda$4((BrazePushEvent) obj);
                break;
            case 1:
                IntegrationInitializer.subscribeToContentCardsUpdatedEvent$lambda$0((ContentCardsUpdatedEvent) obj);
                break;
            case 2:
                IntegrationInitializer.subscribeToFeatureFlagsUpdatedEvent$lambda$6((FeatureFlagsUpdatedEvent) obj);
                break;
            default:
                IntegrationInitializer.subscribeToBannersUpdatedEvent$lambda$2((BannersUpdatedEvent) obj);
                break;
        }
    }
}
