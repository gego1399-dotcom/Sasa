package io.sentry.internal.modules;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import za.i;

/* loaded from: classes4.dex */
public final class e extends c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f49170e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final Object f49171f;

    public e(List list, ILogger iLogger) {
        super(iLogger);
        this.f49171f = list;
    }

    @Override // io.sentry.internal.modules.c
    public final Map b() {
        switch (this.f49170e) {
            case 0:
                ILogger iLogger = this.f49166a;
                TreeMap treeMap = new TreeMap();
                try {
                    InputStream resourceAsStream = ((ClassLoader) this.f49171f).getResourceAsStream("sentry-external-modules.txt");
                    try {
                        if (resourceAsStream == null) {
                            iLogger.n(SentryLevel.INFO, "%s file was not found.", "sentry-external-modules.txt");
                            if (resourceAsStream != null) {
                                resourceAsStream.close();
                            }
                        } else {
                            TreeMap c2 = c(resourceAsStream);
                            resourceAsStream.close();
                            treeMap = c2;
                        }
                    } finally {
                    }
                } catch (IOException e10) {
                    iLogger.j(SentryLevel.INFO, "Access to resources failed.", e10);
                } catch (SecurityException e11) {
                    iLogger.j(SentryLevel.INFO, "Access to resources denied.", e11);
                }
                return treeMap;
            default:
                TreeMap treeMap2 = new TreeMap();
                Iterator it = ((List) this.f49171f).iterator();
                while (it.hasNext()) {
                    Map a2 = ((IModulesLoader) it.next()).a();
                    if (a2 != null) {
                        treeMap2.putAll(a2);
                    }
                }
                return treeMap2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ILogger iLogger) {
        super(iLogger);
        ClassLoader classLoader = e.class.getClassLoader();
        this.f49171f = i.j(classLoader);
    }
}
