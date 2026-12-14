package io.sentry.vendor.gson.stream;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class c implements Closeable, Flushable {

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f49668i = new String[128];

    /* renamed from: a, reason: collision with root package name */
    public final Writer f49669a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f49670b;

    /* renamed from: c, reason: collision with root package name */
    public int f49671c;

    /* renamed from: d, reason: collision with root package name */
    public String f49672d;

    /* renamed from: e, reason: collision with root package name */
    public String f49673e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f49674f;

    /* renamed from: g, reason: collision with root package name */
    public String f49675g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f49676h;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f49668i[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f49668i;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        int[] iArr = new int[8];
        this.f49670b = iArr;
        this.f49671c = 0;
        if (iArr.length == 0) {
            this.f49670b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f49670b;
        int i10 = this.f49671c;
        this.f49671c = i10 + 1;
        iArr2[i10] = 6;
        this.f49673e = ":";
        this.f49676h = true;
        this.f49669a = writer;
    }

    public final void a() {
        int e10 = e();
        if (e10 == 1) {
            this.f49670b[this.f49671c - 1] = 2;
            c();
            return;
        }
        Writer writer = this.f49669a;
        if (e10 == 2) {
            writer.append(',');
            c();
        } else {
            if (e10 == 4) {
                writer.append((CharSequence) this.f49673e);
                this.f49670b[this.f49671c - 1] = 5;
                return;
            }
            if (e10 != 6) {
                if (e10 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f49674f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f49670b[this.f49671c - 1] = 7;
        }
    }

    public final void b(char c2, int i10, int i11) {
        int e10 = e();
        if (e10 != i11 && e10 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f49675g != null) {
            throw new IllegalStateException("Dangling name: " + this.f49675g);
        }
        this.f49671c--;
        if (e10 == i11) {
            c();
        }
        this.f49669a.write(c2);
    }

    public final void c() {
        if (this.f49672d == null) {
            return;
        }
        Writer writer = this.f49669a;
        writer.write(10);
        int i10 = this.f49671c;
        for (int i11 = 1; i11 < i10; i11++) {
            writer.write(this.f49672d);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f49669a.close();
        int i10 = this.f49671c;
        if (i10 > 1 || (i10 == 1 && this.f49670b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f49671c = 0;
    }

    public final void d() {
        if (this.f49675g != null) {
            if (!this.f49676h) {
                this.f49675g = null;
                return;
            }
            g();
        }
        a();
        this.f49669a.write("null");
    }

    public final int e() {
        int i10 = this.f49671c;
        if (i10 != 0) {
            return this.f49670b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.String r8) {
        /*
            r7 = this;
            java.io.Writer r0 = r7.f49669a
            r1 = 34
            r0.write(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L3a
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L1e
            java.lang.String[] r6 = io.sentry.vendor.gson.stream.c.f49668i
            r5 = r6[r5]
            if (r5 != 0) goto L2b
            goto L37
        L1e:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L25
            java.lang.String r5 = "\\u2028"
            goto L2b
        L25:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L37
            java.lang.String r5 = "\\u2029"
        L2b:
            if (r4 >= r3) goto L32
            int r6 = r3 - r4
            r0.write(r8, r4, r6)
        L32:
            r0.write(r5)
            int r4 = r3 + 1
        L37:
            int r3 = r3 + 1
            goto Ld
        L3a:
            if (r4 >= r2) goto L40
            int r2 = r2 - r4
            r0.write(r8, r4, r2)
        L40:
            r0.write(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.c.f(java.lang.String):void");
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f49671c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f49669a.flush();
    }

    public final void g() {
        if (this.f49675g != null) {
            int e10 = e();
            if (e10 == 5) {
                this.f49669a.write(44);
            } else if (e10 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            c();
            this.f49670b[this.f49671c - 1] = 4;
            f(this.f49675g);
            this.f49675g = null;
        }
    }
}
