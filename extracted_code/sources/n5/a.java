package N5;

import Hj.c;
import Oi.e;
import Oi.f;
import P.AbstractC0676u;
import P9.g;
import com.braze.models.cards.Card;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.models.inappmessage.InAppMessageControl;
import com.braze.models.inappmessage.InAppMessageHtmlBase;
import com.braze.models.inappmessage.InAppMessageImmersiveBase;
import com.braze.models.p;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import h0.P0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import q1.n;
import v9.o;
import wl.C5129B;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10559a;

    public /* synthetic */ a(int i10) {
        this.f10559a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String _set_isIndicatorHighlighted_$lambda$0;
        String _set_isDismissed_$lambda$1;
        String _set_isDismissed_$lambda$3;
        String isValidCard$lambda$13;
        String forJsonPut$lambda$9;
        String logImpression$lambda$4;
        String logImpression$lambda$5;
        String logImpression$lambda$3;
        String enableDarkTheme$lambda$6;
        String handleLogClick$lambda$11;
        String handleLogClick$lambda$12;
        String handleLogClick$lambda$10;
        String logImpression$lambda$0;
        String logImpression$lambda$2;
        String logImpression$lambda$32;
        String logImpression$lambda$1;
        String logButtonClick$lambda$1;
        String logButtonClick$lambda$2;
        String logButtonClick$lambda$3;
        String enableDarkTheme$lambda$5;
        String logButtonClick$lambda$22;
        switch (this.f10559a) {
            case 0:
                return com.braze.models.a.a();
            case 1:
                return com.braze.models.a.b();
            case 2:
                return p.c();
            case 3:
                _set_isIndicatorHighlighted_$lambda$0 = Card._set_isIndicatorHighlighted_$lambda$0();
                return _set_isIndicatorHighlighted_$lambda$0;
            case 4:
                _set_isDismissed_$lambda$1 = Card._set_isDismissed_$lambda$1();
                return _set_isDismissed_$lambda$1;
            case 5:
                _set_isDismissed_$lambda$3 = Card._set_isDismissed_$lambda$3();
                return _set_isDismissed_$lambda$3;
            case 6:
                isValidCard$lambda$13 = Card.isValidCard$lambda$13();
                return isValidCard$lambda$13;
            case 7:
                f[] values = f.values();
                Intrinsics.d(values, "values");
                return new C5129B("io.ktor.util.date.WeekDay", values);
            case 8:
                e[] values2 = e.values();
                Intrinsics.d(values2, "values");
                return new C5129B("io.ktor.util.date.Month", values2);
            case 9:
                P0 p02 = AbstractC0676u.f11962a;
                return null;
            case 10:
                return new n(0L);
            case 11:
                return new n(0L);
            case 12:
                o oVar = new o();
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                String b7 = c5235c.b(oVar, o.f56754c.serializer());
                c cVar = g.f12405a;
                byte[] bytes = b7.getBytes(kotlin.text.a.f50919a);
                Intrinsics.c(bytes, "getBytes(...)");
                return c.b(cVar, bytes);
            case 13:
                forJsonPut$lambda$9 = InAppMessageBase.forJsonPut$lambda$9();
                return forJsonPut$lambda$9;
            case 14:
                logImpression$lambda$4 = InAppMessageBase.logImpression$lambda$4();
                return logImpression$lambda$4;
            case 15:
                logImpression$lambda$5 = InAppMessageBase.logImpression$lambda$5();
                return logImpression$lambda$5;
            case 16:
                logImpression$lambda$3 = InAppMessageBase.logImpression$lambda$3();
                return logImpression$lambda$3;
            case 17:
                enableDarkTheme$lambda$6 = InAppMessageBase.enableDarkTheme$lambda$6();
                return enableDarkTheme$lambda$6;
            case 18:
                handleLogClick$lambda$11 = InAppMessageBase.handleLogClick$lambda$11();
                return handleLogClick$lambda$11;
            case 19:
                handleLogClick$lambda$12 = InAppMessageBase.handleLogClick$lambda$12();
                return handleLogClick$lambda$12;
            case 20:
                handleLogClick$lambda$10 = InAppMessageBase.handleLogClick$lambda$10();
                return handleLogClick$lambda$10;
            case 21:
                logImpression$lambda$0 = InAppMessageControl.logImpression$lambda$0();
                return logImpression$lambda$0;
            case 22:
                logImpression$lambda$2 = InAppMessageControl.logImpression$lambda$2();
                return logImpression$lambda$2;
            case 23:
                logImpression$lambda$32 = InAppMessageControl.logImpression$lambda$3();
                return logImpression$lambda$32;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                logImpression$lambda$1 = InAppMessageControl.logImpression$lambda$1();
                return logImpression$lambda$1;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                logButtonClick$lambda$1 = InAppMessageHtmlBase.logButtonClick$lambda$1();
                return logButtonClick$lambda$1;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                logButtonClick$lambda$2 = InAppMessageHtmlBase.logButtonClick$lambda$2();
                return logButtonClick$lambda$2;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                logButtonClick$lambda$3 = InAppMessageHtmlBase.logButtonClick$lambda$3();
                return logButtonClick$lambda$3;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                enableDarkTheme$lambda$5 = InAppMessageImmersiveBase.enableDarkTheme$lambda$5();
                return enableDarkTheme$lambda$5;
            default:
                logButtonClick$lambda$22 = InAppMessageImmersiveBase.logButtonClick$lambda$2();
                return logButtonClick$lambda$22;
        }
    }
}
