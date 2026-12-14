package u8;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.checkout.components.insight.data.dto.Accessibility;
import com.checkout.components.insight.data.dto.DeviceData;
import com.checkout.components.insight.data.dto.ErrorDetails;
import com.checkout.components.insight.data.dto.EventData$LogEvent;
import com.checkout.components.insight.data.dto.EventData$ProductEvent;
import com.checkout.components.insight.data.dto.Events;
import com.checkout.components.insight.data.dto.Properties;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.insight.Constants;
import com.checkout.components.interfaces.insight.LogLevel;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.wallet.BuildConfig;
import com.huawei.hms.android.SystemUtils;
import com.shakebugs.shake.internal.V;
import dc.C2912h0;
import dl.A0;
import dl.C3029F;
import dl.G;
import dl.J;
import dl.W;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.o;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import v8.C5031c;

/* renamed from: u8.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4910c implements K8.c {

    /* renamed from: a, reason: collision with root package name */
    public final String f55394a;

    /* renamed from: b, reason: collision with root package name */
    public final String f55395b;

    /* renamed from: c, reason: collision with root package name */
    public final K8.d f55396c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f55397d;

    /* renamed from: e, reason: collision with root package name */
    public final E8.a f55398e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f55399f;

    /* renamed from: g, reason: collision with root package name */
    public final C3.h f55400g;

    /* renamed from: h, reason: collision with root package name */
    public final G f55401h;

    /* renamed from: i, reason: collision with root package name */
    public final C4908a f55402i;

    /* renamed from: j, reason: collision with root package name */
    public final Lazy f55403j;

    /* renamed from: k, reason: collision with root package name */
    public final Set f55404k;

    /* JADX WARN: Type inference failed for: r4v1, types: [u8.a] */
    public C4910c(String str, String str2, K8.d dVar, Context context, E8.a aVar, boolean z5) {
        C3.h hVar = new C3.h(15);
        Aj.k plus = new C3029F("InsightLoggingService").plus(J.d());
        C4061e c4061e = W.f42970a;
        il.d b7 = J.b(plus.plus(ExecutorC4060d.f50774b).plus(A0.f42924a));
        this.f55394a = str;
        this.f55395b = str2;
        this.f55396c = dVar;
        this.f55397d = context;
        this.f55398e = aVar;
        this.f55399f = z5;
        this.f55400g = hVar;
        this.f55401h = b7;
        final int i10 = 0;
        this.f55402i = new Function0(this) { // from class: u8.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C4910c f55392b;

            {
                this.f55392b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        C4910c c4910c = this.f55392b;
                        return new v8.e(c4910c.f55401h, new C2912h0(c4910c.f55398e, c4910c.f55394a));
                    default:
                        return (v8.e) invoke();
                }
            }
        };
        final int i11 = 1;
        this.f55403j = LazyKt.lazy(new Function0(this) { // from class: u8.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C4910c f55392b;

            {
                this.f55392b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        C4910c c4910c = this.f55392b;
                        return new v8.e(c4910c.f55401h, new C2912h0(c4910c.f55398e, c4910c.f55394a));
                    default:
                        return (v8.e) invoke();
                }
            }
        });
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.c(newSetFromMap, "newSetFromMap(...)");
        this.f55404k = newSetFromMap;
    }

    public static ErrorDetails e(CheckoutError checkoutError, String str) {
        ErrorDetails.Details details;
        String name = checkoutError.getCode().name();
        String message = checkoutError.getMessage();
        CheckoutErrorDetails details2 = checkoutError.getDetails();
        if (details2 instanceof CheckoutErrorDetails.Request) {
            CheckoutErrorDetails.Request request = (CheckoutErrorDetails.Request) details2;
            ComponentName type = request.getType();
            String str2 = type != null ? type.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String() : null;
            List<String> requestErrorCodes = request.getRequestErrorCodes();
            if (requestErrorCodes == null || requestErrorCodes.isEmpty()) {
                requestErrorCodes = null;
            }
            String requestId = request.getRequestId();
            if (requestId != null && !StringsKt.G1(requestId)) {
                r5 = requestId;
            }
            details = new ErrorDetails.Details(str2, requestErrorCodes, r5, request.getStatus());
        } else {
            if (!(details2 instanceof CheckoutErrorDetails.Integration) && !(details2 instanceof CheckoutErrorDetails.PaymentMethod) && !(details2 instanceof CheckoutErrorDetails.Submit) && !(details2 instanceof CheckoutErrorDetails.Internal)) {
                throw new NoWhenBranchMatchedException();
            }
            ComponentName type2 = details2.getType();
            details = new ErrorDetails.Details(type2 != null ? type2.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String() : null, null, null, null, 14, null);
        }
        return new ErrorDetails(name, message, str, details, com.checkout.components.interfaces.error.a.c(checkoutError));
    }

    public static void g(C4910c c4910c, LogLevel level, String str, ErrorDetails errorDetails, int i10) {
        Continuation continuation = null;
        if ((i10 & 4) != 0) {
            errorDetails = null;
        }
        c4910c.getClass();
        Intrinsics.d(level, "level");
        List list = c4910c.f55396c.f9102d;
        if (list != null) {
            if (list.contains(Constants.LOGS_ENABLED) || list.contains(Constants.FORCE_LOGS_ENABLED)) {
                J.x(c4910c.f55401h, null, null, new V(c4910c, c4910c.f(level, str, errorDetails), continuation, 23), 3);
            }
        }
    }

    public final DeviceData d() {
        PackageInfo packageInfo;
        Context context = this.f55397d;
        String packageName = context.getPackageName();
        Intrinsics.c(packageName, "getPackageName(...)");
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.c(packageManager, "getPackageManager(...)");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            packageInfo = packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0L));
            Intrinsics.checkNotNull(packageInfo);
        } else {
            packageInfo = packageManager.getPackageInfo(packageName, 0);
            Intrinsics.checkNotNull(packageInfo);
        }
        String valueOf = String.valueOf(i10);
        String i11 = j0.f.i(Build.MANUFACTURER, " - ", Build.MODEL);
        String uuid = new UUID(packageInfo.firstInstallTime, packageInfo.lastUpdateTime).toString();
        Intrinsics.c(uuid, "toString(...)");
        String packageName2 = packageInfo.packageName;
        Intrinsics.c(packageName2, "packageName");
        String str = packageInfo.versionName;
        if (str == null) {
            str = SystemUtils.UNKNOWN;
        }
        return new DeviceData(BuildConfig.PRODUCT_VERSION, BuildConfig.PLATFORM_TYPE, valueOf, i11, uuid, packageName2, str, new Accessibility(((double) context.getResources().getConfiguration().fontScale) > 1.0d), null);
    }

    public final Events f(LogLevel logLevel, String str, ErrorDetails errorDetails) {
        String str2;
        String str3;
        String str4;
        String c2 = this.f55400g.c(new Date());
        K8.d dVar = this.f55396c;
        return new Events(o.h(new EventData$LogEvent(c2, dVar.f9099a, dVar.f9100b, dVar.f9101c, this.f55395b, d(), BuildConfig.PRODUCT_VERSION, str, logLevel.getValue(), new ErrorDetails((errorDetails == null || (str4 = errorDetails.f25884a) == null) ? "" : str4, (errorDetails == null || (str3 = errorDetails.f25885b) == null) ? "" : str3, (errorDetails == null || (str2 = errorDetails.f25886c) == null) ? "" : str2, errorDetails != null ? errorDetails.f25887d : null, errorDetails != null ? errorDetails.errorType : null), null)));
    }

    public final void h(String str, String name, String message, String str2) {
        Intrinsics.d(name, "name");
        Intrinsics.d(message, "message");
        g(this, LogLevel.WARN, str, new ErrorDetails(name, message, str2, null, null, 24, null), 8);
    }

    public final void i(K8.e eVar, K8.f fVar) {
        boolean z5;
        String str = eVar.f9110a;
        if (this.f55399f) {
            return;
        }
        if (eVar != K8.e.f9108f) {
            z5 = false;
        } else {
            z5 = !this.f55404k.add(str + "_" + fVar.f9111a + "_" + fVar.f9112b);
        }
        if (z5) {
            return;
        }
        Properties properties = new Properties(null, null, null, null, null, null, null, null, null, fVar.f9111a, fVar.f9112b, fVar.f9113c, fVar.f9114d, fVar.f9115e, fVar.f9116f, fVar.f9117g, 511, null);
        int i10 = AbstractC4909b.f55393a[eVar.ordinal()];
        K8.d dVar = this.f55396c;
        if (i10 == 1) {
            properties = properties.copy(properties.f25949a, properties.componentCallbacks, properties.f25951c, properties.f25952d, properties.featureFlagsEnabled, dVar.f9103e, properties.integrationDomain, properties.f25956h, properties.f25957i, properties.componentName, properties.paymentMethodName, properties.actionType, properties.m, properties.paymentId, properties.f25961o, properties.f25962p);
        }
        v8.e eVar2 = (v8.e) this.f55403j.getValue();
        EventData$ProductEvent eventData$ProductEvent = new EventData$ProductEvent(this.f55400g.c(new Date()), dVar.f9099a, dVar.f9100b, dVar.f9101c, this.f55395b, d(), BuildConfig.PRODUCT_VERSION, str, properties);
        eVar2.getClass();
        eVar2.f56677h.n(new C5031c(eventData$ProductEvent));
    }
}
