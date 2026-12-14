package M5;

import com.braze.managers.k0;
import com.braze.managers.l0;
import com.braze.managers.v0;
import com.braze.managers.y0;
import com.braze.models.inappmessage.InAppMessageHtmlBase;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.push.BrazeFirebaseMessagingService;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class m implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10179b;

    public /* synthetic */ m(String str, int i10) {
        this.f10178a = i10;
        this.f10179b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String logButtonClick$lambda$0;
        String addProperty$lambda$0;
        String invokeFallbackFirebaseService$lambda$10;
        String invokeFallbackFirebaseService$lambda$11;
        String invokeFallbackFirebaseService$lambda$13;
        String invokeFallbackFirebaseService$lambda$14;
        String handleBrazeRemoteMessage$lambda$4;
        String invokeFallbackFirebaseService$lambda$9;
        switch (this.f10178a) {
            case 0:
                return com.braze.managers.j.e(this.f10179b);
            case 1:
                return com.braze.managers.j.g(this.f10179b);
            case 2:
                return com.braze.managers.j.h(this.f10179b);
            case 3:
                return k0.e(this.f10179b);
            case 4:
                return k0.b(this.f10179b);
            case 5:
                return l0.a((Object) this.f10179b);
            case 6:
                return l0.d(this.f10179b);
            case 7:
                return com.braze.managers.n.b(this.f10179b);
            case 8:
                return com.braze.managers.n.c(this.f10179b);
            case 9:
                return com.braze.managers.n.d(this.f10179b);
            case 10:
                return com.braze.managers.r.b(this.f10179b);
            case 11:
                return v0.b(this.f10179b);
            case 12:
                return com.braze.managers.w.b(this.f10179b);
            case 13:
                return com.braze.managers.w.d(this.f10179b);
            case 14:
                return y0.b(this.f10179b);
            case 15:
                logButtonClick$lambda$0 = InAppMessageHtmlBase.logButtonClick$lambda$0(this.f10179b);
                return logButtonClick$lambda$0;
            case 16:
                return com.braze.models.inappmessage.b.a(this.f10179b);
            case 17:
                addProperty$lambda$0 = BrazeProperties.addProperty$lambda$0(this.f10179b);
                return addProperty$lambda$0;
            case 18:
                return com.braze.models.outgoing.event.a.j(this.f10179b);
            case 19:
                return com.braze.models.outgoing.event.a.d(this.f10179b);
            case 20:
                return com.braze.models.outgoing.event.a.f(this.f10179b);
            case 21:
                return com.braze.models.outgoing.event.a.h(this.f10179b);
            case 22:
                return com.braze.models.outgoing.event.a.l(this.f10179b);
            case 23:
                return com.braze.models.outgoing.event.a.b(this.f10179b);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                invokeFallbackFirebaseService$lambda$10 = BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$10(this.f10179b);
                return invokeFallbackFirebaseService$lambda$10;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                invokeFallbackFirebaseService$lambda$11 = BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$11(this.f10179b);
                return invokeFallbackFirebaseService$lambda$11;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                invokeFallbackFirebaseService$lambda$13 = BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$13(this.f10179b);
                return invokeFallbackFirebaseService$lambda$13;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                invokeFallbackFirebaseService$lambda$14 = BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$14(this.f10179b);
                return invokeFallbackFirebaseService$lambda$14;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                handleBrazeRemoteMessage$lambda$4 = BrazeFirebaseMessagingService.Companion.handleBrazeRemoteMessage$lambda$4(this.f10179b);
                return handleBrazeRemoteMessage$lambda$4;
            default:
                invokeFallbackFirebaseService$lambda$9 = BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$9(this.f10179b);
                return invokeFallbackFirebaseService$lambda$9;
        }
    }
}
