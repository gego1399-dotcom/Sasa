package io.sentry.util;

import java.io.Writer;

/* loaded from: classes4.dex */
public final class d extends Writer {

    /* renamed from: a, reason: collision with root package name */
    public long f49595a = 0;

    public static int a(char c2) {
        if (c2 <= 127) {
            return 1;
        }
        return (c2 > 2047 && !Character.isSurrogate(c2)) ? 3 : 2;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            this.f49595a += a(cArr[i12]);
        }
    }

    @Override // java.io.Writer
    public final void write(int i10) {
        this.f49595a += a((char) i10);
    }

    @Override // java.io.Writer
    public final void write(String str, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            this.f49595a += a(str.charAt(i12));
        }
    }
}
