package t8;

import G8.g;
import G8.p;
import G8.u;
import G8.v;
import android.content.Context;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.localisation.Locale;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.Phone;
import com.talabat.R;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import l8.EnumC4145a;
import l8.f;
import mi.K0;
import q1.t;
import s8.AbstractC4791b;
import t6.e;

/* renamed from: t8.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4864c {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f55144a;

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f55145b;

    static {
        PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
        f55144a = y.q(new Pair(companion.getCard(), Integer.valueOf(R.drawable.cko_ic_card)), new Pair(companion.getGooglePay(), Integer.valueOf(R.drawable.cko_ic_google_pay)), new Pair(AbstractC4791b.f54845a, Integer.valueOf(R.drawable.cko_ic_tabby)), new Pair(AbstractC4791b.f54846b, 2131230904), new Pair(AbstractC4791b.f54847c, Integer.valueOf(R.drawable.cko_ic_stcpay)), new Pair(AbstractC4791b.f54848d, Integer.valueOf(R.drawable.cko_ic_klarna)));
        f55145b = LazyKt.lazy(new e(13));
    }

    public static final v a(p pVar, Jf.b forwardingEmailsDisabledGuard, String str, Phone phone, boolean z5) {
        List list;
        List list2;
        Phone phone2;
        String str2;
        Intrinsics.d(forwardingEmailsDisabledGuard, "forwardingEmailsDisabledGuard");
        g gVar = pVar != null ? pVar.f5639e : null;
        v vVar = pVar != null ? pVar.f5638d : null;
        if (vVar == null || (list = vVar.f5669c) == null) {
            list = gVar != null ? gVar.f5604c : null;
        }
        if (vVar == null || (list2 = vVar.f5670d) == null) {
            list2 = gVar != null ? gVar.f5605d : null;
        }
        boolean z6 = forwardingEmailsDisabledGuard.f8489a;
        if (z6) {
            str = null;
        }
        if (z6) {
            phone = null;
        }
        u uVar = vVar != null ? vVar.f5667a : null;
        if (z5) {
            if (uVar != null && (str2 = uVar.f5665a) != null) {
                str = str2;
            }
            if (uVar != null && (phone2 = uVar.f5666b) != null) {
                phone = phone2;
            }
            if (str != null || phone != null) {
                uVar = new u(str, phone);
            }
            uVar = null;
        } else if (uVar == null) {
            if (str != null || phone != null) {
                uVar = new u(str, phone);
            }
            uVar = null;
        }
        if (vVar == null) {
            vVar = new v(null, Boolean.TRUE, null, null);
        }
        return new v(uVar, vVar.f5668b, list, list2);
    }

    public static final t b(Locale locale) {
        Intrinsics.d(locale, "<this>");
        return Intrinsics.areEqual(locale, Locale.Ar.INSTANCE) ? t.f54260b : t.f54259a;
    }

    public static final String c(EnumC4145a enumC4145a, Context context, Map map) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Intrinsics.d(context, "context");
        switch (enumC4145a.ordinal()) {
            case 0:
                if (map != null && (str = (String) map.get(ComponentTranslationKey.PaymentDeclinedNotEnoughFunds)) != null) {
                    return str;
                }
                String string = context.getString(R.string.cko_payment_declined_not_enough_funds);
                Intrinsics.c(string, "getString(...)");
                return string;
            case 1:
                if (map != null && (str2 = (String) map.get(ComponentTranslationKey.PaymentDeclinedInvalidPaymentSessionData)) != null) {
                    return str2;
                }
                String string2 = context.getString(R.string.cko_payment_declined_invalid_payment_session_data);
                Intrinsics.c(string2, "getString(...)");
                return string2;
            case 2:
                if (map != null && (str3 = (String) map.get(ComponentTranslationKey.PaymentDeclinedInvalidCustomerData)) != null) {
                    return str3;
                }
                String string3 = context.getString(R.string.cko_payment_declined_invalid_customer_data);
                Intrinsics.c(string3, "getString(...)");
                return string3;
            case 3:
                if (map != null && (str4 = (String) map.get(ComponentTranslationKey.PaymentDeclinedTryAgain)) != null) {
                    return str4;
                }
                String string4 = context.getString(R.string.cko_payment_declined_try_again);
                Intrinsics.c(string4, "getString(...)");
                return string4;
            case 4:
                if (map != null && (str5 = (String) map.get(ComponentTranslationKey.PaymentDeclinedMerchantMisconfiguration)) != null) {
                    return str5;
                }
                String string5 = context.getString(R.string.cko_payment_declined_merchant_misconfiguration);
                Intrinsics.c(string5, "getString(...)");
                return string5;
            case 5:
                if (map != null && (str6 = (String) map.get(ComponentTranslationKey.PaymentDeclinedTryAgain)) != null) {
                    return str6;
                }
                String string6 = context.getString(R.string.cko_payment_declined_try_again);
                Intrinsics.c(string6, "getString(...)");
                return string6;
            case 6:
                if (map != null && (str7 = (String) map.get(ComponentTranslationKey.PaymentDeclinedCancelled)) != null) {
                    return str7;
                }
                String string7 = context.getString(R.string.cko_payment_declined_payment_cancelled);
                Intrinsics.c(string7, "getString(...)");
                return string7;
            case 7:
            case 8:
                if (map != null && (str8 = (String) map.get(ComponentTranslationKey.PaymentDeclinedExpired)) != null) {
                    return str8;
                }
                String string8 = context.getString(R.string.cko_payment_declined_payment_expired);
                Intrinsics.c(string8, "getString(...)");
                return string8;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String d(f fVar) {
        List list = fVar.f51353e;
        if (list != null) {
            List list2 = !list.isEmpty() ? list : null;
            if (list2 != null) {
                return CollectionsKt.T(list2, "\n", null, null, new K0(14), 30);
            }
        }
        return null;
    }

    public static final void e(String str, CheckoutErrorCode code, String str2, String mobileSessionId, String paymentSessionId) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(code, "code");
        Intrinsics.d(mobileSessionId, "mobileSessionId");
        Intrinsics.d(paymentSessionId, "paymentSessionId");
        if (StringsKt.G1(str)) {
            throw new CheckoutError.Integration(str2, code, new CheckoutErrorDetails.Integration(mobileSessionId, paymentSessionId, null));
        }
    }
}
