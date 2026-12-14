package cg;

import Oh.b;
import android.app.Application;
import android.content.Context;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import com.incognia.CardInfo;
import com.incognia.EventAddress;
import com.incognia.EventLocation;
import com.incognia.EventProperties;
import com.incognia.Incognia;
import com.incognia.IncogniaOptions;
import com.incognia.PaymentAddress;
import com.incognia.PaymentCoupon;
import com.incognia.PaymentMethod;
import com.incognia.PaymentValue;
import com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.CopyAndPayFragment;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentContainer;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcg/a;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "incognia_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: cg.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1603a implements b, d {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f23733a;

    /* renamed from: b, reason: collision with root package name */
    public Application f23734b;

    public static CardInfo a(Map map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get("bin");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalArgumentException("CardInfo bin is required");
        }
        Object obj2 = map.get("lastFourDigits");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            throw new IllegalArgumentException("CardInfo lastFourDigits is required");
        }
        Object obj3 = map.get("expiryYear");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("expiryMonth");
        return new CardInfo(str, str2, str3, obj4 instanceof String ? (String) obj4 : null);
    }

    public static EventAddress b(Map map) {
        Locale locale;
        Locale locale2;
        if (map == null) {
            return null;
        }
        Object obj = map.get("countryCode");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("countryName");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("state");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("city");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = map.get("neighborhood");
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        Object obj6 = map.get("number");
        String str6 = obj6 instanceof String ? (String) obj6 : null;
        Object obj7 = map.get("street");
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        Object obj8 = map.get("postalCode");
        String str8 = obj8 instanceof String ? (String) obj8 : null;
        Object obj9 = map.get("addressLine");
        String str9 = obj9 instanceof String ? (String) obj9 : null;
        Object obj10 = map.get(Param.LATITUDE);
        Number number = obj10 instanceof Number ? (Number) obj10 : null;
        Double valueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
        Object obj11 = map.get(Param.LONGITUDE);
        Number number2 = obj11 instanceof Number ? (Number) obj11 : null;
        Double valueOf2 = number2 != null ? Double.valueOf(number2.doubleValue()) : null;
        Object obj12 = map.get("locale");
        String str10 = obj12 instanceof String ? (String) obj12 : null;
        if (str10 != null) {
            try {
                List Q12 = StringsKt.Q1(str10, new String[]{"-"}, -1, 2);
                locale = null;
                try {
                    if (Q12.size() == 1) {
                        locale2 = new Locale((String) Q12.get(0));
                    } else {
                        if (Q12.size() != 2 && (Q12.size() != 3 || !p.m1((String) Q12.get(2), "#", false))) {
                            locale2 = new Locale((String) Q12.get(0), (String) Q12.get(1), (String) Q12.get(2));
                        }
                        locale2 = new Locale((String) Q12.get(0), (String) Q12.get(1));
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            if (locale2 == null && (str7 != null || str9 != null)) {
                locale2 = Locale.getDefault();
            }
            return new EventAddress.Builder().locale(locale2).countryCode(str).countryName(str2).state(str3).city(str4).neighborhood(str5).number(str6).street(str7).postalCode(str8).addressLine(str9).latitude(valueOf).longitude(valueOf2).build();
        }
        locale = null;
        locale2 = locale;
        if (locale2 == null) {
            locale2 = Locale.getDefault();
        }
        return new EventAddress.Builder().locale(locale2).countryCode(str).countryName(str2).state(str3).city(str4).neighborhood(str5).number(str6).street(str7).postalCode(str8).addressLine(str9).latitude(valueOf).longitude(valueOf2).build();
    }

    public static EventLocation c(Map map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get(Param.LATITUDE);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Number");
        double doubleValue = ((Number) obj).doubleValue();
        Object obj2 = map.get(Param.LONGITUDE);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Number");
        double doubleValue2 = ((Number) obj2).doubleValue();
        Object obj3 = map.get("timestamp");
        Number number = obj3 instanceof Number ? (Number) obj3 : null;
        return new EventLocation(doubleValue, doubleValue2, number != null ? Long.valueOf(number.longValue()) : null);
    }

    public static EventProperties d(Map map) {
        if (map == null) {
            return null;
        }
        EventProperties eventProperties = new EventProperties();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                eventProperties.set(str, (String) value);
            } else if (value instanceof Integer) {
                eventProperties.set(str, ((Number) value).intValue());
            } else if (value instanceof Double) {
                eventProperties.set(str, ((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                eventProperties.set(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Long) {
                eventProperties.set(str, ((Number) value).longValue());
            }
        }
        return eventProperties;
    }

    public static PaymentAddress e(Map map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get("type");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalArgumentException("PaymentAddress type is required");
        }
        Object obj2 = map.get("address");
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        EventAddress b7 = b((Map) obj2);
        if (b7 != null) {
            return new PaymentAddress(str, b7);
        }
        throw new IllegalArgumentException("PaymentAddress address is required");
    }

    public static PaymentCoupon f(Map map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get("type");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalArgumentException("PaymentCoupon type is required");
        }
        Object obj2 = map.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Double d7 = obj2 instanceof Double ? (Double) obj2 : null;
        Object obj3 = map.get("maxDiscount");
        Double d8 = obj3 instanceof Double ? (Double) obj3 : null;
        Object obj4 = map.get(User.JsonKeys.ID);
        String str2 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = map.get("name");
        return new PaymentCoupon(str, d7, d8, str2, obj5 instanceof String ? (String) obj5 : null);
    }

    public static PaymentMethod g(Map map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get("type");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalArgumentException("PaymentMethod type is required");
        }
        Object obj2 = map.get("identifier");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get(CopyAndPayFragment.BRAND_KEY);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("creditCardInfo");
        CardInfo a2 = a(obj4 instanceof Map ? (Map) obj4 : null);
        Object obj5 = map.get("debitCardInfo");
        return new PaymentMethod(str, str2, str3, a2, a(obj5 instanceof Map ? (Map) obj5 : null));
    }

    public static PaymentValue h(Map map) {
        if (map == null) {
            return null;
        }
        Object obj = map.get("amount");
        Number number = obj instanceof Number ? (Number) obj : null;
        if (number == null) {
            throw new IllegalArgumentException("PaymentValue amount is required");
        }
        double doubleValue = number.doubleValue();
        Object obj2 = map.get("currency");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            throw new IllegalArgumentException("PaymentValue currency is required");
        }
        Object obj3 = map.get("installments");
        Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
        Object obj4 = map.get("discountAmount");
        Number number2 = obj4 instanceof Number ? (Number) obj4 : null;
        return new PaymentValue(doubleValue, str, num, number2 != null ? Double.valueOf(number2.doubleValue()) : null);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "incognia_flutter");
        this.f23733a = methodChannel;
        methodChannel.b(this);
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.b(context, "null cannot be cast to non-null type android.app.Application");
        this.f23734b = (Application) context;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f23733a;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        Intrinsics.d(call, "call");
        String str = call.f47337a;
        if (str != null) {
            switch (str.hashCode()) {
                case -1388485645:
                    if (str.equals("reportBusinessUnitId")) {
                        String str2 = (String) call.a("businessUnitId");
                        if (str2 == null || str2.length() == 0) {
                            ((io.flutter.plugin.common.a) result).error("Error", "Invalid businessUnitId received: businessUnitId won't be reported.", null);
                            return;
                        } else {
                            Incognia.reportBusinessUnitId(str2);
                            ((io.flutter.plugin.common.a) result).success("Incognia Android: reportBusinessUnitId called successfully");
                            return;
                        }
                    }
                    break;
                case -1285240566:
                    if (str.equals("setLocationEnabled")) {
                        Boolean bool = (Boolean) call.a("enabled");
                        if (bool == null) {
                            ((io.flutter.plugin.common.a) result).error("Error", "Enabled parameter is required", null);
                            return;
                        } else {
                            Incognia.setLocationEnabled(bool.booleanValue());
                            ((io.flutter.plugin.common.a) result).success("Incognia Android: setLocationEnabled called successfully");
                            return;
                        }
                    }
                    break;
                case -1045066832:
                    if (str.equals("refreshLocation")) {
                        ((io.flutter.plugin.common.a) result).success(null);
                        return;
                    }
                    break;
                case -346965028:
                    if (str.equals("sendPaymentEvent")) {
                        try {
                            String str3 = (String) call.a("accountId");
                            if (str3 == null) {
                                ((io.flutter.plugin.common.a) result).error("Error", "Account ID is required", null);
                                return;
                            }
                            String str4 = (String) call.a("externalId");
                            String str5 = (String) call.a("storeId");
                            String str6 = (String) call.a("tag");
                            String str7 = (String) call.a("status");
                            PaymentValue h6 = h((Map) call.a("paymentValue"));
                            PaymentCoupon f6 = f((Map) call.a("paymentCoupon"));
                            List list = (List) call.a(PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS);
                            if (list != null) {
                                List list2 = list;
                                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                                ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    PaymentMethod g8 = g((Map) it.next());
                                    if (g8 == null) {
                                        ((io.flutter.plugin.common.a) result).error("Error", "PaymentMethod conversion failed", null);
                                        return;
                                    }
                                    arrayList3.add(g8);
                                }
                                arrayList = arrayList3;
                            } else {
                                arrayList = null;
                            }
                            EventLocation c2 = c((Map) call.a(Param.LOCATION));
                            List list3 = (List) call.a("addresses");
                            if (list3 != null) {
                                List list4 = list3;
                                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10);
                                ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault);
                                Iterator it2 = list4.iterator();
                                while (it2.hasNext()) {
                                    PaymentAddress e10 = e((Map) it2.next());
                                    if (e10 == null) {
                                        ((io.flutter.plugin.common.a) result).error("Error", "PaymentAddress conversion failed", null);
                                        return;
                                    }
                                    arrayList4.add(e10);
                                }
                                arrayList2 = arrayList4;
                            } else {
                                arrayList2 = null;
                            }
                            Incognia.sendPaymentEvent(str3, str4, c2, arrayList2, h6, f6, arrayList, str5, str6, d((Map) call.a("properties")), str7);
                            ((io.flutter.plugin.common.a) result).success("Incognia Android: sendPaymentEvent called successfully");
                            return;
                        } catch (Throwable th2) {
                            ((io.flutter.plugin.common.a) result).error("Error", "Failed to sendPaymentEvent: " + th2.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case -287642138:
                    if (str.equals("setAccountId")) {
                        String str8 = (String) call.a("accountId");
                        if (str8 == null || str8.length() == 0) {
                            ((io.flutter.plugin.common.a) result).error("Error", "Account ID is required", null);
                            return;
                        } else {
                            Incognia.setAccountId(str8);
                            ((io.flutter.plugin.common.a) result).success("Incognia Android: setAccountId called successfully");
                            return;
                        }
                    }
                    break;
                case -271857407:
                    if (str.equals("sendCustomEvent")) {
                        try {
                            Incognia.sendCustomEvent((String) call.a("accountId"), (String) call.a("externalId"), b((Map) call.a("address")), (String) call.a("tag"), d((Map) call.a("properties")), (String) call.a("status"));
                            ((io.flutter.plugin.common.a) result).success("Incognia Android: sendCustomEvent called successfully");
                            return;
                        } catch (Throwable th3) {
                            ((io.flutter.plugin.common.a) result).error("Error", "Failed to sendCustomEvent: " + th3.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 355970649:
                    if (str.equals("sendLoginEvent")) {
                        try {
                            String str9 = (String) call.a("accountId");
                            if (str9 == null) {
                                ((io.flutter.plugin.common.a) result).error("Error", "Account ID is required", null);
                            } else {
                                Incognia.sendLoginEvent(str9, (String) call.a("externalId"), c((Map) call.a(Param.LOCATION)), (String) call.a("status"), (String) call.a("tag"), d((Map) call.a("properties")));
                                ((io.flutter.plugin.common.a) result).success("Incognia Android: sendLoginEvent called successfully");
                            }
                            return;
                        } catch (Throwable th4) {
                            ((io.flutter.plugin.common.a) result).error("Error", "Failed to sendLoginEvent: " + th4.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1057614939:
                    if (str.equals("clearAccountId")) {
                        Incognia.clearAccountId();
                        ((io.flutter.plugin.common.a) result).success("Incognia Android: clearAccountId called successfully");
                        return;
                    }
                    break;
                case 1265159319:
                    if (str.equals("sendOnboardingEvent")) {
                        try {
                            Incognia.sendOnboardingEvent((String) call.a("accountId"), (String) call.a("externalId"), b((Map) call.a("address")), (String) call.a("tag"), d((Map) call.a("properties")), (String) call.a("status"));
                            ((io.flutter.plugin.common.a) result).success("Incognia Android: sendOnboardingEvent called successfully");
                            return;
                        } catch (Throwable th5) {
                            ((io.flutter.plugin.common.a) result).error("Error", "Failed to sendOnboardingEvent: " + th5.getMessage(), null);
                            return;
                        }
                    }
                    break;
                case 1769872270:
                    if (str.equals("initSdkWithOptions")) {
                        Object a2 = call.a("androidOptions");
                        Map map = a2 instanceof Map ? (Map) a2 : null;
                        if (map == null) {
                            ((io.flutter.plugin.common.a) result).error("Error", "Failed to initSdkWithOptions", null);
                            return;
                        }
                        String str10 = (String) map.get("appId");
                        if (str10 == null) {
                            ((io.flutter.plugin.common.a) result).error("Error", "Failed to initSdkWithOptions: App ID is required", null);
                            return;
                        }
                        Object obj = map.get("logEnabled");
                        Boolean bool2 = obj instanceof Boolean ? (Boolean) obj : null;
                        boolean booleanValue = bool2 != null ? bool2.booleanValue() : false;
                        Object obj2 = map.get("locationEnabled");
                        Boolean bool3 = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                        boolean booleanValue2 = bool3 != null ? bool3.booleanValue() : true;
                        Object obj3 = map.get("installedAppsCollectionEnabled");
                        Boolean bool4 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                        IncogniaOptions incogniaOptions = new IncogniaOptions(str10, booleanValue, booleanValue2, false, bool4 != null ? bool4.booleanValue() : false, 8, null);
                        Application application = this.f23734b;
                        if (application == null) {
                            Intrinsics.k("application");
                            throw null;
                        }
                        Incognia.init(application, incogniaOptions);
                        ((io.flutter.plugin.common.a) result).success("Incognia Android: initSdkWithOptions called successfully");
                        return;
                    }
                    break;
                case 1823077495:
                    if (str.equals("generateRequestTokenWithStatus")) {
                        Incognia.generateRequestTokenWithStatus$default(null, new A5.a((io.flutter.plugin.common.a) result, this), 1, null);
                        return;
                    }
                    break;
                case 1948321034:
                    if (str.equals("initSdk")) {
                        Application application2 = this.f23734b;
                        if (application2 == null) {
                            Intrinsics.k("application");
                            throw null;
                        }
                        Incognia.init$default(application2, null, 2, null);
                        ((io.flutter.plugin.common.a) result).success("Incognia Android: initSdk called successfully");
                        return;
                    }
                    break;
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }
}
