package V5;

import com.braze.push.BrazeNotificationActionUtils;
import com.braze.push.BrazeNotificationStyleFactory;
import com.braze.push.BrazeNotificationUtils;
import com.braze.push.BrazePushReceiver;
import com.braze.storage.BannersDataStoreProvider$Companion;
import com.braze.storage.ContentCardsDataStoreProvider$Companion;
import com.braze.storage.FeatureFlagsDataStoreProvider$Companion;
import com.braze.storage.SessionStorageDataStoreProvider$Companion;
import com.braze.storage.TriggerDataStoreProvider$Companion;
import com.braze.storage.b2;
import com.braze.storage.j1;
import com.braze.storage.p;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16756a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f16757b;

    public /* synthetic */ b(String str, int i10) {
        this.f16756a = i10;
        this.f16757b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String addNotificationAction$lambda$8;
        String addNotificationAction$lambda$9;
        String bigPictureNotificationStyle$lambda$18;
        String handlePushStoryPageClicked$lambda$70;
        String routeUserWithNotificationOpenedIntent$lambda$6;
        String validNotificationChannel$lambda$75;
        String validNotificationChannel$lambda$76;
        String prefetchBitmapsIfNewlyReceivedStoryPush$lambda$29$lambda$28;
        String orCreateNotificationChannelId$lambda$66;
        String orCreateNotificationChannelId$lambda$67;
        String handlePushNotificationPayload$lambda$16$lambda$15;
        String handleAdmRegistrationIntent$lambda$8;
        String handleAdmRegistrationIntent$lambda$9;
        String migrateBannerStorageToJson$lambda$3$lambda$1;
        String migrateContentCardsStorageToJson$lambda$3$lambda$1;
        String migrateFeatureFlagStorageToJson$lambda$2$lambda$1;
        String migrateFeatureFlagStorageToJson$lambda$6$lambda$5;
        String migrateSealedSessionsMapToJson$lambda$2$lambda$1;
        String migrateTriggersReeligibilityToJson$lambda$11$lambda$10;
        String migrateTriggersStorageToJson$lambda$4$lambda$2;
        switch (this.f16756a) {
            case 0:
                addNotificationAction$lambda$8 = BrazeNotificationActionUtils.addNotificationAction$lambda$8(this.f16757b);
                return addNotificationAction$lambda$8;
            case 1:
                addNotificationAction$lambda$9 = BrazeNotificationActionUtils.addNotificationAction$lambda$9(this.f16757b);
                return addNotificationAction$lambda$9;
            case 2:
                bigPictureNotificationStyle$lambda$18 = BrazeNotificationStyleFactory.Companion.getBigPictureNotificationStyle$lambda$18(this.f16757b);
                return bigPictureNotificationStyle$lambda$18;
            case 3:
                handlePushStoryPageClicked$lambda$70 = BrazeNotificationUtils.handlePushStoryPageClicked$lambda$70(this.f16757b);
                return handlePushStoryPageClicked$lambda$70;
            case 4:
                routeUserWithNotificationOpenedIntent$lambda$6 = BrazeNotificationUtils.routeUserWithNotificationOpenedIntent$lambda$6(this.f16757b);
                return routeUserWithNotificationOpenedIntent$lambda$6;
            case 5:
                validNotificationChannel$lambda$75 = BrazeNotificationUtils.getValidNotificationChannel$lambda$75(this.f16757b);
                return validNotificationChannel$lambda$75;
            case 6:
                validNotificationChannel$lambda$76 = BrazeNotificationUtils.getValidNotificationChannel$lambda$76(this.f16757b);
                return validNotificationChannel$lambda$76;
            case 7:
                prefetchBitmapsIfNewlyReceivedStoryPush$lambda$29$lambda$28 = BrazeNotificationUtils.prefetchBitmapsIfNewlyReceivedStoryPush$lambda$29$lambda$28(this.f16757b);
                return prefetchBitmapsIfNewlyReceivedStoryPush$lambda$29$lambda$28;
            case 8:
                orCreateNotificationChannelId$lambda$66 = BrazeNotificationUtils.getOrCreateNotificationChannelId$lambda$66(this.f16757b);
                return orCreateNotificationChannelId$lambda$66;
            case 9:
                orCreateNotificationChannelId$lambda$67 = BrazeNotificationUtils.getOrCreateNotificationChannelId$lambda$67(this.f16757b);
                return orCreateNotificationChannelId$lambda$67;
            case 10:
                handlePushNotificationPayload$lambda$16$lambda$15 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$16$lambda$15(this.f16757b);
                return handlePushNotificationPayload$lambda$16$lambda$15;
            case 11:
                handleAdmRegistrationIntent$lambda$8 = BrazePushReceiver.Companion.handleAdmRegistrationIntent$lambda$8(this.f16757b);
                return handleAdmRegistrationIntent$lambda$8;
            case 12:
                handleAdmRegistrationIntent$lambda$9 = BrazePushReceiver.Companion.handleAdmRegistrationIntent$lambda$9(this.f16757b);
                return handleAdmRegistrationIntent$lambda$9;
            case 13:
                return com.braze.requests.b.a(this.f16757b);
            case 14:
                migrateBannerStorageToJson$lambda$3$lambda$1 = BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$3$lambda$1(this.f16757b);
                return migrateBannerStorageToJson$lambda$3$lambda$1;
            case 15:
                migrateContentCardsStorageToJson$lambda$3$lambda$1 = ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$3$lambda$1(this.f16757b);
                return migrateContentCardsStorageToJson$lambda$3$lambda$1;
            case 16:
                migrateFeatureFlagStorageToJson$lambda$2$lambda$1 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$2$lambda$1(this.f16757b);
                return migrateFeatureFlagStorageToJson$lambda$2$lambda$1;
            case 17:
                migrateFeatureFlagStorageToJson$lambda$6$lambda$5 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$6$lambda$5(this.f16757b);
                return migrateFeatureFlagStorageToJson$lambda$6$lambda$5;
            case 18:
                migrateSealedSessionsMapToJson$lambda$2$lambda$1 = SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$2$lambda$1(this.f16757b);
                return migrateSealedSessionsMapToJson$lambda$2$lambda$1;
            case 19:
                migrateTriggersReeligibilityToJson$lambda$11$lambda$10 = TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$11$lambda$10(this.f16757b);
                return migrateTriggersReeligibilityToJson$lambda$11$lambda$10;
            case 20:
                migrateTriggersStorageToJson$lambda$4$lambda$2 = TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$4$lambda$2(this.f16757b);
                return migrateTriggersStorageToJson$lambda$4$lambda$2;
            case 21:
                return b2.a(this.f16757b);
            case 22:
                return j1.f(this.f16757b);
            case 23:
                return j1.d(this.f16757b);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return j1.e(this.f16757b);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return j1.a(this.f16757b);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return j1.b(this.f16757b);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return j1.c(this.f16757b);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return p.e(this.f16757b);
            default:
                return p.g(this.f16757b);
        }
    }
}
