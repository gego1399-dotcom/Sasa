package io.sentry.android.core.internal.util;

import android.content.Context;
import com.adjust.sdk.Constants;
import io.sentry.ILogger;
import io.sentry.android.core.N;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: g, reason: collision with root package name */
    public static final Charset f48536g = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final Context f48537a;

    /* renamed from: b, reason: collision with root package name */
    public final N f48538b;

    /* renamed from: c, reason: collision with root package name */
    public final ILogger f48539c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f48540d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f48541e;

    /* renamed from: f, reason: collision with root package name */
    public final Runtime f48542f;

    public k(Context context, ILogger iLogger, N n) {
        Runtime runtime = Runtime.getRuntime();
        this.f48537a = context;
        io.sentry.util.a.p(n, "The BuildInfoProvider is required.");
        this.f48538b = n;
        io.sentry.util.a.p(iLogger, "The Logger is required.");
        this.f48539c = iLogger;
        this.f48540d = new String[]{"/sbin/su", "/data/local/xbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/bin/su", "/system/app/Superuser.apk", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"};
        this.f48541e = new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"};
        io.sentry.util.a.p(runtime, "The Runtime is required.");
        this.f48542f = runtime;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x008e, code lost:
    
        if (0 == 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0091, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x007f, code lost:
    
        r2.destroy();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x007d, code lost:
    
        if (0 == 0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.util.k.a():boolean");
    }
}
