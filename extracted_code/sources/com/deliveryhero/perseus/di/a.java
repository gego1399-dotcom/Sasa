package com.deliveryhero.perseus.di;

import Oj.e;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import com.braze.triggers.managers.f;
import com.braze.triggers.managers.h;
import com.braze.triggers.utils.c;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.deliveryhero.perseus.hits.InProcessTelemetryScheduler;
import com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase;
import com.deliveryhero.perseus.logger.DatabaseInfoLogger;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.google.gson.i;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import defpackage.g;
import gi.C3386b;
import io.sentry.Breadcrumb;
import io.sentry.flutter.SentryFlutterPlugin;
import io.sentry.protocol.User;
import java.lang.reflect.Method;
import java.util.Calendar;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import s4.C4774b;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26705a;

    public /* synthetic */ a(int i10) {
        this.f26705a = i10;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Class<?> returnType;
        PerseusLogger perseusLogger_delegate$lambda$0;
        DatabaseInfoLogger databaseInfoLogger_delegate$lambda$0;
        RunTelemetryUseCase runTelemetryUseCase_delegate$lambda$0;
        InProcessTelemetryScheduler scheduler_delegate$lambda$0;
        Function1 function1;
        Calendar calendar;
        i gson_delegate$lambda$0;
        Breadcrumb.Deserializer breadcrumbDeserializer_delegate$lambda$0;
        User.Deserializer userDeserializer_delegate$lambda$1;
        String registerInAppMessageManager$lambda$18;
        String ensureSubscribedToInAppMessageEvents$lambda$0;
        switch (this.f26705a) {
            case 0:
                perseusLogger_delegate$lambda$0 = LoggerModule.perseusLogger_delegate$lambda$0();
                return perseusLogger_delegate$lambda$0;
            case 1:
                databaseInfoLogger_delegate$lambda$0 = LoggerModule.databaseInfoLogger_delegate$lambda$0();
                return databaseInfoLogger_delegate$lambda$0;
            case 2:
                runTelemetryUseCase_delegate$lambda$0 = TelemetryModule.runTelemetryUseCase_delegate$lambda$0();
                return runTelemetryUseCase_delegate$lambda$0;
            case 3:
                scheduler_delegate$lambda$0 = TelemetryModule.scheduler_delegate$lambda$0();
                return scheduler_delegate$lambda$0;
            case 4:
                function1 = TelemetryModule.completionHandler;
                return function1;
            case 5:
                calendar = Calendar.getInstance();
                return calendar;
            case 6:
                gson_delegate$lambda$0 = DatabaseInfoLogger.gson_delegate$lambda$0();
                return gson_delegate$lambda$0;
            case 7:
                return Long.valueOf(System.currentTimeMillis());
            case 8:
                return new g(6);
            case 9:
                return com.braze.triggers.managers.a.b();
            case 10:
                return f.m();
            case 11:
                return f.d();
            case 12:
                return f.c();
            case 13:
                return f.h();
            case 14:
                return f.i();
            case 15:
                return h.b();
            case 16:
                return new C3386b(1);
            case 17:
                return c.a();
            case 18:
                return c.c();
            case 19:
                return Integer.valueOf(e.f11473b.c(2147418112) + 65536);
            case 20:
                return new g(7);
            case 21:
                breadcrumbDeserializer_delegate$lambda$0 = SentryFlutterPlugin.breadcrumbDeserializer_delegate$lambda$0();
                return breadcrumbDeserializer_delegate$lambda$0;
            case 22:
                userDeserializer_delegate$lambda$1 = SentryFlutterPlugin.userDeserializer_delegate$lambda$1();
                return userDeserializer_delegate$lambda$1;
            case 23:
                return new g(8);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new g(8);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new g(9);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                try {
                    Method method = (Method) C4774b.f54745d.getValue();
                    if (method != null && (returnType = method.getReturnType()) != null) {
                        Class cls = Integer.TYPE;
                        return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                    }
                } catch (Throwable unused2) {
                }
                return null;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                registerInAppMessageManager$lambda$18 = BrazeInAppMessageManager.registerInAppMessageManager$lambda$18();
                return registerInAppMessageManager$lambda$18;
            default:
                ensureSubscribedToInAppMessageEvents$lambda$0 = BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$0();
                return ensureSubscribedToInAppMessageEvents$lambda$0;
        }
    }
}
