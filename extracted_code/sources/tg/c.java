package Tg;

import B.Z0;
import Rh.p;
import Sh.f;
import a.AbstractC1046a;
import android.app.Activity;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.android.gms.wallet.PaymentsClient;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.sentry.SentryBaseEvent;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import uc.AbstractC4918a;

/* loaded from: classes.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    public final ActivityPluginBinding f15822a;

    /* renamed from: b, reason: collision with root package name */
    public final MethodChannel f15823b;

    /* renamed from: c, reason: collision with root package name */
    public final Ug.a f15824c;

    public c(FlutterPlugin$FlutterPluginBinding flutterBinding, ActivityPluginBinding activityBinding) {
        Intrinsics.d(flutterBinding, "flutterBinding");
        Intrinsics.d(activityBinding, "activityBinding");
        f fVar = flutterBinding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        Activity activity = activityBinding.getActivity();
        Intrinsics.c(activity, "getActivity(...)");
        this.f15822a = activityBinding;
        MethodChannel methodChannel = new MethodChannel(fVar, "plugins.talabat.com/google_pay");
        this.f15823b = methodChannel;
        Ug.a aVar = new Ug.a(activity);
        this.f15824c = aVar;
        methodChannel.b(this);
        activityBinding.d(aVar);
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        String str = call.f47337a;
        boolean areEqual = Intrinsics.areEqual(str, "userCanPay");
        Ug.a aVar = this.f15824c;
        if (areEqual) {
            Object a2 = call.a(SentryBaseEvent.JsonKeys.ENVIRONMENT);
            Intrinsics.checkNotNull(a2);
            String environment = (String) a2;
            aVar.getClass();
            Intrinsics.d(environment, "environment");
            int m = im.c.m(environment);
            Activity activity = aVar.f16232a;
            Z0 z02 = new Z0(5);
            z02.f(m);
            Task c2 = uc.d.a(activity, z02.d()).c(IsReadyToPayRequest.f(new JSONObject(y.q(new Pair(SentryBaseEvent.JsonKeys.ENVIRONMENT, Integer.valueOf(im.c.m(environment))), new Pair("apiVersion", 2), new Pair("apiVersionMinor", 0), new Pair("allowedPaymentMethods", o.h(y.q(new Pair("type", "CARD"), new Pair("parameters", y.q(new Pair("allowedCardNetworks", a.b()), new Pair("allowedAuthMethods", a.a())))))), new Pair("shippingAddressRequired", Boolean.FALSE))).toString()));
            Intrinsics.c(c2, "isReadyToPay(...)");
            c2.c(new p((io.flutter.plugin.common.a) result, 1));
            return;
        }
        if (!Intrinsics.areEqual(str, "showPaymentSelector")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        Object a10 = call.a("config");
        Intrinsics.checkNotNull(a10);
        Map config = (Map) a10;
        Object a11 = call.a(SentryBaseEvent.JsonKeys.ENVIRONMENT);
        Intrinsics.checkNotNull(a11);
        String environment2 = (String) a11;
        String U10 = AbstractC1046a.U(environment2, config);
        if (U10 != null) {
            ((io.flutter.plugin.common.a) result).error("invalidArgument", U10, null);
            return;
        }
        aVar.getClass();
        Activity activity2 = aVar.f16232a;
        Intrinsics.d(config, "config");
        Intrinsics.d(environment2, "environment");
        aVar.f16233b = (io.flutter.plugin.common.a) result;
        int m6 = im.c.m(environment2);
        Z0 z03 = new Z0(5);
        z03.f(m6);
        PaymentsClient a12 = uc.d.a(activity2, z03.d());
        Pair pair = new Pair(SentryBaseEvent.JsonKeys.ENVIRONMENT, Integer.valueOf(im.c.m(environment2)));
        Pair pair2 = new Pair("apiVersion", 2);
        Pair pair3 = new Pair("apiVersionMinor", 0);
        Pair pair4 = new Pair("merchantInfo", y.q(new Pair("merchantId", "googlePayMerchantID"), new Pair("merchantName", "googlePayMerchantName")));
        Pair pair5 = new Pair("type", "CARD");
        Pair pair6 = new Pair("type", "PAYMENT_GATEWAY");
        Object obj = config.get("gateway");
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 == null) {
            str2 = "checkoutltd";
        }
        Pair pair7 = new Pair("allowedPaymentMethods", o.h(y.q(pair5, new Pair("tokenizationSpecification", y.q(pair6, new Pair("parameters", y.q(new Pair("gateway", str2), new Pair("gatewayMerchantId", config.get("gatewayMerchantId")))))), new Pair("parameters", y.q(new Pair("allowedCardNetworks", a.b()), new Pair("allowedAuthMethods", a.a()))))));
        Object obj2 = config.get("transactionInfo");
        Intrinsics.checkNotNull(obj2);
        String jSONObject = new JSONObject(y.q(pair, pair2, pair3, pair4, pair7, new Pair("transactionInfo", obj2), new Pair("shippingAddressRequired", Boolean.FALSE))).toString();
        Intrinsics.c(jSONObject, "toString(...)");
        AbstractC4918a.b(a12.d(PaymentDataRequest.f(jSONObject)), activity2, 991);
    }
}
