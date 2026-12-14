package io.sentry.internal.modules;

import com.adjust.sdk.Constants;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public abstract class c implements IModulesLoader {

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f49165d = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final ILogger f49166a;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f49167b = new AutoClosableReentrantLock();

    /* renamed from: c, reason: collision with root package name */
    public volatile Map f49168c = null;

    public c(ILogger iLogger) {
        this.f49166a = iLogger;
    }

    @Override // io.sentry.internal.modules.IModulesLoader
    public final Map a() {
        if (this.f49168c == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f49167b;
            autoClosableReentrantLock.a();
            try {
                if (this.f49168c == null) {
                    this.f49168c = b();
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
        return this.f49168c;
    }

    public abstract Map b();

    public final TreeMap c(InputStream inputStream) {
        ILogger iLogger = this.f49166a;
        TreeMap treeMap = new TreeMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, f49165d));
            try {
                for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                    int lastIndexOf = readLine.lastIndexOf(58);
                    treeMap.put(readLine.substring(0, lastIndexOf), readLine.substring(lastIndexOf + 1));
                }
                iLogger.n(SentryLevel.DEBUG, "Extracted %d modules from resources.", Integer.valueOf(treeMap.size()));
                bufferedReader.close();
                return treeMap;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            iLogger.j(SentryLevel.ERROR, "Error extracting modules.", e10);
            return treeMap;
        } catch (RuntimeException e11) {
            iLogger.h(SentryLevel.ERROR, e11, "%s file is malformed.", "sentry-external-modules.txt");
            return treeMap;
        }
    }
}
