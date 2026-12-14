package io.sentry;

import com.adjust.sdk.Constants;
import io.sentry.protocol.SentryTransaction;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class V0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f48046d = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final W0 f48047a;

    /* renamed from: b, reason: collision with root package name */
    public final Callable f48048b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f48049c;

    public V0(W0 w02, byte[] bArr) {
        this.f48047a = w02;
        this.f48049c = bArr;
        this.f48048b = null;
    }

    public static void a(String str, long j10, long j11) {
        if (j10 > j11) {
            throw new io.sentry.exception.c(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", str, Long.valueOf(j10), Long.valueOf(j11)));
        }
    }

    public static V0 b(ISerializer iSerializer, io.sentry.clientreport.b bVar) {
        io.sentry.util.a.p(iSerializer, "ISerializer is required.");
        Rh.J j10 = new Rh.J(18, new de.w(5, iSerializer, bVar));
        return new V0(new W0(EnumC3853e1.resolve(bVar), new Q0(j10, 16), "application/json", null, null), new Q0(j10, 17));
    }

    public static V0 c(ProfileChunk profileChunk, ISerializer iSerializer) {
        File file = profileChunk.f47881l;
        if (file == null || !file.exists()) {
            throw new io.sentry.exception.c(A.B.m("Dropping perfetto profile chunk, because the trace file '", file != null ? file.getName() : "null", "' doesn't exist"));
        }
        AtomicReference atomicReference = new AtomicReference(null);
        Rh.J j10 = new Rh.J(18, new R0(iSerializer, profileChunk, atomicReference, file));
        return new V0(new W0(EnumC3853e1.ProfileChunk, -1, new Q0(j10, 4), profileChunk.f47880k, file.getName(), null, profileChunk.f47875f, null, new D4.j(3, atomicReference)), new Q0(j10, 5));
    }

    public static V0 d(ProfileChunk profileChunk, ISerializer iSerializer, IProfileConverter iProfileConverter) {
        File file = profileChunk.f47881l;
        Rh.J j10 = new Rh.J(18, new R0(file, profileChunk, iProfileConverter, iSerializer));
        return new V0(new W0(EnumC3853e1.ProfileChunk, new Q0(j10, 2), "application-json", file != null ? file.getName() : null, null, profileChunk.f47875f, null), new Q0(j10, 3));
    }

    public static V0 e(ISerializer iSerializer, Session session) {
        io.sentry.util.a.p(iSerializer, "ISerializer is required.");
        io.sentry.util.a.p(session, "Session is required.");
        final Rh.J j10 = new Rh.J(18, new Na.C(3, iSerializer, session));
        final int i10 = 0;
        final int i11 = 1;
        return new V0(new W0(EnumC3853e1.Session, new Callable() { // from class: io.sentry.T0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                switch (i10) {
                    case 0:
                        return Integer.valueOf(j10.c0().length);
                    default:
                        return j10.c0();
                }
            }
        }, "application/json", null, null), new Callable() { // from class: io.sentry.T0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                switch (i11) {
                    case 0:
                        return Integer.valueOf(j10.c0().length);
                    default:
                        return j10.c0();
                }
            }
        });
    }

    public static byte[] j(LinkedHashMap linkedHashMap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (linkedHashMap.size() | 128));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                byte[] bytes = ((String) entry.getKey()).getBytes(f48046d);
                int length = bytes.length;
                byteArrayOutputStream.write(-39);
                byteArrayOutputStream.write((byte) length);
                byteArrayOutputStream.write(bytes);
                byte[] bArr = (byte[]) entry.getValue();
                int length2 = bArr.length;
                byteArrayOutputStream.write(-58);
                byteArrayOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(length2).array());
                byteArrayOutputStream.write(bArr);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final io.sentry.clientreport.b f(ISerializer iSerializer) {
        W0 w02 = this.f48047a;
        if (w02 == null || w02.f48055e != EnumC3853e1.ClientReport) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(g()), f48046d));
        try {
            io.sentry.clientreport.b bVar = (io.sentry.clientreport.b) iSerializer.d(bufferedReader, io.sentry.clientreport.b.class);
            bufferedReader.close();
            return bVar;
        } catch (Throwable th2) {
            try {
                bufferedReader.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final byte[] g() {
        Callable callable;
        if (this.f48049c == null && (callable = this.f48048b) != null) {
            this.f48049c = (byte[]) callable.call();
        }
        return this.f48049c;
    }

    public final SentryEvent h(ISerializer iSerializer) {
        W0 w02 = this.f48047a;
        if (w02 == null || w02.f48055e != EnumC3853e1.Event) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(g()), f48046d));
        try {
            SentryEvent sentryEvent = (SentryEvent) iSerializer.d(bufferedReader, SentryEvent.class);
            bufferedReader.close();
            return sentryEvent;
        } catch (Throwable th2) {
            try {
                bufferedReader.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final SentryTransaction i(ISerializer iSerializer) {
        W0 w02 = this.f48047a;
        if (w02 == null || w02.f48055e != EnumC3853e1.Transaction) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(g()), f48046d));
        try {
            SentryTransaction sentryTransaction = (SentryTransaction) iSerializer.d(bufferedReader, SentryTransaction.class);
            bufferedReader.close();
            return sentryTransaction;
        } catch (Throwable th2) {
            try {
                bufferedReader.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public V0(W0 w02, Callable callable) {
        this.f48047a = w02;
        this.f48048b = callable;
        this.f48049c = null;
    }
}
