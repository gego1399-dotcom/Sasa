package io.sentry.cache;

import B5.K;
import com.adjust.sdk.Constants;
import io.sentry.ISerializer;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.V0;
import io.sentry.util.LazyEvaluator;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f49015e = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f49016a;

    /* renamed from: b, reason: collision with root package name */
    public final LazyEvaluator f49017b = new LazyEvaluator(new K(23, this));

    /* renamed from: c, reason: collision with root package name */
    public final Wd.a f49018c;

    /* renamed from: d, reason: collision with root package name */
    public final int f49019d;

    public a(SentryOptions sentryOptions, String str, int i10) {
        this.f49016a = sentryOptions;
        this.f49018c = new Wd.a(str);
        this.f49019d = i10;
    }

    public final SentryEnvelope f(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                SentryEnvelope a2 = ((ISerializer) this.f49017b.a()).a(bufferedInputStream);
                bufferedInputStream.close();
                return a2;
            } finally {
            }
        } catch (IOException e10) {
            this.f49016a.getLogger().j(SentryLevel.ERROR, "Failed to deserialize the envelope.", e10);
            return null;
        }
    }

    public final Session n(V0 v02) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(v02.g()), f49015e));
            try {
                Session session = (Session) ((ISerializer) this.f49017b.a()).d(bufferedReader, Session.class);
                bufferedReader.close();
                return session;
            } finally {
            }
        } catch (Throwable th2) {
            this.f49016a.getLogger().j(SentryLevel.ERROR, "Failed to deserialize the session.", th2);
            return null;
        }
    }
}
