package io.sentry.android.core;

/* loaded from: classes4.dex */
final class ApplicationNotResponding extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final Thread f48122a;

    public ApplicationNotResponding(String str) {
        super(str);
        this.f48122a = null;
    }

    public ApplicationNotResponding(String str, Thread thread) {
        super(str);
        io.sentry.util.a.p(thread, "Thread must be provided.");
        this.f48122a = thread;
        setStackTrace(thread.getStackTrace());
    }
}
