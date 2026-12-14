package gh;

import com.braze.ui.BrazeDeeplinkHandler;
import com.braze.ui.BrazeWebViewActivity;
import com.braze.ui.BrazeWebViewActivity$createWebViewClient$1;
import com.braze.ui.BrazeWebViewClient;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.braze.ui.actions.UriAction;
import com.braze.ui.actions.brazeactions.BrazeActionParser;
import com.braze.ui.actions.brazeactions.steps.BaseBrazeActionStep$Companion$runOnUser$1;
import com.braze.ui.banners.jsinterface.BannerJavascriptInterface;
import com.braze.ui.banners.listeners.DefaultBannerWebViewClientListener;
import com.checkout.address.model.Australia;
import com.checkout.address.model.Canada;
import com.checkout.address.model.US;
import com.checkout.components.card.CardComponent;
import com.checkout.components.core.ui.FlowComponentFactory;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.wallet.WalletComponentFactory;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import h0.AbstractC3508t;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;

/* renamed from: gh.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C3377a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45356a;

    public /* synthetic */ C3377a(int i10) {
        this.f45356a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String createUriActionFromUrlString$lambda$0;
        String createUriActionFromUrlString$lambda$1;
        String onCreate$lambda$1;
        String onRenderProcessGone$lambda$1;
        String markPageFinished$lambda$5$lambda$4;
        String onRenderProcessGone$lambda$13;
        String onPageFinished$lambda$2$lambda$1;
        String parseStringArrayFromJsonString$lambda$34;
        WalletComponentFactory a2;
        String intentArrayWithConfiguredBackStack$lambda$13;
        String openUriWithWebViewActivity$lambda$3;
        String openUriWithWebViewActivityFromPush$lambda$5;
        String intentArrayWithConfiguredBackStack$lambda$9;
        String execute$lambda$1;
        String onError$lambda$0;
        Unit a10;
        String logButtonClick$lambda$1;
        String logClick$lambda$2;
        String requestPushPermission$lambda$5;
        FlowComponentFactory INSTANCE_delegate$lambda$0;
        String onOtherUrlAction$lambda$2;
        String onCloseAction$lambda$0;
        switch (this.f45356a) {
            case 0:
                return new b();
            case 1:
                AbstractC3508t.d("Unexpected call to default provider");
                throw new KotlinNothingValueException();
            case 2:
                return com.braze.triggers.utils.c.b();
            case 3:
                return US.getEntries();
            case 4:
                return Canada.getEntries();
            case 5:
                return Australia.getEntries();
            case 6:
                createUriActionFromUrlString$lambda$0 = BrazeDeeplinkHandler.createUriActionFromUrlString$lambda$0();
                return createUriActionFromUrlString$lambda$0;
            case 7:
                createUriActionFromUrlString$lambda$1 = BrazeDeeplinkHandler.createUriActionFromUrlString$lambda$1();
                return createUriActionFromUrlString$lambda$1;
            case 8:
                onCreate$lambda$1 = BrazeWebViewActivity.onCreate$lambda$1();
                return onCreate$lambda$1;
            case 9:
                onRenderProcessGone$lambda$1 = BrazeWebViewActivity$createWebViewClient$1.onRenderProcessGone$lambda$1();
                return onRenderProcessGone$lambda$1;
            case 10:
                markPageFinished$lambda$5$lambda$4 = BrazeWebViewClient.markPageFinished$lambda$5$lambda$4();
                return markPageFinished$lambda$5$lambda$4;
            case 11:
                onRenderProcessGone$lambda$13 = BrazeWebViewClient.onRenderProcessGone$lambda$13();
                return onRenderProcessGone$lambda$13;
            case 12:
                onPageFinished$lambda$2$lambda$1 = BrazeWebViewClient.onPageFinished$lambda$2$lambda$1();
                return onPageFinished$lambda$2$lambda$1;
            case 13:
                parseStringArrayFromJsonString$lambda$34 = UserJavascriptInterfaceBase.parseStringArrayFromJsonString$lambda$34();
                return parseStringArrayFromJsonString$lambda$34;
            case 14:
                a2 = WalletComponentFactory.a();
                return a2;
            case 15:
                intentArrayWithConfiguredBackStack$lambda$13 = UriAction.getIntentArrayWithConfiguredBackStack$lambda$13();
                return intentArrayWithConfiguredBackStack$lambda$13;
            case 16:
                openUriWithWebViewActivity$lambda$3 = UriAction.openUriWithWebViewActivity$lambda$3();
                return openUriWithWebViewActivity$lambda$3;
            case 17:
                openUriWithWebViewActivityFromPush$lambda$5 = UriAction.openUriWithWebViewActivityFromPush$lambda$5();
                return openUriWithWebViewActivityFromPush$lambda$5;
            case 18:
                intentArrayWithConfiguredBackStack$lambda$9 = UriAction.getIntentArrayWithConfiguredBackStack$lambda$9();
                return intentArrayWithConfiguredBackStack$lambda$9;
            case 19:
                return ArraysKt.o0(new Country[]{Country.UNITED_STATES_OF_AMERICA, Country.CANADA, Country.AUSTRALIA});
            case 20:
                execute$lambda$1 = BrazeActionParser.execute$lambda$1();
                return execute$lambda$1;
            case 21:
                onError$lambda$0 = BaseBrazeActionStep$Companion$runOnUser$1.onError$lambda$0();
                return onError$lambda$0;
            case 22:
                a10 = CardComponent.a();
                return a10;
            case 23:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                logButtonClick$lambda$1 = BannerJavascriptInterface.logButtonClick$lambda$1();
                return logButtonClick$lambda$1;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                logClick$lambda$2 = BannerJavascriptInterface.logClick$lambda$2();
                return logClick$lambda$2;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                requestPushPermission$lambda$5 = BannerJavascriptInterface.requestPushPermission$lambda$5();
                return requestPushPermission$lambda$5;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                INSTANCE_delegate$lambda$0 = FlowComponentFactory.INSTANCE_delegate$lambda$0();
                return INSTANCE_delegate$lambda$0;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                onOtherUrlAction$lambda$2 = DefaultBannerWebViewClientListener.onOtherUrlAction$lambda$2();
                return onOtherUrlAction$lambda$2;
            default:
                onCloseAction$lambda$0 = DefaultBannerWebViewClientListener.onCloseAction$lambda$0();
                return onCloseAction$lambda$0;
        }
    }
}
