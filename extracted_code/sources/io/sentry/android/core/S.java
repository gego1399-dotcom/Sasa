package io.sentry.android.core;

import android.content.Context;
import android.content.Intent;
import ci.C1636m;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: i, reason: collision with root package name */
    public static volatile S f48204i;

    /* renamed from: j, reason: collision with root package name */
    public static final AutoClosableReentrantLock f48205j = new AutoClosableReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public final Context f48206a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryAndroidOptions f48207b;

    /* renamed from: c, reason: collision with root package name */
    public final N f48208c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f48209d;

    /* renamed from: e, reason: collision with root package name */
    public final Ha.l f48210e;

    /* renamed from: f, reason: collision with root package name */
    public final C1636m f48211f;

    /* renamed from: g, reason: collision with root package name */
    public final io.sentry.protocol.l f48212g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f48213h;

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public S(android.content.Context r8, io.sentry.android.core.SentryAndroidOptions r9) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.S.<init>(android.content.Context, io.sentry.android.core.SentryAndroidOptions):void");
    }

    public static Float b(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Error getting device battery level.", th2);
            return null;
        }
    }

    public static S c(Context context, SentryAndroidOptions sentryAndroidOptions) {
        if (f48204i == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = f48205j;
            autoClosableReentrantLock.a();
            try {
                if (f48204i == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    f48204i = new S(context, sentryAndroidOptions);
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        return f48204i;
    }

    public static Boolean d(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z5 = true;
            if (intExtra != 1 && intExtra != 2) {
                z5 = false;
            }
            return Boolean.valueOf(z5);
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Error getting device charging state.", th2);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x0280, code lost:
    
        r13 = new android.os.StatFs(r3.getPath());
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.protocol.f a(boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.S.a(boolean, boolean):io.sentry.protocol.f");
    }
}
