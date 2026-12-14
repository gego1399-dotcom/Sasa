package r9;

import G0.C0398g;
import android.os.SystemClock;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

/* renamed from: r9.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4712j {

    /* renamed from: a, reason: collision with root package name */
    public final K8.c f54552a;

    /* renamed from: b, reason: collision with root package name */
    public final String f54553b;

    /* renamed from: c, reason: collision with root package name */
    public long f54554c;

    /* renamed from: d, reason: collision with root package name */
    public String f54555d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f54556e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f54557f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f54558g;

    /* renamed from: h, reason: collision with root package name */
    public String f54559h;

    public C4712j(K8.c logger, String str) {
        Intrinsics.d(logger, "logger");
        this.f54552a = logger;
        this.f54553b = str.concat("_CUSTOM_TAB_ERROR");
        this.f54555d = SystemUtils.UNKNOWN;
        this.f54559h = "custom_tab";
    }

    public final String a(String str, String str2, String str3) {
        String str4 = "host_activity_unavailable";
        if (!Intrinsics.areEqual(str2, "host_activity_unavailable")) {
            str4 = "launch_failed";
            if (!Intrinsics.areEqual(str2, "launch_failed")) {
                str4 = "session_id_mismatch";
                if (!Intrinsics.areEqual(str2, "session_id_mismatch")) {
                    str4 = "redirect_dropped";
                    if (!Intrinsics.areEqual(str2, "redirect_dropped")) {
                        str4 = "user_cancelled";
                        if (!Intrinsics.areEqual(str2, "user_cancelled")) {
                            if (Intrinsics.areEqual(str, "unexpected_redirect_url")) {
                                str4 = "unexpected_redirect";
                            } else {
                                str4 = "unrecognized_redirect";
                                if (!Intrinsics.areEqual(str, "unrecognized_redirect")) {
                                    str4 = Intrinsics.areEqual(str, "failure") ? "authentication_failed" : SystemUtils.UNKNOWN;
                                }
                            }
                        }
                    }
                }
            }
        }
        C0398g c0398g = new C0398g(12, (byte) 0);
        c0398g.h(this.f54559h, "presentation");
        c0398g.h(str, "result");
        c0398g.h(str4, "context");
        long j10 = this.f54554c;
        c0398g.h(Long.valueOf(j10 > 0 ? SystemClock.elapsedRealtime() - j10 : 0L), "total_duration_ms");
        c0398g.h(this.f54555d, "domain");
        c0398g.h(Boolean.valueOf(this.f54556e), "warmup_active");
        c0398g.h(Boolean.valueOf(this.f54557f), "navigation_failed");
        c0398g.h(Boolean.valueOf(this.f54558g), "navigation_finished");
        if (str3 != null) {
            c0398g.h(StringsKt.g2(p.j1(p.j1(p.j1(str3, '|', ' '), '\n', ' '), '\r', ' ')).toString(), Param.REASON);
        }
        return CollectionsKt.T(c0398g.f5385b, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, null, null, null, 62);
    }
}
