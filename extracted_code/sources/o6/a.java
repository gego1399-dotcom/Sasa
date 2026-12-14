package o6;

import Gl.A;
import Gl.z;
import Mi.f;
import com.braze.ui.banners.listeners.DefaultBannerWebViewClientListener;
import com.braze.ui.contentcards.BrazeContentCardUtils;
import com.braze.ui.contentcards.ContentCardsFragment;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.braze.ui.contentcards.managers.BrazeContentCardsManager;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import h0.P0;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import q0.AbstractC4625h;
import q0.C4621d;
import q9.C4651b;
import s0.AbstractC4762e;
import s0.AbstractC4764g;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53404a;

    public /* synthetic */ a(int i10) {
        this.f53404a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String onCustomEventAction$lambda$1;
        String uriActionForCard$lambda$2;
        String onPause$lambda$4;
        String contentCardsUpdate$lambda$11;
        String contentCardsUpdate$lambda$12;
        String networkUnavailable$lambda$16;
        String markOnScreenCardsAsRead$lambda$4;
        BrazeContentCardsManager instance_delegate$lambda$0;
        String requestDisplayInAppMessage$lambda$24;
        String requestDisplayInAppMessage$lambda$34;
        String requestDisplayInAppMessage$lambda$25;
        String requestDisplayInAppMessage$lambda$26;
        String requestDisplayInAppMessage$lambda$27;
        String requestDisplayInAppMessage$lambda$28;
        String requestDisplayInAppMessage$lambda$29;
        String requestDisplayInAppMessage$lambda$30;
        String requestDisplayInAppMessage$lambda$31;
        String unregisterInAppMessageManager$lambda$20;
        String requestDisplayInAppMessage$lambda$32;
        String displayInAppMessage$lambda$47;
        switch (this.f53404a) {
            case 0:
                onCustomEventAction$lambda$1 = DefaultBannerWebViewClientListener.onCustomEventAction$lambda$1();
                return onCustomEventAction$lambda$1;
            case 1:
                return new f();
            case 2:
                uriActionForCard$lambda$2 = BrazeContentCardUtils.getUriActionForCard$lambda$2();
                return uriActionForCard$lambda$2;
            case 3:
                onPause$lambda$4 = ContentCardsFragment.onPause$lambda$4();
                return onPause$lambda$4;
            case 4:
                contentCardsUpdate$lambda$11 = ContentCardsFragment.contentCardsUpdate$lambda$11();
                return contentCardsUpdate$lambda$11;
            case 5:
                contentCardsUpdate$lambda$12 = ContentCardsFragment.contentCardsUpdate$lambda$12();
                return contentCardsUpdate$lambda$12;
            case 6:
                networkUnavailable$lambda$16 = ContentCardsFragment.networkUnavailable$lambda$16();
                return networkUnavailable$lambda$16;
            case 7:
                return new C4621d(new LinkedHashMap());
            case 8:
                P0 p02 = AbstractC4625h.f54237a;
                return null;
            case 9:
                markOnScreenCardsAsRead$lambda$4 = ContentCardAdapter.markOnScreenCardsAsRead$lambda$4();
                return markOnScreenCardsAsRead$lambda$4;
            case 10:
                return new C4651b();
            case 11:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 12:
                instance_delegate$lambda$0 = BrazeContentCardsManager.instance_delegate$lambda$0();
                return instance_delegate$lambda$0;
            case 13:
                return Unit.INSTANCE;
            case 14:
                return Unit.INSTANCE;
            case 15:
                P0 p03 = AbstractC4762e.f54720a;
                return null;
            case 16:
                P0 p04 = AbstractC4764g.f54722a;
                return null;
            case 17:
                return new A(new z());
            case 18:
                requestDisplayInAppMessage$lambda$24 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$24();
                return requestDisplayInAppMessage$lambda$24;
            case 19:
                requestDisplayInAppMessage$lambda$34 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$34();
                return requestDisplayInAppMessage$lambda$34;
            case 20:
                requestDisplayInAppMessage$lambda$25 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$25();
                return requestDisplayInAppMessage$lambda$25;
            case 21:
                requestDisplayInAppMessage$lambda$26 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$26();
                return requestDisplayInAppMessage$lambda$26;
            case 22:
                requestDisplayInAppMessage$lambda$27 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$27();
                return requestDisplayInAppMessage$lambda$27;
            case 23:
                requestDisplayInAppMessage$lambda$28 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$28();
                return requestDisplayInAppMessage$lambda$28;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                requestDisplayInAppMessage$lambda$29 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$29();
                return requestDisplayInAppMessage$lambda$29;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                requestDisplayInAppMessage$lambda$30 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$30();
                return requestDisplayInAppMessage$lambda$30;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                requestDisplayInAppMessage$lambda$31 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$31();
                return requestDisplayInAppMessage$lambda$31;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                unregisterInAppMessageManager$lambda$20 = BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$20();
                return unregisterInAppMessageManager$lambda$20;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                requestDisplayInAppMessage$lambda$32 = BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$32();
                return requestDisplayInAppMessage$lambda$32;
            default:
                displayInAppMessage$lambda$47 = BrazeInAppMessageManager.displayInAppMessage$lambda$47();
                return displayInAppMessage$lambda$47;
        }
    }
}
