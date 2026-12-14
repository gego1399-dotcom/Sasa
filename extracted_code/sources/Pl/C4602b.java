package pl;

import A.B;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: pl.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4602b implements InterfaceC4604d {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f54035a;

    public C4602b(InputStream input) {
        Intrinsics.d(input, "input");
        this.f54035a = input;
    }

    @Override // pl.InterfaceC4604d
    public final long U0(C4601a c4601a, long j10) {
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(B.l("byteCount (", j10, ") < 0").toString());
        }
        boolean z5 = false;
        try {
            C4607g g8 = c4601a.g(1);
            long read = this.f54035a.read(g8.f54047a, g8.f54049c, (int) Math.min(j10, r4.length - r5));
            int i10 = read == -1 ? 0 : (int) read;
            if (i10 == 1) {
                g8.f54049c += i10;
                c4601a.f54034c += i10;
                return read;
            }
            if (i10 < 0 || i10 > g8.a()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + i10 + ". Should be in 0.." + g8.a()).toString());
            }
            if (i10 != 0) {
                g8.f54049c += i10;
                c4601a.f54034c += i10;
                return read;
            }
            if (AbstractC4611k.c(g8)) {
                c4601a.d();
            }
            return read;
        } catch (AssertionError e10) {
            if (e10.getCause() != null) {
                String message = e10.getMessage();
                if (message != null ? StringsKt.w1(message, "getsockname failed", false) : false) {
                    z5 = true;
                }
            }
            if (z5) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f54035a.close();
    }

    public final String toString() {
        return "RawSource(" + this.f54035a + ')';
    }
}
