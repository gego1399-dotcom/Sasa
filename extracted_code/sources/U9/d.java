package u9;

import G0.C0398g;
import android.os.SystemClock;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final K8.c f55438a;

    /* renamed from: b, reason: collision with root package name */
    public final String f55439b;

    /* renamed from: c, reason: collision with root package name */
    public long f55440c;

    /* renamed from: d, reason: collision with root package name */
    public String f55441d;

    /* renamed from: e, reason: collision with root package name */
    public long f55442e;

    /* renamed from: f, reason: collision with root package name */
    public long f55443f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f55444g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f55445h;

    /* renamed from: i, reason: collision with root package name */
    public e f55446i;

    public d(K8.c logger, String str) {
        Intrinsics.d(logger, "logger");
        this.f55438a = logger;
        this.f55439b = str.concat("_WEBVIEW_ERROR");
        this.f55441d = SystemUtils.UNKNOWN;
    }

    public final void a(EnumC4916c enumC4916c, int i10, String str, String str2, boolean z5) {
        this.f55446i = new e(enumC4916c, i10, str);
        String str3 = enumC4916c.f55437a;
        String str4 = "type=" + str3 + "|error_code=" + i10 + "|description=" + str;
        C0398g c0398g = new C0398g(13, (byte) 0);
        c0398g.h("webview", "presentation");
        c0398g.h(str3, "type");
        c0398g.h(Integer.valueOf(i10), "error_code");
        c0398g.h(str, "description");
        c0398g.h(str2, "domain");
        c0398g.h(Long.valueOf(this.f55440c), "redirect_started_at");
        long j10 = this.f55440c;
        c0398g.h(Long.valueOf(j10 > 0 ? SystemClock.elapsedRealtime() - j10 : 0L), "time_since_redirect_started_ms");
        c0398g.h(Boolean.valueOf(this.f55444g), "page_load_started");
        c0398g.h(Boolean.valueOf(this.f55445h), "page_load_finished");
        if (this.f55445h) {
            c0398g.h(Long.valueOf(this.f55443f), "load_duration_ms");
        }
        String T7 = CollectionsKt.T(c0398g.f5385b, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, null, null, null, 62);
        if (z5) {
            K8.c.c(this.f55438a, "Redirect WebView error", this.f55439b, str4, T7, 16);
        } else {
            ((C4910c) this.f55438a).h("Redirect WebView error", this.f55439b, str4, T7);
        }
    }

    public final String b(String str, String str2) {
        String str3 = "host_activity_unavailable";
        if (!Intrinsics.areEqual(str2, "host_activity_unavailable")) {
            str3 = "host_activity_recreated";
            if (!Intrinsics.areEqual(str2, "host_activity_recreated")) {
                str3 = "host_activity_finished";
                if (!Intrinsics.areEqual(str2, "host_activity_finished")) {
                    str3 = "host_activity_destroyed";
                    if (!Intrinsics.areEqual(str2, "host_activity_destroyed")) {
                        if (Intrinsics.areEqual(str2, "renderer_gone")) {
                            str3 = "renderer_crashed";
                        } else if (this.f55444g) {
                            if (!this.f55445h) {
                                long j10 = this.f55440c;
                                if ((j10 > 0 ? SystemClock.elapsedRealtime() - j10 : 0L) < 3000) {
                                    str3 = "dismissed_immediately";
                                }
                            }
                            str3 = Intrinsics.areEqual(str2, "user_back_press") ? "user_cancelled" : this.f55446i != null ? "webview_error" : Intrinsics.areEqual(str, "failure") ? "authentication_failed" : Intrinsics.areEqual(str, UiComponentContainer.RESULT_ERROR) ? SystemUtils.UNKNOWN : "likely_server_timeout";
                        } else {
                            str3 = "page_never_loaded";
                        }
                    }
                }
            }
        }
        C0398g c0398g = new C0398g(13, (byte) 0);
        c0398g.h("webview", "presentation");
        c0398g.h(str, "result");
        c0398g.h(str3, "context");
        long j11 = this.f55440c;
        c0398g.h(Long.valueOf(j11 > 0 ? SystemClock.elapsedRealtime() - j11 : 0L), "total_duration_ms");
        c0398g.h(Boolean.valueOf(this.f55445h), "page_loaded");
        c0398g.h(Long.valueOf(this.f55445h ? this.f55443f : 0L), "load_duration_ms");
        c0398g.h(this.f55441d, "domain");
        c0398g.h(Boolean.valueOf(this.f55446i != null), "had_webview_error");
        e eVar = this.f55446i;
        String str4 = eVar != null ? eVar.f55447a.f55437a : null;
        if (str4 == null) {
            str4 = "";
        }
        c0398g.h(str4, "webview_error_type");
        e eVar2 = this.f55446i;
        c0398g.h(Integer.valueOf(eVar2 != null ? eVar2.f55448b : 0), "webview_error_code");
        e eVar3 = this.f55446i;
        String str5 = eVar3 != null ? eVar3.f55449c : null;
        c0398g.h(str5 != null ? str5 : "", "webview_error_description");
        return CollectionsKt.T(c0398g.f5385b, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, null, null, null, 62);
    }
}
