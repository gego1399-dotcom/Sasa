package V5;

import com.braze.push.BrazeNotificationUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16761a;

    public /* synthetic */ e(int i10) {
        this.f16761a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String contentIfPresent$lambda$31;
        String smallIcon$lambda$35;
        String smallIcon$lambda$36;
        String handleNotificationDeleted$lambda$3;
        String setShowWhen$lambda$37;
        String soundIfPresentAndSupported$lambda$45;
        String soundIfPresentAndSupported$lambda$46;
        String priorityIfPresentAndSupported$lambda$49;
        String categoryIfPresentAndSupported$lambda$53;
        String categoryIfPresentAndSupported$lambda$54;
        String visibilityIfPresentAndSupported$lambda$55;
        String handleNotificationOpened$lambda$0;
        String tickerIfPresent$lambda$32;
        String summaryTextIfPresentAndSupported$lambda$47;
        String summaryTextIfPresentAndSupported$lambda$48;
        String accentColorIfPresentAndSupported$lambda$50;
        String accentColorIfPresentAndSupported$lambda$52$lambda$51;
        String contentIntentIfPresent$lambda$33;
        String titleIfPresent$lambda$30;
        String largeIconIfPresentAndSupported$lambda$38;
        String largeIconIfPresentAndSupported$lambda$39;
        String largeIconIfPresentAndSupported$lambda$41;
        String handleNotificationOpened$lambda$1;
        String largeIconIfPresentAndSupported$lambda$42;
        String largeIconIfPresentAndSupported$lambda$43;
        String largeIconIfPresentAndSupported$lambda$44;
        String orCreateNotificationChannelId$lambda$68;
        String handleCancelNotificationAction$lambda$62;
        String wakeScreenIfAppropriate$lambda$22;
        String wakeScreenIfAppropriate$lambda$23;
        switch (this.f16761a) {
            case 0:
                contentIfPresent$lambda$31 = BrazeNotificationUtils.setContentIfPresent$lambda$31();
                return contentIfPresent$lambda$31;
            case 1:
                smallIcon$lambda$35 = BrazeNotificationUtils.setSmallIcon$lambda$35();
                return smallIcon$lambda$35;
            case 2:
                smallIcon$lambda$36 = BrazeNotificationUtils.setSmallIcon$lambda$36();
                return smallIcon$lambda$36;
            case 3:
                handleNotificationDeleted$lambda$3 = BrazeNotificationUtils.handleNotificationDeleted$lambda$3();
                return handleNotificationDeleted$lambda$3;
            case 4:
                setShowWhen$lambda$37 = BrazeNotificationUtils.setSetShowWhen$lambda$37();
                return setShowWhen$lambda$37;
            case 5:
                soundIfPresentAndSupported$lambda$45 = BrazeNotificationUtils.setSoundIfPresentAndSupported$lambda$45();
                return soundIfPresentAndSupported$lambda$45;
            case 6:
                soundIfPresentAndSupported$lambda$46 = BrazeNotificationUtils.setSoundIfPresentAndSupported$lambda$46();
                return soundIfPresentAndSupported$lambda$46;
            case 7:
                priorityIfPresentAndSupported$lambda$49 = BrazeNotificationUtils.setPriorityIfPresentAndSupported$lambda$49();
                return priorityIfPresentAndSupported$lambda$49;
            case 8:
                categoryIfPresentAndSupported$lambda$53 = BrazeNotificationUtils.setCategoryIfPresentAndSupported$lambda$53();
                return categoryIfPresentAndSupported$lambda$53;
            case 9:
                categoryIfPresentAndSupported$lambda$54 = BrazeNotificationUtils.setCategoryIfPresentAndSupported$lambda$54();
                return categoryIfPresentAndSupported$lambda$54;
            case 10:
                visibilityIfPresentAndSupported$lambda$55 = BrazeNotificationUtils.setVisibilityIfPresentAndSupported$lambda$55();
                return visibilityIfPresentAndSupported$lambda$55;
            case 11:
                handleNotificationOpened$lambda$0 = BrazeNotificationUtils.handleNotificationOpened$lambda$0();
                return handleNotificationOpened$lambda$0;
            case 12:
                tickerIfPresent$lambda$32 = BrazeNotificationUtils.setTickerIfPresent$lambda$32();
                return tickerIfPresent$lambda$32;
            case 13:
                summaryTextIfPresentAndSupported$lambda$47 = BrazeNotificationUtils.setSummaryTextIfPresentAndSupported$lambda$47();
                return summaryTextIfPresentAndSupported$lambda$47;
            case 14:
                summaryTextIfPresentAndSupported$lambda$48 = BrazeNotificationUtils.setSummaryTextIfPresentAndSupported$lambda$48();
                return summaryTextIfPresentAndSupported$lambda$48;
            case 15:
                accentColorIfPresentAndSupported$lambda$50 = BrazeNotificationUtils.setAccentColorIfPresentAndSupported$lambda$50();
                return accentColorIfPresentAndSupported$lambda$50;
            case 16:
                accentColorIfPresentAndSupported$lambda$52$lambda$51 = BrazeNotificationUtils.setAccentColorIfPresentAndSupported$lambda$52$lambda$51();
                return accentColorIfPresentAndSupported$lambda$52$lambda$51;
            case 17:
                contentIntentIfPresent$lambda$33 = BrazeNotificationUtils.setContentIntentIfPresent$lambda$33();
                return contentIntentIfPresent$lambda$33;
            case 18:
                titleIfPresent$lambda$30 = BrazeNotificationUtils.setTitleIfPresent$lambda$30();
                return titleIfPresent$lambda$30;
            case 19:
                largeIconIfPresentAndSupported$lambda$38 = BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$38();
                return largeIconIfPresentAndSupported$lambda$38;
            case 20:
                largeIconIfPresentAndSupported$lambda$39 = BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$39();
                return largeIconIfPresentAndSupported$lambda$39;
            case 21:
                largeIconIfPresentAndSupported$lambda$41 = BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$41();
                return largeIconIfPresentAndSupported$lambda$41;
            case 22:
                handleNotificationOpened$lambda$1 = BrazeNotificationUtils.handleNotificationOpened$lambda$1();
                return handleNotificationOpened$lambda$1;
            case 23:
                largeIconIfPresentAndSupported$lambda$42 = BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$42();
                return largeIconIfPresentAndSupported$lambda$42;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                largeIconIfPresentAndSupported$lambda$43 = BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$43();
                return largeIconIfPresentAndSupported$lambda$43;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                largeIconIfPresentAndSupported$lambda$44 = BrazeNotificationUtils.setLargeIconIfPresentAndSupported$lambda$44();
                return largeIconIfPresentAndSupported$lambda$44;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                orCreateNotificationChannelId$lambda$68 = BrazeNotificationUtils.getOrCreateNotificationChannelId$lambda$68();
                return orCreateNotificationChannelId$lambda$68;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                handleCancelNotificationAction$lambda$62 = BrazeNotificationUtils.handleCancelNotificationAction$lambda$62();
                return handleCancelNotificationAction$lambda$62;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                wakeScreenIfAppropriate$lambda$22 = BrazeNotificationUtils.wakeScreenIfAppropriate$lambda$22();
                return wakeScreenIfAppropriate$lambda$22;
            default:
                wakeScreenIfAppropriate$lambda$23 = BrazeNotificationUtils.wakeScreenIfAppropriate$lambda$23();
                return wakeScreenIfAppropriate$lambda$23;
        }
    }
}
