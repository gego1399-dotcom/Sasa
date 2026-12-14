package io.sentry.flutter;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.sentry.Breadcrumb;
import io.sentry.android.replay.C3840e;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a extends C3840e {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f49107e = y.q(new Pair("status_code", HiAnalyticsConstant.HaKey.BI_KEY_RESULT), new Pair("method", "method"), new Pair("response_body_size", "responseBodySize"), new Pair("request_body_size", "requestBodySize"));

    public static io.sentry.rrweb.b b(Breadcrumb breadcrumb) {
        io.sentry.rrweb.b bVar = new io.sentry.rrweb.b();
        bVar.f49467d = breadcrumb.getCategory();
        bVar.f49469f = breadcrumb.getLevel();
        Map<String, Object> data = breadcrumb.getData();
        bVar.f49470g = data == null ? null : new ConcurrentHashMap(data);
        bVar.setTimestamp(breadcrumb.getTimestamp().getTime());
        Intrinsics.c(breadcrumb.getTimestamp(), "getTimestamp(...)");
        bVar.f49465b = r5.getTime() / 1000.0d;
        bVar.f49466c = "default";
        return bVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0163, code lost:
    
        if (r0.equals("sentry.transaction") == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016c, code lost:
    
        if (r0.equals("sentry.event") == false) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x017f  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.Map] */
    @Override // io.sentry.android.replay.C3840e, io.sentry.ReplayBreadcrumbConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.rrweb.RRWebEvent a(io.sentry.Breadcrumb r10) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.flutter.a.a(io.sentry.Breadcrumb):io.sentry.rrweb.RRWebEvent");
    }
}
