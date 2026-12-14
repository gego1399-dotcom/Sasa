package io.sentry.android.core.anr;

import B.W0;
import ie.i;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.tape.h;
import java.io.File;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class d implements AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    public final io.sentry.cache.tape.e f48319a;

    public d(SentryOptions sentryOptions, File file) {
        h hVar;
        ILogger logger = sentryOptions.getLogger();
        try {
            try {
                try {
                    hVar = new h(file, h.f(file, true), 120, true);
                } finally {
                }
            } catch (IOException unused) {
                if (!file.delete()) {
                    throw new IOException("Could not delete file");
                }
                try {
                    hVar = new h(file, h.f(file, true), 120, true);
                } finally {
                }
            }
        } catch (IOException e10) {
            logger.j(SentryLevel.ERROR, "Failed to create stacktrace queue", e10);
            hVar = null;
        }
        if (hVar == null) {
            this.f48319a = new io.sentry.cache.tape.b();
        } else {
            this.f48319a = new io.sentry.cache.tape.c(hVar, new i(1));
        }
    }

    public final void a(f fVar) {
        this.f48319a.f(fVar);
    }

    public final void b() {
        this.f48319a.clear();
    }

    public final W0 c() {
        return new W0(this.f48319a.R());
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f48319a.close();
    }
}
