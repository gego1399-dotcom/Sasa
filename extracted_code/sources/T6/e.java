package t6;

import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper$createAnimationListener$1;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper$open$4$dismissInAppMessageCallback$1;
import com.braze.ui.inappmessage.InAppMessageBackEventHandler$1$inAppMessageBackAnimationCallback$1;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageHtmlFullViewFactory;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageHtmlViewFactory;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageModalViewFactory;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageSlideupViewFactory;
import com.braze.ui.inappmessage.listeners.DefaultInAppMessageViewLifecycleListener;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import h0.C;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import u2.AbstractC4902a;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55128a;

    public /* synthetic */ e(int i10) {
        this.f55128a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String close$lambda$5$lambda$4;
        String createButtonClickListeners$lambda$21$lambda$17;
        String open$lambda$0;
        String closeInAppMessageView$lambda$24;
        String allViewGroupChildrenAsNonAccessibilityImportant$lambda$0;
        String resetAllViewGroupChildrenToPreviousAccessibilityFlagOrAuto$lambda$1;
        String onAnimationEnd$lambda$0;
        String onBackInvoked$lambda$0;
        String onBackInvoked$lambda$02;
        String onBackProgressed$lambda$2;
        String onBackCancelled$lambda$3;
        String onBackStarted$lambda$1;
        int collectionSizeOrDefault;
        String createInAppMessageView$lambda$0;
        String createInAppMessageView$lambda$02;
        String createInAppMessageView$lambda$2$lambda$1;
        String createInAppMessageView$lambda$03;
        String onDismissed$lambda$6;
        String afterClosed$lambda$3;
        String onButtonClicked$lambda$5;
        String beforeClosed$lambda$2;
        String onClicked$lambda$4;
        String performClickAction$lambda$7;
        String performClickAction$lambda$8;
        String performClickAction$lambda$9;
        String afterOpened$lambda$1;
        String beforeOpened$lambda$0;
        switch (this.f55128a) {
            case 0:
                close$lambda$5$lambda$4 = DefaultInAppMessageViewWrapper.close$lambda$5$lambda$4();
                return close$lambda$5$lambda$4;
            case 1:
                createButtonClickListeners$lambda$21$lambda$17 = DefaultInAppMessageViewWrapper.createButtonClickListeners$lambda$21$lambda$17();
                return createButtonClickListeners$lambda$21$lambda$17;
            case 2:
                open$lambda$0 = DefaultInAppMessageViewWrapper.open$lambda$0();
                return open$lambda$0;
            case 3:
                closeInAppMessageView$lambda$24 = DefaultInAppMessageViewWrapper.closeInAppMessageView$lambda$24();
                return closeInAppMessageView$lambda$24;
            case 4:
                allViewGroupChildrenAsNonAccessibilityImportant$lambda$0 = DefaultInAppMessageViewWrapper.Companion.setAllViewGroupChildrenAsNonAccessibilityImportant$lambda$0();
                return allViewGroupChildrenAsNonAccessibilityImportant$lambda$0;
            case 5:
                resetAllViewGroupChildrenToPreviousAccessibilityFlagOrAuto$lambda$1 = DefaultInAppMessageViewWrapper.Companion.resetAllViewGroupChildrenToPreviousAccessibilityFlagOrAuto$lambda$1();
                return resetAllViewGroupChildrenToPreviousAccessibilityFlagOrAuto$lambda$1;
            case 6:
                onAnimationEnd$lambda$0 = DefaultInAppMessageViewWrapper$createAnimationListener$1.onAnimationEnd$lambda$0();
                return onAnimationEnd$lambda$0;
            case 7:
                onBackInvoked$lambda$0 = DefaultInAppMessageViewWrapper$open$4$dismissInAppMessageCallback$1.onBackInvoked$lambda$0();
                return onBackInvoked$lambda$0;
            case 8:
                onBackInvoked$lambda$02 = InAppMessageBackEventHandler$1$inAppMessageBackAnimationCallback$1.onBackInvoked$lambda$0();
                return onBackInvoked$lambda$02;
            case 9:
                onBackProgressed$lambda$2 = InAppMessageBackEventHandler$1$inAppMessageBackAnimationCallback$1.onBackProgressed$lambda$2();
                return onBackProgressed$lambda$2;
            case 10:
                onBackCancelled$lambda$3 = InAppMessageBackEventHandler$1$inAppMessageBackAnimationCallback$1.onBackCancelled$lambda$3();
                return onBackCancelled$lambda$3;
            case 11:
                onBackStarted$lambda$1 = InAppMessageBackEventHandler$1$inAppMessageBackAnimationCallback$1.onBackStarted$lambda$1();
                return onBackStarted$lambda$1;
            case 12:
                return Unit.INSTANCE;
            case 13:
                List<PaymentMethodName> entries = PaymentMethodName.INSTANCE.getEntries();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10);
                int l10 = z.l(collectionSizeOrDefault);
                if (l10 < 16) {
                    l10 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
                for (Object obj : entries) {
                    linkedHashMap.put(((PaymentMethodName) obj).getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), obj);
                }
                return linkedHashMap;
            case 14:
                C c2 = AbstractC4902a.f55379a;
                return null;
            case 15:
                createInAppMessageView$lambda$0 = DefaultInAppMessageHtmlFullViewFactory.createInAppMessageView$lambda$0();
                return createInAppMessageView$lambda$0;
            case 16:
                createInAppMessageView$lambda$02 = DefaultInAppMessageHtmlViewFactory.createInAppMessageView$lambda$0();
                return createInAppMessageView$lambda$02;
            case 17:
                createInAppMessageView$lambda$2$lambda$1 = DefaultInAppMessageModalViewFactory.createInAppMessageView$lambda$2$lambda$1();
                return createInAppMessageView$lambda$2$lambda$1;
            case 18:
                createInAppMessageView$lambda$03 = DefaultInAppMessageSlideupViewFactory.createInAppMessageView$lambda$0();
                return createInAppMessageView$lambda$03;
            case 19:
                return Am.d.c("io.ktor.client.plugins.SaveBody");
            case 20:
                onDismissed$lambda$6 = DefaultInAppMessageViewLifecycleListener.onDismissed$lambda$6();
                return onDismissed$lambda$6;
            case 21:
                afterClosed$lambda$3 = DefaultInAppMessageViewLifecycleListener.afterClosed$lambda$3();
                return afterClosed$lambda$3;
            case 22:
                onButtonClicked$lambda$5 = DefaultInAppMessageViewLifecycleListener.onButtonClicked$lambda$5();
                return onButtonClicked$lambda$5;
            case 23:
                beforeClosed$lambda$2 = DefaultInAppMessageViewLifecycleListener.beforeClosed$lambda$2();
                return beforeClosed$lambda$2;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                onClicked$lambda$4 = DefaultInAppMessageViewLifecycleListener.onClicked$lambda$4();
                return onClicked$lambda$4;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                performClickAction$lambda$7 = DefaultInAppMessageViewLifecycleListener.performClickAction$lambda$7();
                return performClickAction$lambda$7;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                performClickAction$lambda$8 = DefaultInAppMessageViewLifecycleListener.performClickAction$lambda$8();
                return performClickAction$lambda$8;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                performClickAction$lambda$9 = DefaultInAppMessageViewLifecycleListener.performClickAction$lambda$9();
                return performClickAction$lambda$9;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                afterOpened$lambda$1 = DefaultInAppMessageViewLifecycleListener.afterOpened$lambda$1();
                return afterOpened$lambda$1;
            default:
                beforeOpened$lambda$0 = DefaultInAppMessageViewLifecycleListener.beforeOpened$lambda$0();
                return beforeOpened$lambda$0;
        }
    }
}
