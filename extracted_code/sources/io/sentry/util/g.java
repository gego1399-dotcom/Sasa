package io.sentry.util;

import B.V0;
import Na.D;
import P2.u;
import Rh.C;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.Y;
import androidx.lifecycle.i0;
import androidx.lifecycle.l0;
import androidx.lifecycle.n0;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.C2315u1;
import com.google.android.gms.internal.measurement.X1;
import com.google.android.gms.internal.measurement.Z1;
import com.google.firebase.components.ComponentRegistrar;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.security.Provider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import javax.crypto.Mac;
import kotlin.jvm.internal.Intrinsics;
import nc.AbstractC4427z;
import nc.InterfaceC4410q;
import t2.AbstractC4845c;
import t2.C4843a;
import v2.C5016b;
import ya.A;

/* loaded from: classes.dex */
public final class g implements Bd.m, H3.k, Qd.d, Xd.a, InterfaceC4410q {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ g f49597b = new g(15);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ g f49598c = new g(16);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g f49599d = new g(17);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ g f49600e = new g(18);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g f49601f = new g(19);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g f49602g = new g(20);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ g f49603h = new g(21);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ g f49604i = new g(22);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ g f49605j = new g(23);

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ g f49606k = new g(24);

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ g f49607l = new g(25);
    public static final /* synthetic */ g m = new g(26);
    public static final /* synthetic */ g n = new g(27);

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ g f49608o = new g(28);

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ g f49609p = new g(29);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49610a;

    public /* synthetic */ g(int i10) {
        this.f49610a = i10;
    }

    public static l0 g(n0 n0Var, Y y6, int i10) {
        i0 factory = y6;
        if ((i10 & 2) != 0) {
            factory = n0Var instanceof InterfaceC1337k ? ((InterfaceC1337k) n0Var).getDefaultViewModelProviderFactory() : C5016b.f56609a;
        }
        AbstractC4845c extras = n0Var instanceof InterfaceC1337k ? ((InterfaceC1337k) n0Var).getDefaultViewModelCreationExtras() : C4843a.f55088b;
        Intrinsics.d(factory, "factory");
        Intrinsics.d(extras, "extras");
        return new l0(n0Var.getViewModelStore(), factory, extras);
    }

    public static boolean i(String str, ILogger iLogger) {
        return l(iLogger, str, false) != null;
    }

    public static boolean k(String str, SentryOptions sentryOptions) {
        return i(str, sentryOptions != null ? sentryOptions.getLogger() : null);
    }

    public static Class l(ILogger iLogger, String str, boolean z5) {
        try {
            return Class.forName(str, z5, g.class.getClassLoader());
        } catch (ClassNotFoundException unused) {
            if (iLogger == null) {
                return null;
            }
            iLogger.n(SentryLevel.INFO, "Class not available: ".concat(str), new Object[0]);
            return null;
        } catch (UnsatisfiedLinkError e10) {
            if (iLogger == null) {
                return null;
            }
            iLogger.j(SentryLevel.ERROR, "Failed to load (UnsatisfiedLinkError) ".concat(str), e10);
            return null;
        } catch (Throwable th2) {
            if (iLogger == null) {
                return null;
            }
            iLogger.j(SentryLevel.ERROR, "Failed to initialize ".concat(str), th2);
            return null;
        }
    }

    public static void m(A a2, String tag, String str, Object... objArr) {
        Intrinsics.d(tag, "tag");
        synchronized (ya.o.f58431a) {
        }
    }

    public static void n(A a2, String tag, String string) {
        Intrinsics.d(tag, "tag");
        Intrinsics.d(string, "string");
        synchronized (ya.o.f58431a) {
        }
    }

    @Override // Qd.d
    public void a() {
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f49610a) {
            case 15:
                return new Boolean(((Boolean) C2315u1.f30443b.get()).booleanValue());
            case 16:
                List list = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(4, "measurement.gbraid_campaign.campaign_params_triggering_info_update", "gclid,gbraid,gad_campaignid").get();
            case 17:
                List list2 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(69, 1000L, "measurement.upload.max_error_events_per_day").get()).longValue());
            case 18:
                List list3 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(78, "measurement.upload.url", "https://app-measurement.com/a").get();
            case 19:
                List list4 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(29, 86400000L, "measurement.monitoring.sample_period_millis").get();
            case 20:
                List list5 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(47, 5000L, "measurement.sgtm.upload.max_queued_batches").get()).longValue());
            case 21:
                List list6 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(40, 240000L, "measurement.sgtm.batch.long_queuing_threshold").get();
            case 22:
                List list7 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(33, 10000L, "measurement.upload.realtime_upload_interval").get();
            case 23:
                List list8 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(34, 604800000L, "measurement.upload.refresh_blacklisted_config_interval").get();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                List list9 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(73, 518400000L, "measurement.upload.max_queue_time").get();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                List list10 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(38, 1000L, "measurement.service_client.reconnect_millis").get();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                List list11 = AbstractC4427z.f52944a;
                X1.f30074b.get();
                return (Long) Z1.f30114a.l0(1, -1L, "measurement.test.cached_long_flag").get();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                List list12 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(19, 500L, "measurement.upload.max_event_parameter_value_length").get()).longValue());
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                List list13 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(26, 7L, "measurement.rb.attribution.client.min_ad_services_version").get()).longValue());
            default:
                List list14 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(12, 3600000L, "measurement.session.engagement_interval").get();
        }
    }

    @Override // Bd.m
    public Object c(String str, Provider provider) {
        return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
    }

    @Override // Qd.d
    public String d() {
        return null;
    }

    @Override // H3.k
    public int e(androidx.media3.common.b bVar) {
        String str = bVar.n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException(C.p("Unsupported MIME type: ", str));
    }

    @Override // Qd.d
    public void f(long j10, String str) {
    }

    @Override // H3.k
    public H3.m h(androidx.media3.common.b bVar) {
        String str = bVar.n;
        List list = bVar.f21811q;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new J3.h(list);
                case "application/pgs":
                    return new V0(9);
                case "application/x-mp4-vtt":
                    return new u(2, (byte) 0);
                case "text/vtt":
                    return new Q3.i();
                case "application/x-quicktime-tx3g":
                    return new O3.a(list);
                case "text/x-ssa":
                    return new L3.a(list);
                case "application/vobsub":
                    return new V0(list);
                case "application/x-subrip":
                    return new M3.a();
                case "application/ttml+xml":
                    return new N3.e();
            }
        }
        throw new IllegalArgumentException(C.p("Unsupported MIME type: ", str));
    }

    @Override // H3.k
    public boolean j(androidx.media3.common.b bVar) {
        String str = bVar.n;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    public List o(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (Id.b bVar : componentRegistrar.getComponents()) {
            String str = bVar.f7876a;
            if (str != null) {
                bVar = new Id.b(str, bVar.f7877b, bVar.f7878c, bVar.f7879d, bVar.f7880e, new Ca.c(4, str, (Object) bVar), bVar.f7882g);
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public synchronized void p(String accessToken) {
        Intrinsics.d(accessToken, "accessToken");
        HashSet hashSet = ya.o.f58431a;
        synchronized (ya.o.f58431a) {
        }
        synchronized (this) {
            D.f10602d.put(accessToken, "ACCESS_TOKEN_REMOVED");
        }
    }

    @Override // Xd.a
    public StackTraceElement[] x(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }
}
