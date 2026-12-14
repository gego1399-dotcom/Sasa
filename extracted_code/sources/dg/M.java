package dg;

import com.incognia.internal.Czx;
import com.incognia.internal.gzW;
import io.sentry.AbstractC3877p;
import io.sentry.C1;
import io.sentry.C3875o;
import io.sentry.DataCategory;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.transport.RateLimiter;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class M implements Czx {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f42511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42512b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42513c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42514d;

    public /* synthetic */ M(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f42511a = obj;
        this.f42512b = obj2;
        this.f42513c = obj3;
        this.f42514d = obj4;
    }

    public void a() {
        ILogger iLogger = (ILogger) this.f42511a;
        String str = (String) this.f42512b;
        AbstractC3877p abstractC3877p = (AbstractC3877p) this.f42513c;
        File file = (File) this.f42514d;
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        iLogger.n(sentryLevel, "Started processing cached files from %s", str);
        C1 c12 = abstractC3877p.f49214d;
        ILogger iLogger2 = abstractC3877p.f49212b;
        try {
            iLogger2.n(sentryLevel, "Processing dir. %s", file.getAbsolutePath());
            File[] listFiles = file.listFiles(new Ud.b(1, abstractC3877p));
            if (listFiles != null) {
                iLogger2.n(sentryLevel, "Processing %d items from cache dir %s", Integer.valueOf(listFiles.length), file.getAbsolutePath());
                int length = listFiles.length;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    File file2 = listFiles[i11];
                    if (file2.isFile()) {
                        String absolutePath = file2.getAbsolutePath();
                        if (!c12.contains(absolutePath)) {
                            RateLimiter rateLimiter = abstractC3877p.f49211a.getRateLimiter();
                            if (rateLimiter != null && rateLimiter.b(DataCategory.All)) {
                                iLogger2.n(SentryLevel.INFO, "DirectoryProcessor, rate limiting active.", new Object[i10]);
                                break;
                            } else {
                                iLogger2.n(SentryLevel.DEBUG, "Processing file: %s", absolutePath);
                                abstractC3877p.b(file2, io.sentry.util.a.e(new C3875o(abstractC3877p.f49213c, abstractC3877p.f49212b, absolutePath, c12)));
                                Thread.sleep(100L);
                            }
                        } else {
                            iLogger2.n(SentryLevel.DEBUG, "File '%s' has already been processed so it will not be processed again.", absolutePath);
                        }
                    } else {
                        iLogger2.n(SentryLevel.DEBUG, "File %s is not a File.", file2.getAbsolutePath());
                    }
                    i11++;
                    i10 = 0;
                }
            } else {
                iLogger2.n(SentryLevel.ERROR, "Cache dir %s is null or is not a directory.", file.getAbsolutePath());
            }
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            iLogger2.h(SentryLevel.INFO, e10, "Thread interrupted during processing '%s'", file.getAbsolutePath());
        } catch (Throwable th2) {
            iLogger2.h(SentryLevel.ERROR, th2, "Failed processing '%s'", file.getAbsolutePath());
        }
        iLogger.n(SentryLevel.DEBUG, "Finished processing cached files from %s", str);
    }

    @Override // com.incognia.internal.Czx
    public void b(boolean z5, List list) {
        gzW.b((gzW) this.f42511a, (Function1) this.f42512b, (ArrayList) this.f42513c, (List) this.f42514d, z5, list);
    }
}
