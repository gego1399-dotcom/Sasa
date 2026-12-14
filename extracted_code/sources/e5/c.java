package E5;

import F.AbstractC0367z;
import Rj.InterfaceC0848d;
import com.braze.communication.dust.h;
import com.braze.communication.dust.i;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.configuration.RuntimeAppConfigurationProvider;
import com.braze.configuration.e;
import com.braze.coroutine.BrazeCoroutineScope;
import com.checkout.components.rememberme.model.RememberMeScreen$WebViewDialog;
import com.checkout.components.rememberme.model.RememberMeScreen$WebViewDialog$$serializer;
import com.checkout.components.rememberme.model.SaveCardScreen$WebViewDialog;
import com.checkout.components.rememberme.model.SaveCardScreen$WebViewDialog$$serializer;
import com.checkout.components.rememberme.model.g;
import com.checkout.components.rememberme.model.k;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import kotlinx.serialization.KSerializer;
import sl.f;
import wl.C5129B;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3960a;

    public /* synthetic */ c(int i10) {
        this.f3960a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String _get_ephemeralEventKeys_$lambda$0;
        String _get_defaultNotificationAccentColor_$lambda$13;
        String clearAllConfigurationValues$lambda$44;
        String cancelChildren$lambda$1;
        switch (this.f3960a) {
            case 0:
                return h.d();
            case 1:
                return h.b();
            case 2:
                return h.c();
            case 3:
                return h.e();
            case 4:
                return i.a();
            case 5:
                float f6 = AbstractC0367z.f4777a;
                return Boolean.TRUE;
            case 6:
                _get_ephemeralEventKeys_$lambda$0 = BrazeConfigurationProvider._get_ephemeralEventKeys_$lambda$0();
                return _get_ephemeralEventKeys_$lambda$0;
            case 7:
                _get_defaultNotificationAccentColor_$lambda$13 = BrazeConfigurationProvider._get_defaultNotificationAccentColor_$lambda$13();
                return _get_defaultNotificationAccentColor_$lambda$13;
            case 8:
                clearAllConfigurationValues$lambda$44 = RuntimeAppConfigurationProvider.clearAllConfigurationValues$lambda$44();
                return clearAllConfigurationValues$lambda$44;
            case 9:
                return e.b();
            case 10:
                return Unit.INSTANCE;
            case 11:
                return Unit.INSTANCE;
            case 12:
                x xVar = w.f50902a;
                return new f("com.checkout.components.rememberme.model.RememberMeScreen", xVar.b(com.checkout.components.rememberme.model.f.class), new InterfaceC0848d[]{xVar.b(com.checkout.components.rememberme.model.a.class), xVar.b(com.checkout.components.rememberme.model.b.class), xVar.b(com.checkout.components.rememberme.model.c.class), xVar.b(com.checkout.components.rememberme.model.d.class), xVar.b(RememberMeScreen$WebViewDialog.class)}, new KSerializer[]{new C5129B("com.checkout.components.rememberme.model.RememberMeScreen.Alternative", com.checkout.components.rememberme.model.a.INSTANCE, new Annotation[0]), new C5129B("com.checkout.components.rememberme.model.RememberMeScreen.Authentication", com.checkout.components.rememberme.model.b.INSTANCE, new Annotation[0]), new C5129B("com.checkout.components.rememberme.model.RememberMeScreen.GetToKnowUsDialog", com.checkout.components.rememberme.model.c.INSTANCE, new Annotation[0]), new C5129B("com.checkout.components.rememberme.model.RememberMeScreen.Wallet", com.checkout.components.rememberme.model.d.INSTANCE, new Annotation[0]), RememberMeScreen$WebViewDialog$$serializer.INSTANCE}, new Annotation[0]);
            case 13:
                return new C5129B("com.checkout.components.rememberme.model.RememberMeScreen.Alternative", com.checkout.components.rememberme.model.a.INSTANCE, new Annotation[0]);
            case 14:
                return new C5129B("com.checkout.components.rememberme.model.RememberMeScreen.Authentication", com.checkout.components.rememberme.model.b.INSTANCE, new Annotation[0]);
            case 15:
                return new C5129B("com.checkout.components.rememberme.model.RememberMeScreen.GetToKnowUsDialog", com.checkout.components.rememberme.model.c.INSTANCE, new Annotation[0]);
            case 16:
                return new C5129B("com.checkout.components.rememberme.model.RememberMeScreen.Wallet", com.checkout.components.rememberme.model.d.INSTANCE, new Annotation[0]);
            case 17:
                x xVar2 = w.f50902a;
                return new f("com.checkout.components.rememberme.model.SaveCardScreen", xVar2.b(k.class), new InterfaceC0848d[]{xVar2.b(g.class), xVar2.b(com.checkout.components.rememberme.model.h.class), xVar2.b(com.checkout.components.rememberme.model.i.class), xVar2.b(SaveCardScreen$WebViewDialog.class)}, new KSerializer[]{new C5129B("com.checkout.components.rememberme.model.SaveCardScreen.CountryPicker", g.INSTANCE, new Annotation[0]), new C5129B("com.checkout.components.rememberme.model.SaveCardScreen.GetToKnowUsDialog", com.checkout.components.rememberme.model.h.INSTANCE, new Annotation[0]), new C5129B("com.checkout.components.rememberme.model.SaveCardScreen.SaveCard", com.checkout.components.rememberme.model.i.INSTANCE, new Annotation[0]), SaveCardScreen$WebViewDialog$$serializer.INSTANCE}, new Annotation[0]);
            case 18:
                return new C5129B("com.checkout.components.rememberme.model.SaveCardScreen.CountryPicker", g.INSTANCE, new Annotation[0]);
            case 19:
                return new C5129B("com.checkout.components.rememberme.model.SaveCardScreen.GetToKnowUsDialog", com.checkout.components.rememberme.model.h.INSTANCE, new Annotation[0]);
            case 20:
                return new C5129B("com.checkout.components.rememberme.model.SaveCardScreen.SaveCard", com.checkout.components.rememberme.model.i.INSTANCE, new Annotation[0]);
            case 21:
                return new ArrayList();
            case 22:
                return new ArrayList();
            case 23:
                cancelChildren$lambda$1 = BrazeCoroutineScope.cancelChildren$lambda$1();
                return cancelChildren$lambda$1;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return com.braze.coroutine.f.b();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return CollectionsKt.listOf(Q9.a.f12796d, Q9.a.f12797e);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return com.braze.dispatch.c.a();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.dispatch.c.b();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.dispatch.e.a();
            default:
                return com.braze.dispatch.f.a();
        }
    }
}
