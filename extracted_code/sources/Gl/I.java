package Gl;

import Vl.C1019j;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class I implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final D f5852a;

    /* renamed from: b, reason: collision with root package name */
    public final B f5853b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5854c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5855d;

    /* renamed from: e, reason: collision with root package name */
    public final C0419p f5856e;

    /* renamed from: f, reason: collision with root package name */
    public final r f5857f;

    /* renamed from: g, reason: collision with root package name */
    public final L f5858g;

    /* renamed from: h, reason: collision with root package name */
    public final I f5859h;

    /* renamed from: i, reason: collision with root package name */
    public final I f5860i;

    /* renamed from: j, reason: collision with root package name */
    public final I f5861j;

    /* renamed from: k, reason: collision with root package name */
    public final long f5862k;

    /* renamed from: l, reason: collision with root package name */
    public final long f5863l;
    public final Kl.e m;
    public C0406c n;

    public I(D request, B protocol, String message, int i10, C0419p c0419p, r rVar, L l10, I i11, I i12, I i13, long j10, long j11, Kl.e eVar) {
        Intrinsics.d(request, "request");
        Intrinsics.d(protocol, "protocol");
        Intrinsics.d(message, "message");
        this.f5852a = request;
        this.f5853b = protocol;
        this.f5854c = message;
        this.f5855d = i10;
        this.f5856e = c0419p;
        this.f5857f = rVar;
        this.f5858g = l10;
        this.f5859h = i11;
        this.f5860i = i12;
        this.f5861j = i13;
        this.f5862k = j10;
        this.f5863l = j11;
        this.m = eVar;
    }

    public static String a(I i10, String str) {
        i10.getClass();
        String f6 = i10.f5857f.f(str);
        if (f6 == null) {
            return null;
        }
        return f6;
    }

    public final boolean b() {
        int i10 = this.f5855d;
        return 200 <= i10 && i10 < 300;
    }

    public final H c() {
        H h6 = new H();
        h6.f5840a = this.f5852a;
        h6.f5841b = this.f5853b;
        h6.f5842c = this.f5855d;
        h6.f5843d = this.f5854c;
        h6.f5844e = this.f5856e;
        h6.f5845f = this.f5857f.r();
        h6.f5846g = this.f5858g;
        h6.f5847h = this.f5859h;
        h6.f5848i = this.f5860i;
        h6.f5849j = this.f5861j;
        h6.f5850k = this.f5862k;
        h6.f5851l = this.f5863l;
        h6.m = this.m;
        return h6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        L l10 = this.f5858g;
        if (l10 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        l10.close();
    }

    public final K d() {
        L l10 = this.f5858g;
        Intrinsics.checkNotNull(l10);
        Vl.E peek = l10.c().peek();
        C1019j c1019j = new C1019j();
        peek.request(SentryOptions.MAX_EVENT_SIZE_BYTES);
        long min = Math.min(SentryOptions.MAX_EVENT_SIZE_BYTES, peek.f17114b.f17162b);
        while (min > 0) {
            long J1 = peek.J1(c1019j, min);
            if (J1 == -1) {
                throw new EOFException();
            }
            min -= J1;
        }
        return new K(l10.b(), c1019j.f17162b, c1019j, 0);
    }

    public final String toString() {
        return "Response{protocol=" + this.f5853b + ", code=" + this.f5855d + ", message=" + this.f5854c + ", url=" + this.f5852a.f5829a + '}';
    }
}
