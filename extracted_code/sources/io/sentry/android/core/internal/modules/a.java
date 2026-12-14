package io.sentry.android.core.internal.modules;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.internal.modules.c;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f48452e;

    public a(Context context, SentryAndroidOptions sentryAndroidOptions) {
        super(sentryAndroidOptions.getLogger());
        Context applicationContext = context.getApplicationContext();
        this.f48452e = applicationContext != null ? applicationContext : context;
        try {
            sentryAndroidOptions.getExecutorService().submit(new A2.a(18, this));
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "AssetsModulesLoader submit failed", th2);
        }
    }

    @Override // io.sentry.internal.modules.c
    public final Map b() {
        ILogger iLogger = this.f49166a;
        TreeMap treeMap = new TreeMap();
        try {
            InputStream open = this.f48452e.getAssets().open("sentry-external-modules.txt");
            try {
                TreeMap c2 = c(open);
                if (open == null) {
                    return c2;
                }
                open.close();
                return c2;
            } catch (Throwable th2) {
                if (open != null) {
                    try {
                        open.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (FileNotFoundException unused) {
            iLogger.n(SentryLevel.INFO, "%s file was not found.", "sentry-external-modules.txt");
            return treeMap;
        } catch (IOException e10) {
            iLogger.j(SentryLevel.ERROR, "Error extracting modules.", e10);
            return treeMap;
        }
    }
}
