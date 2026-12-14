package V5;

import com.braze.push.BrazeNotificationStyleFactory;
import com.braze.push.BrazeNotificationUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16760a;

    public /* synthetic */ d(int i10) {
        this.f16760a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String inlineImageStyle$lambda$13;
        String inlineImageStyle$lambda$15;
        String storyStyle$lambda$9;
        String storyStyle$lambda$10;
        String populatePushStoryPage$lambda$25;
        String populatePushStoryPage$lambda$26;
        String notificationStyle$lambda$1;
        String populatePushStoryPage$lambda$27;
        String notificationStyle$lambda$2;
        String notificationStyle$lambda$3;
        String notificationStyle$lambda$4;
        String notificationStyle$lambda$5;
        String bigPictureNotificationStyle$lambda$19;
        String bigPictureNotificationStyle$lambda$20;
        String conversationalPushStyle$lambda$21;
        String wakeScreenIfAppropriate$lambda$24;
        String wakeScreenIfAppropriate$lambda$26;
        String sendNotificationOpenedBroadcast$lambda$73;
        String refreshFeatureFlagsIfAppropriate$lambda$11;
        String refreshFeatureFlagsIfAppropriate$lambda$12;
        String handlePushStoryPageClicked$lambda$71;
        String refreshBannersIfAppropriate$lambda$13;
        String refreshBannersIfAppropriate$lambda$14;
        String sendPushMessageReceivedBroadcast$lambda$10;
        String cancelNotification$lambda$64;
        String routeUserWithNotificationOpenedIntent$lambda$4;
        String handleNotificationDeleted$lambda$2;
        String validNotificationChannel$lambda$74;
        String validNotificationChannel$lambda$77;
        String deleteIntent$lambda$34;
        switch (this.f16760a) {
            case 0:
                inlineImageStyle$lambda$13 = BrazeNotificationStyleFactory.Companion.getInlineImageStyle$lambda$13();
                return inlineImageStyle$lambda$13;
            case 1:
                inlineImageStyle$lambda$15 = BrazeNotificationStyleFactory.Companion.getInlineImageStyle$lambda$15();
                return inlineImageStyle$lambda$15;
            case 2:
                storyStyle$lambda$9 = BrazeNotificationStyleFactory.Companion.getStoryStyle$lambda$9();
                return storyStyle$lambda$9;
            case 3:
                storyStyle$lambda$10 = BrazeNotificationStyleFactory.Companion.getStoryStyle$lambda$10();
                return storyStyle$lambda$10;
            case 4:
                populatePushStoryPage$lambda$25 = BrazeNotificationStyleFactory.Companion.populatePushStoryPage$lambda$25();
                return populatePushStoryPage$lambda$25;
            case 5:
                populatePushStoryPage$lambda$26 = BrazeNotificationStyleFactory.Companion.populatePushStoryPage$lambda$26();
                return populatePushStoryPage$lambda$26;
            case 6:
                notificationStyle$lambda$1 = BrazeNotificationStyleFactory.Companion.getNotificationStyle$lambda$1();
                return notificationStyle$lambda$1;
            case 7:
                populatePushStoryPage$lambda$27 = BrazeNotificationStyleFactory.Companion.populatePushStoryPage$lambda$27();
                return populatePushStoryPage$lambda$27;
            case 8:
                notificationStyle$lambda$2 = BrazeNotificationStyleFactory.Companion.getNotificationStyle$lambda$2();
                return notificationStyle$lambda$2;
            case 9:
                notificationStyle$lambda$3 = BrazeNotificationStyleFactory.Companion.getNotificationStyle$lambda$3();
                return notificationStyle$lambda$3;
            case 10:
                notificationStyle$lambda$4 = BrazeNotificationStyleFactory.Companion.getNotificationStyle$lambda$4();
                return notificationStyle$lambda$4;
            case 11:
                notificationStyle$lambda$5 = BrazeNotificationStyleFactory.Companion.getNotificationStyle$lambda$5();
                return notificationStyle$lambda$5;
            case 12:
                bigPictureNotificationStyle$lambda$19 = BrazeNotificationStyleFactory.Companion.getBigPictureNotificationStyle$lambda$19();
                return bigPictureNotificationStyle$lambda$19;
            case 13:
                bigPictureNotificationStyle$lambda$20 = BrazeNotificationStyleFactory.Companion.getBigPictureNotificationStyle$lambda$20();
                return bigPictureNotificationStyle$lambda$20;
            case 14:
                conversationalPushStyle$lambda$21 = BrazeNotificationStyleFactory.Companion.getConversationalPushStyle$lambda$21();
                return conversationalPushStyle$lambda$21;
            case 15:
                wakeScreenIfAppropriate$lambda$24 = BrazeNotificationUtils.wakeScreenIfAppropriate$lambda$24();
                return wakeScreenIfAppropriate$lambda$24;
            case 16:
                wakeScreenIfAppropriate$lambda$26 = BrazeNotificationUtils.wakeScreenIfAppropriate$lambda$26();
                return wakeScreenIfAppropriate$lambda$26;
            case 17:
                sendNotificationOpenedBroadcast$lambda$73 = BrazeNotificationUtils.sendNotificationOpenedBroadcast$lambda$73();
                return sendNotificationOpenedBroadcast$lambda$73;
            case 18:
                refreshFeatureFlagsIfAppropriate$lambda$11 = BrazeNotificationUtils.refreshFeatureFlagsIfAppropriate$lambda$11();
                return refreshFeatureFlagsIfAppropriate$lambda$11;
            case 19:
                refreshFeatureFlagsIfAppropriate$lambda$12 = BrazeNotificationUtils.refreshFeatureFlagsIfAppropriate$lambda$12();
                return refreshFeatureFlagsIfAppropriate$lambda$12;
            case 20:
                handlePushStoryPageClicked$lambda$71 = BrazeNotificationUtils.handlePushStoryPageClicked$lambda$71();
                return handlePushStoryPageClicked$lambda$71;
            case 21:
                refreshBannersIfAppropriate$lambda$13 = BrazeNotificationUtils.refreshBannersIfAppropriate$lambda$13();
                return refreshBannersIfAppropriate$lambda$13;
            case 22:
                refreshBannersIfAppropriate$lambda$14 = BrazeNotificationUtils.refreshBannersIfAppropriate$lambda$14();
                return refreshBannersIfAppropriate$lambda$14;
            case 23:
                sendPushMessageReceivedBroadcast$lambda$10 = BrazeNotificationUtils.sendPushMessageReceivedBroadcast$lambda$10();
                return sendPushMessageReceivedBroadcast$lambda$10;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                cancelNotification$lambda$64 = BrazeNotificationUtils.cancelNotification$lambda$64();
                return cancelNotification$lambda$64;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                routeUserWithNotificationOpenedIntent$lambda$4 = BrazeNotificationUtils.routeUserWithNotificationOpenedIntent$lambda$4();
                return routeUserWithNotificationOpenedIntent$lambda$4;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                handleNotificationDeleted$lambda$2 = BrazeNotificationUtils.handleNotificationDeleted$lambda$2();
                return handleNotificationDeleted$lambda$2;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                validNotificationChannel$lambda$74 = BrazeNotificationUtils.getValidNotificationChannel$lambda$74();
                return validNotificationChannel$lambda$74;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                validNotificationChannel$lambda$77 = BrazeNotificationUtils.getValidNotificationChannel$lambda$77();
                return validNotificationChannel$lambda$77;
            default:
                deleteIntent$lambda$34 = BrazeNotificationUtils.setDeleteIntent$lambda$34();
                return deleteIntent$lambda$34;
        }
    }
}
