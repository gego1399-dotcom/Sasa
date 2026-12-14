package Qe;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class b implements Closeable, Flushable {

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f12887j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f12888k = new String[128];

    /* renamed from: l, reason: collision with root package name */
    public static final String[] f12889l;

    /* renamed from: a, reason: collision with root package name */
    public final Writer f12890a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f12891b;

    /* renamed from: c, reason: collision with root package name */
    public int f12892c;

    /* renamed from: d, reason: collision with root package name */
    public String f12893d;

    /* renamed from: e, reason: collision with root package name */
    public String f12894e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f12895f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f12896g;

    /* renamed from: h, reason: collision with root package name */
    public String f12897h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12898i;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f12888k[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f12888k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f12889l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public b(Writer writer) {
        int[] iArr = new int[32];
        this.f12891b = iArr;
        this.f12892c = 0;
        if (iArr.length == 0) {
            this.f12891b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f12891b;
        int i10 = this.f12892c;
        this.f12892c = i10 + 1;
        iArr2[i10] = 6;
        this.f12894e = ":";
        this.f12898i = true;
        Objects.requireNonNull(writer, "out == null");
        this.f12890a = writer;
    }

    public void D() {
        o();
        a();
        int i10 = this.f12892c;
        int[] iArr = this.f12891b;
        if (i10 == iArr.length) {
            this.f12891b = Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = this.f12891b;
        int i11 = this.f12892c;
        this.f12892c = i11 + 1;
        iArr2[i11] = 3;
        this.f12890a.write(123);
    }

    public void F() {
        b('}', 3, 5);
    }

    public void I0() {
        b(']', 1, 2);
    }

    public void N0() {
        o();
        a();
        int i10 = this.f12892c;
        int[] iArr = this.f12891b;
        if (i10 == iArr.length) {
            this.f12891b = Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = this.f12891b;
        int i11 = this.f12892c;
        this.f12892c = i11 + 1;
        iArr2[i11] = 1;
        this.f12890a.write(91);
    }

    public final void a() {
        int f6 = f();
        if (f6 == 1) {
            this.f12891b[this.f12892c - 1] = 2;
            d();
            return;
        }
        Writer writer = this.f12890a;
        if (f6 == 2) {
            writer.append(',');
            d();
        } else {
            if (f6 == 4) {
                writer.append((CharSequence) this.f12894e);
                this.f12891b[this.f12892c - 1] = 5;
                return;
            }
            if (f6 != 6) {
                if (f6 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f12895f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f12891b[this.f12892c - 1] = 7;
        }
    }

    public final void b(char c2, int i10, int i11) {
        int f6 = f();
        if (f6 != i11 && f6 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f12897h != null) {
            throw new IllegalStateException("Dangling name: " + this.f12897h);
        }
        this.f12892c--;
        if (f6 == i11) {
            d();
        }
        this.f12890a.write(c2);
    }

    public void c(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f12897h != null) {
            throw new IllegalStateException();
        }
        if (this.f12892c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f12897h = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12890a.close();
        int i10 = this.f12892c;
        if (i10 > 1 || (i10 == 1 && this.f12891b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f12892c = 0;
    }

    public final void d() {
        if (this.f12893d == null) {
            return;
        }
        Writer writer = this.f12890a;
        writer.write(10);
        int i10 = this.f12892c;
        for (int i11 = 1; i11 < i10; i11++) {
            writer.write(this.f12893d);
        }
    }

    public b e() {
        if (this.f12897h != null) {
            if (!this.f12898i) {
                this.f12897h = null;
                return this;
            }
            o();
        }
        a();
        this.f12890a.write("null");
        return this;
    }

    public final int f() {
        int i10 = this.f12892c;
        if (i10 != 0) {
            return this.f12891b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f12892c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f12890a.flush();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.f12896g
            if (r0 == 0) goto L7
            java.lang.String[] r0 = Qe.b.f12889l
            goto L9
        L7:
            java.lang.String[] r0 = Qe.b.f12888k
        L9:
            java.io.Writer r1 = r8.f12890a
            r2 = 34
            r1.write(r2)
            int r3 = r9.length()
            r4 = 0
            r5 = r4
        L16:
            if (r4 >= r3) goto L41
            char r6 = r9.charAt(r4)
            r7 = 128(0x80, float:1.794E-43)
            if (r6 >= r7) goto L25
            r6 = r0[r6]
            if (r6 != 0) goto L32
            goto L3e
        L25:
            r7 = 8232(0x2028, float:1.1535E-41)
            if (r6 != r7) goto L2c
            java.lang.String r6 = "\\u2028"
            goto L32
        L2c:
            r7 = 8233(0x2029, float:1.1537E-41)
            if (r6 != r7) goto L3e
            java.lang.String r6 = "\\u2029"
        L32:
            if (r5 >= r4) goto L39
            int r7 = r4 - r5
            r1.write(r9, r5, r7)
        L39:
            r1.write(r6)
            int r5 = r4 + 1
        L3e:
            int r4 = r4 + 1
            goto L16
        L41:
            if (r5 >= r3) goto L47
            int r3 = r3 - r5
            r1.write(r9, r5, r3)
        L47:
            r1.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Qe.b.g(java.lang.String):void");
    }

    public void h(double d7) {
        o();
        if (this.f12895f || !(Double.isNaN(d7) || Double.isInfinite(d7))) {
            a();
            this.f12890a.append((CharSequence) Double.toString(d7));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d7);
        }
    }

    public void i(long j10) {
        o();
        a();
        this.f12890a.write(Long.toString(j10));
    }

    public void j(Boolean bool) {
        if (bool == null) {
            e();
            return;
        }
        o();
        a();
        this.f12890a.write(bool.booleanValue() ? "true" : "false");
    }

    public void k(Number number) {
        if (number == null) {
            e();
            return;
        }
        o();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !f12887j.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f12895f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
        }
        a();
        this.f12890a.append((CharSequence) obj);
    }

    public void l(String str) {
        if (str == null) {
            e();
            return;
        }
        o();
        a();
        g(str);
    }

    public void m(boolean z5) {
        o();
        a();
        this.f12890a.write(z5 ? "true" : "false");
    }

    public final void o() {
        if (this.f12897h != null) {
            int f6 = f();
            if (f6 == 5) {
                this.f12890a.write(44);
            } else if (f6 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            d();
            this.f12891b[this.f12892c - 1] = 4;
            g(this.f12897h);
            this.f12897h = null;
        }
    }
}
