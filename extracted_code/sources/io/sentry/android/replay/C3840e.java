package io.sentry.android.replay;

import io.sentry.ReplayBreadcrumbConverter;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import kotlin.LazyKt;

/* renamed from: io.sentry.android.replay.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3840e implements ReplayBreadcrumbConverter {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f48821c = LazyKt.a(kotlin.j.f50884b, C3836a.f48752c);

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f48822d;

    /* renamed from: a, reason: collision with root package name */
    public String f48823a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f48824b = Collections.synchronizedMap(new C3838c());

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("status_code");
        hashSet.add("method");
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add("http.response_content_length");
        hashSet.add("http.request_content_length");
        f48822d = hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01e9  */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // io.sentry.ReplayBreadcrumbConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.rrweb.RRWebEvent a(io.sentry.Breadcrumb r11) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.C3840e.a(io.sentry.Breadcrumb):io.sentry.rrweb.RRWebEvent");
    }
}
