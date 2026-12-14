package io.sentry;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;

/* renamed from: io.sentry.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3883s implements IEnvelopeReader {

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f49519b = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final ISerializer f49520a;

    public C3883s(ISerializer iSerializer) {
        this.f49520a = iSerializer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00aa, code lost:
    
        r13 = new io.sentry.SentryEnvelope(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00af, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b2, code lost:
    
        return r13;
     */
    @Override // io.sentry.IEnvelopeReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.SentryEnvelope a(java.io.InputStream r13) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C3883s.a(java.io.InputStream):io.sentry.SentryEnvelope");
    }
}
