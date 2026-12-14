package B5;

import com.braze.Braze;
import com.braze.brazeplugin.BrazeBannerView;
import com.braze.models.inappmessage.InAppMessageHtmlBase;
import com.braze.push.BrazeFirebaseMessagingService;
import com.braze.push.BrazeNotificationUtils;
import com.braze.push.BrazePushReceiver;
import com.braze.support.WebContentUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0179e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1560a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1561b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1562c;

    public /* synthetic */ C0179e(String str, String str2, int i10) {
        this.f1560a = i10;
        this.f1561b = str;
        this.f1562c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String changeUser$lambda$136$lambda$134;
        String logPushStoryPageClicked$lambda$68;
        String addSerializedCardJsonToStorage$lambda$167;
        String addSerializedCardJsonToStorage$lambda$169$lambda$168;
        String _init_$lambda$0;
        String logButtonClick$lambda$5;
        String handleBrazeRemoteMessage$lambda$8;
        String handleContentCardsSerializedCardIfPresent$lambda$72;
        String handleAdmRegistrationIntent$lambda$7;
        String localHtmlUrlFromRemoteUrl$lambda$1;
        String localHtmlUrlFromRemoteUrl$lambda$3;
        String replacePrefetchedUrlsWithLocalAssets$lambda$13;
        switch (this.f1560a) {
            case 0:
                changeUser$lambda$136$lambda$134 = Braze.changeUser$lambda$136$lambda$134(this.f1561b, this.f1562c);
                return changeUser$lambda$136$lambda$134;
            case 1:
                logPushStoryPageClicked$lambda$68 = Braze.logPushStoryPageClicked$lambda$68(this.f1561b, this.f1562c);
                return logPushStoryPageClicked$lambda$68;
            case 2:
                addSerializedCardJsonToStorage$lambda$167 = Braze.addSerializedCardJsonToStorage$lambda$167(this.f1561b, this.f1562c);
                return addSerializedCardJsonToStorage$lambda$167;
            case 3:
                addSerializedCardJsonToStorage$lambda$169$lambda$168 = Braze.addSerializedCardJsonToStorage$lambda$169$lambda$168(this.f1561b, this.f1562c);
                return addSerializedCardJsonToStorage$lambda$169$lambda$168;
            case 4:
                _init_$lambda$0 = BrazeBannerView._init_$lambda$0(this.f1561b, this.f1562c);
                return _init_$lambda$0;
            case 5:
                return com.braze.communication.dust.i.a(this.f1561b, this.f1562c);
            case 6:
                return com.braze.communication.dust.i.b(this.f1561b, this.f1562c);
            case 7:
                return com.braze.images.a.a(this.f1561b, this.f1562c);
            case 8:
                return com.braze.images.a.d(this.f1561b, this.f1562c);
            case 9:
                return com.braze.images.a.b(this.f1561b, this.f1562c);
            case 10:
                return com.braze.images.a.c(this.f1561b, this.f1562c);
            case 11:
                return com.braze.managers.j.b(this.f1561b, this.f1562c);
            case 12:
                logButtonClick$lambda$5 = InAppMessageHtmlBase.logButtonClick$lambda$5(this.f1561b, this.f1562c);
                return logButtonClick$lambda$5;
            case 13:
                return com.braze.models.outgoing.event.a.r(this.f1561b, this.f1562c);
            case 14:
                return com.braze.models.outgoing.event.a.p(this.f1561b, this.f1562c);
            case 15:
                return com.braze.models.outgoing.event.a.l(this.f1561b, this.f1562c);
            case 16:
                return com.braze.models.outgoing.event.a.n(this.f1561b, this.f1562c);
            case 17:
                return com.braze.models.outgoing.event.a.d(this.f1561b, this.f1562c);
            case 18:
                return com.braze.models.outgoing.event.a.j(this.f1561b, this.f1562c);
            case 19:
                return com.braze.models.outgoing.event.a.t(this.f1561b, this.f1562c);
            case 20:
                return com.braze.models.outgoing.event.a.b(this.f1561b, this.f1562c);
            case 21:
                handleBrazeRemoteMessage$lambda$8 = BrazeFirebaseMessagingService.Companion.handleBrazeRemoteMessage$lambda$8(this.f1561b, this.f1562c);
                return handleBrazeRemoteMessage$lambda$8;
            case 22:
                handleContentCardsSerializedCardIfPresent$lambda$72 = BrazeNotificationUtils.handleContentCardsSerializedCardIfPresent$lambda$72(this.f1561b, this.f1562c);
                return handleContentCardsSerializedCardIfPresent$lambda$72;
            case 23:
                handleAdmRegistrationIntent$lambda$7 = BrazePushReceiver.Companion.handleAdmRegistrationIntent$lambda$7(this.f1561b, this.f1562c);
                return handleAdmRegistrationIntent$lambda$7;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                localHtmlUrlFromRemoteUrl$lambda$1 = WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$1(this.f1561b, this.f1562c);
                return localHtmlUrlFromRemoteUrl$lambda$1;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                localHtmlUrlFromRemoteUrl$lambda$3 = WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$3(this.f1561b, this.f1562c);
                return localHtmlUrlFromRemoteUrl$lambda$3;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                replacePrefetchedUrlsWithLocalAssets$lambda$13 = WebContentUtils.replacePrefetchedUrlsWithLocalAssets$lambda$13(this.f1561b, this.f1562c);
                return replacePrefetchedUrlsWithLocalAssets$lambda$13;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.triggers.managers.a.a(this.f1561b, this.f1562c);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.triggers.managers.b.a(this.f1561b, this.f1562c);
            default:
                return com.braze.triggers.managers.b.d(this.f1561b, this.f1562c);
        }
    }
}
