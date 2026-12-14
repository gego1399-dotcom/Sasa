package io.sentry;

import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.Map;

/* renamed from: io.sentry.l0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3870l0 implements ISerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C3870l0 f49190a = new C3870l0();

    @Override // io.sentry.ISerializer
    public final SentryEnvelope a(BufferedInputStream bufferedInputStream) {
        return null;
    }

    @Override // io.sentry.ISerializer
    public final void b(Object obj, Writer writer) {
    }

    @Override // io.sentry.ISerializer
    public final void c(SentryEnvelope sentryEnvelope, OutputStream outputStream) {
    }

    @Override // io.sentry.ISerializer
    public final Object d(Reader reader, Class cls) {
        return null;
    }

    @Override // io.sentry.ISerializer
    public final String e(Map map) {
        return "";
    }
}
