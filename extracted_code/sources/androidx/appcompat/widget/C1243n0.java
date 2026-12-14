package androidx.appcompat.widget;

import C2.InterfaceC0214g;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.FrameMetricsAggregator;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.DataModule;
import com.deliveryhero.perseus.utils.Provider;
import com.google.android.gms.tasks.Task;
import com.incognia.internal.L8H;
import com.incognia.internal.y6;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.sentry.SentryDateProvider;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ExecutorService;
import tc.InterfaceC4867c;

/* renamed from: androidx.appcompat.widget.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1243n0 implements InterfaceC0214g, Provider, InterfaceC4867c, y6, io.sentry.H, io.sentry.util.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20567a;

    public /* synthetic */ C1243n0(int i10) {
        this.f20567a = i10;
    }

    public Object a(Context context) {
        String string;
        switch (this.f20567a) {
            case 21:
                return io.sentry.android.core.M.b(context);
            case 22:
                try {
                    return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                } catch (Throwable unused) {
                    return null;
                }
            case 23:
                try {
                    ApplicationInfo applicationInfo = context.getApplicationInfo();
                    int i10 = applicationInfo.labelRes;
                    if (i10 == 0) {
                        CharSequence charSequence = applicationInfo.nonLocalizedLabel;
                        string = charSequence != null ? charSequence.toString() : context.getPackageManager().getApplicationLabel(applicationInfo).toString();
                    } else {
                        string = context.getString(i10);
                    }
                    return string;
                } catch (Throwable unused2) {
                    return null;
                }
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return io.sentry.android.core.M.a(context);
            default:
                try {
                    return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                } catch (Throwable unused3) {
                    return null;
                }
        }
    }

    @Override // C2.InterfaceC0214g
    public void accept(Object obj) {
        switch (this.f20567a) {
            case 1:
                ((c3.b0) obj).f23396b.getClass();
                break;
            default:
                ((ExecutorService) obj).shutdown();
                break;
        }
    }

    @Override // com.incognia.internal.y6
    public void b(boolean z5) {
        L8H.b(z5);
    }

    @Override // io.sentry.H
    public Object c() {
        return null;
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        switch (this.f20567a) {
            case 8:
                return -1;
            default:
                Bundle bundle = (Bundle) task.k(IOException.class);
                if (bundle == null) {
                    throw new IOException("SERVICE_NOT_AVAILABLE");
                }
                String string = bundle.getString("registration_id");
                if (string != null || (string = bundle.getString("unregistered")) != null) {
                    return string;
                }
                String string2 = bundle.getString(UiComponentContainer.RESULT_ERROR);
                if ("RST".equals(string2)) {
                    throw new IOException("INSTANCE_ID_RESET");
                }
                if (string2 != null) {
                    throw new IOException(string2);
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
        }
    }

    @Override // com.deliveryhero.perseus.utils.Provider
    public Object get() {
        List appSessionManager_delegate$lambda$0$0;
        Calendar perseusUserLocalDataStore_delegate$lambda$0$0;
        Calendar perseusHitsRepository$lambda$0;
        Calendar perseusHitsRequestProvider$lambda$0;
        Calendar perseusHitsRequestProvider$lambda$1;
        switch (this.f20567a) {
            case 3:
                appSessionManager_delegate$lambda$0$0 = CoreModule.appSessionManager_delegate$lambda$0$0();
                return appSessionManager_delegate$lambda$0$0;
            case 4:
                perseusUserLocalDataStore_delegate$lambda$0$0 = DataModule.perseusUserLocalDataStore_delegate$lambda$0$0();
                return perseusUserLocalDataStore_delegate$lambda$0$0;
            case 5:
                perseusHitsRepository$lambda$0 = DataModule.perseusHitsRepository$lambda$0();
                return perseusHitsRepository$lambda$0;
            case 6:
                perseusHitsRequestProvider$lambda$0 = DataModule.getPerseusHitsRequestProvider$lambda$0();
                return perseusHitsRequestProvider$lambda$0;
            default:
                perseusHitsRequestProvider$lambda$1 = DataModule.getPerseusHitsRequestProvider$lambda$1();
                return perseusHitsRequestProvider$lambda$1;
        }
    }

    @Override // io.sentry.util.f
    public Object h() {
        SentryDateProvider lambda$new$3;
        switch (this.f20567a) {
            case 18:
                return SentryOptions.empty();
            case 19:
                lambda$new$3 = SentryOptions.lambda$new$3();
                return lambda$new$3;
            case 20:
                return new FrameMetricsAggregator();
            default:
                try {
                    return Build.MODEL.split(" ", -1)[0];
                } catch (Throwable unused) {
                    SentryLevel sentryLevel = SentryLevel.DEBUG;
                    return null;
                }
        }
    }
}
