package io.sentry;

import androidx.appcompat.widget.C1243n0;
import java.io.Reader;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class JsonObjectReader implements ObjectReader {

    /* renamed from: a, reason: collision with root package name */
    public final io.sentry.vendor.gson.stream.a f47844a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f47845b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public int f47846c = 0;

    public JsonObjectReader(Reader reader) {
        this.f47844a = new io.sentry.vendor.gson.stream.a(reader);
    }

    @Override // io.sentry.ObjectReader
    public final Object C0(ILogger iLogger, E e10) {
        if (this.f47844a.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return e10.deserialize(this, iLogger);
        }
        d();
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final void D() {
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        int i10 = aVar.f49662h;
        if (i10 == 0) {
            i10 = aVar.b();
        }
        if (i10 != 1) {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + aVar.peek() + aVar.e());
        }
        aVar.i(3);
        aVar.f49662h = 0;
        b();
        this.f47846c++;
    }

    @Override // io.sentry.ObjectReader
    public final void E(boolean z5) {
        this.f47844a.f49656b = z5;
    }

    @Override // io.sentry.ObjectReader
    public final void F() {
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        int i10 = aVar.f49662h;
        if (i10 == 0) {
            i10 = aVar.b();
        }
        if (i10 != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + aVar.peek() + aVar.e());
        }
        int i11 = aVar.m;
        int i12 = i11 - 1;
        aVar.m = i12;
        aVar.n[i12] = null;
        int[] iArr = aVar.f49667o;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        aVar.f49662h = 0;
        this.f47846c--;
    }

    @Override // io.sentry.ObjectReader
    public final void I0() {
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        int i10 = aVar.f49662h;
        if (i10 == 0) {
            i10 = aVar.b();
        }
        if (i10 != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + aVar.peek() + aVar.e());
        }
        int i11 = aVar.m;
        aVar.m = i11 - 1;
        int[] iArr = aVar.f49667o;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        aVar.f49662h = 0;
        this.f47846c--;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:65:0x009d. Please report as an issue. */
    @Override // io.sentry.ObjectReader
    public final void N() {
        io.sentry.vendor.gson.stream.a aVar;
        int i10 = 0;
        do {
            aVar = this.f47844a;
            int i11 = aVar.f49662h;
            if (i11 == 0) {
                i11 = aVar.b();
            }
            if (i11 == 3) {
                aVar.i(1);
            } else if (i11 == 1) {
                aVar.i(3);
            } else {
                if (i11 == 4) {
                    aVar.m--;
                } else if (i11 == 2) {
                    aVar.m--;
                } else {
                    if (i11 == 14 || i11 == 10) {
                        do {
                            int i12 = 0;
                            while (true) {
                                int i13 = aVar.f49658d + i12;
                                if (i13 < aVar.f49659e) {
                                    char c2 = aVar.f49657c[i13];
                                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                                        if (c2 != '#') {
                                            if (c2 != ',') {
                                                if (c2 != '/' && c2 != '=') {
                                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                                        if (c2 != ';') {
                                                            switch (c2) {
                                                                case '[':
                                                                case ']':
                                                                    break;
                                                                case '\\':
                                                                    break;
                                                                default:
                                                                    i12++;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    aVar.f49658d = i13;
                                }
                            }
                            aVar.a();
                            aVar.f49658d += i12;
                        } while (aVar.c(1));
                    } else if (i11 == 8 || i11 == 12) {
                        aVar.k('\'');
                    } else if (i11 == 9 || i11 == 13) {
                        aVar.k('\"');
                    } else if (i11 == 16) {
                        aVar.f49658d += aVar.f49664j;
                    }
                    aVar.f49662h = 0;
                }
                i10--;
                aVar.f49662h = 0;
            }
            i10++;
            aVar.f49662h = 0;
        } while (i10 != 0);
        int[] iArr = aVar.f49667o;
        int i14 = aVar.m - 1;
        iArr[i14] = iArr[i14] + 1;
        aVar.n[i14] = "null";
        b();
    }

    @Override // io.sentry.ObjectReader
    public final void N0() {
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        int i10 = aVar.f49662h;
        if (i10 == 0) {
            i10 = aVar.b();
        }
        if (i10 != 3) {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + aVar.peek() + aVar.e());
        }
        aVar.i(1);
        aVar.f49667o[aVar.m - 1] = 0;
        aVar.f49662h = 0;
        b();
        this.f47846c++;
    }

    @Override // io.sentry.ObjectReader
    public final void P(ILogger iLogger, AbstractMap abstractMap, String str) {
        N n;
        N n3 = null;
        try {
            try {
                n = new N(this.f47846c, this.f47844a.peek());
                this.f47845b.addLast(n);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            abstractMap.put(str, W1());
            a(n);
        } catch (Exception e11) {
            e = e11;
            n3 = n;
            iLogger.h(SentryLevel.ERROR, e, "Error deserializing unknown key: %s", str);
            if (n3 != null) {
                try {
                    e(n3);
                } catch (Exception e12) {
                    iLogger.j(SentryLevel.ERROR, "Stream unrecoverable after unknown key deserialization failure.", e12);
                }
            }
            a(n3);
        } catch (Throwable th3) {
            th = th3;
            n3 = n;
            a(n3);
            throw th;
        }
    }

    @Override // io.sentry.ObjectReader
    public final Float S1() {
        if (this.f47844a.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Float.valueOf(nextFloat());
        }
        d();
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final TimeZone U(ILogger iLogger) {
        if (this.f47844a.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            d();
            return null;
        }
        try {
            return TimeZone.getTimeZone(W0());
        } catch (Exception e10) {
            iLogger.j(SentryLevel.ERROR, "Error when deserializing TimeZone", e10);
            return null;
        }
    }

    @Override // io.sentry.ObjectReader
    public final String W0() {
        String str;
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        int i10 = aVar.f49662h;
        if (i10 == 0) {
            i10 = aVar.b();
        }
        if (i10 == 10) {
            str = aVar.h();
        } else if (i10 == 8) {
            str = aVar.g('\'');
        } else if (i10 == 9) {
            str = aVar.g('\"');
        } else if (i10 == 11) {
            str = aVar.f49665k;
            aVar.f49665k = null;
        } else if (i10 == 15) {
            str = Long.toString(aVar.f49663i);
        } else {
            if (i10 != 16) {
                throw new IllegalStateException("Expected a string but was " + aVar.peek() + aVar.e());
            }
            str = new String(aVar.f49657c, aVar.f49658d, aVar.f49664j);
            aVar.f49658d += aVar.f49664j;
        }
        aVar.f49662h = 0;
        int[] iArr = aVar.f49667o;
        int i11 = aVar.m - 1;
        iArr[i11] = iArr[i11] + 1;
        b();
        return str;
    }

    @Override // io.sentry.ObjectReader
    public final Object W1() {
        Gl.q qVar = new Gl.q(2);
        boolean z5 = false;
        while (!z5) {
            int[] iArr = G.f47825a;
            io.sentry.vendor.gson.stream.a aVar = this.f47844a;
            int i10 = iArr[aVar.peek().ordinal()];
            ArrayList arrayList = qVar.f5970a;
            switch (i10) {
                case 1:
                    N0();
                    arrayList.add(new J());
                    break;
                case 2:
                    I0();
                    z5 = qVar.f();
                    break;
                case 3:
                    D();
                    arrayList.add(new K());
                    break;
                case 4:
                    F();
                    z5 = qVar.f();
                    break;
                case 5:
                    arrayList.add(new L(aVar.l0()));
                    break;
                case 6:
                    final int i11 = 0;
                    z5 = qVar.g(new H(this) { // from class: io.sentry.F

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ JsonObjectReader f47820b;

                        {
                            this.f47820b = this;
                        }

                        @Override // io.sentry.H
                        public final Object c() {
                            switch (i11) {
                                case 0:
                                    return this.f47820b.W0();
                                default:
                                    return Boolean.valueOf(this.f47820b.c());
                            }
                        }
                    });
                    break;
                case 7:
                    z5 = qVar.g(new Ca.c(8, qVar, this));
                    break;
                case 8:
                    final int i12 = 1;
                    z5 = qVar.g(new H(this) { // from class: io.sentry.F

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ JsonObjectReader f47820b;

                        {
                            this.f47820b = this;
                        }

                        @Override // io.sentry.H
                        public final Object c() {
                            switch (i12) {
                                case 0:
                                    return this.f47820b.W0();
                                default:
                                    return Boolean.valueOf(this.f47820b.c());
                            }
                        }
                    });
                    break;
                case 9:
                    d();
                    z5 = qVar.g(new C1243n0(17));
                    break;
                case 10:
                    z5 = true;
                    break;
            }
        }
        I e10 = qVar.e();
        if (e10 != null) {
            return e10.getValue();
        }
        return null;
    }

    public final void a(N n) {
        if (n == null) {
            return;
        }
        ArrayDeque arrayDeque = this.f47845b;
        if (arrayDeque.isEmpty() || arrayDeque.peekLast() != n) {
            arrayDeque.remove(n);
        } else {
            arrayDeque.removeLast();
        }
    }

    public final void b() {
        N n = (N) this.f47845b.peekLast();
        if (n != null) {
            n.f47862c = true;
        }
    }

    public final boolean c() {
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        int i10 = aVar.f49662h;
        if (i10 == 0) {
            i10 = aVar.b();
        }
        boolean z5 = false;
        if (i10 == 5) {
            aVar.f49662h = 0;
            int[] iArr = aVar.f49667o;
            int i11 = aVar.m - 1;
            iArr[i11] = iArr[i11] + 1;
            z5 = true;
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("Expected a boolean but was " + aVar.peek() + aVar.e());
            }
            aVar.f49662h = 0;
            int[] iArr2 = aVar.f49667o;
            int i12 = aVar.m - 1;
            iArr2[i12] = iArr2[i12] + 1;
        }
        b();
        return z5;
    }

    @Override // io.sentry.ObjectReader
    public final Integer c1() {
        if (this.f47844a.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Integer.valueOf(nextInt());
        }
        d();
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f47844a.close();
    }

    public final void d() {
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        int i10 = aVar.f49662h;
        if (i10 == 0) {
            i10 = aVar.b();
        }
        if (i10 != 7) {
            throw new IllegalStateException("Expected null but was " + aVar.peek() + aVar.e());
        }
        aVar.f49662h = 0;
        int[] iArr = aVar.f49667o;
        int i11 = aVar.m - 1;
        iArr[i11] = iArr[i11] + 1;
        b();
    }

    public final void e(N n) {
        io.sentry.vendor.gson.stream.a aVar;
        while (true) {
            int i10 = this.f47846c;
            int i11 = n.f47860a;
            aVar = this.f47844a;
            if (i10 <= i11) {
                break;
            }
            io.sentry.vendor.gson.stream.b peek = aVar.peek();
            if (peek == io.sentry.vendor.gson.stream.b.END_OBJECT) {
                F();
            } else if (peek == io.sentry.vendor.gson.stream.b.END_ARRAY) {
                I0();
            } else {
                N();
            }
        }
        if (n.f47862c || aVar.peek() != n.f47861b) {
            return;
        }
        N();
    }

    @Override // io.sentry.ObjectReader
    public final ArrayList f2(ILogger iLogger, E e10) {
        boolean z5;
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        if (aVar.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            d();
            return null;
        }
        N0();
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (!aVar.hasNext()) {
                break;
            }
            N n = new N(this.f47846c, aVar.peek());
            this.f47845b.addLast(n);
            try {
                try {
                    arrayList.add(e10.deserialize(this, iLogger));
                } catch (Exception e11) {
                    iLogger.j(SentryLevel.WARNING, "Failed to deserialize object in list.", e11);
                    try {
                        e(n);
                        z5 = true;
                    } catch (Exception e12) {
                        iLogger.j(SentryLevel.ERROR, "Stream unrecoverable, aborting list deserialization.", e12);
                        z5 = false;
                    }
                    if (!z5) {
                        a(n);
                        break;
                    }
                }
                a(n);
            } catch (Throwable th2) {
                a(n);
                throw th2;
            }
        }
        I0();
        return arrayList;
    }

    @Override // io.sentry.ObjectReader
    public final boolean hasNext() {
        return this.f47844a.hasNext();
    }

    @Override // io.sentry.ObjectReader
    public final Long i1() {
        if (this.f47844a.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Long.valueOf(nextLong());
        }
        d();
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final Double k0() {
        if (this.f47844a.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Double.valueOf(nextDouble());
        }
        d();
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final String l0() {
        return this.f47844a.l0();
    }

    @Override // io.sentry.ObjectReader
    public final double nextDouble() {
        double nextDouble = this.f47844a.nextDouble();
        b();
        return nextDouble;
    }

    @Override // io.sentry.ObjectReader
    public final float nextFloat() {
        double nextDouble = this.f47844a.nextDouble();
        b();
        return (float) nextDouble;
    }

    @Override // io.sentry.ObjectReader
    public final int nextInt() {
        int parseInt;
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        int i10 = aVar.f49662h;
        if (i10 == 0) {
            i10 = aVar.b();
        }
        if (i10 == 15) {
            long j10 = aVar.f49663i;
            parseInt = (int) j10;
            if (j10 != parseInt) {
                throw new NumberFormatException("Expected an int but was " + aVar.f49663i + aVar.e());
            }
            aVar.f49662h = 0;
            int[] iArr = aVar.f49667o;
            int i11 = aVar.m - 1;
            iArr[i11] = iArr[i11] + 1;
        } else {
            if (i10 == 16) {
                aVar.f49665k = new String(aVar.f49657c, aVar.f49658d, aVar.f49664j);
                aVar.f49658d += aVar.f49664j;
            } else {
                if (i10 != 8 && i10 != 9 && i10 != 10) {
                    throw new IllegalStateException("Expected an int but was " + aVar.peek() + aVar.e());
                }
                if (i10 == 10) {
                    aVar.f49665k = aVar.h();
                } else {
                    aVar.f49665k = aVar.g(i10 == 8 ? '\'' : '\"');
                }
                try {
                    parseInt = Integer.parseInt(aVar.f49665k);
                    aVar.f49662h = 0;
                    int[] iArr2 = aVar.f49667o;
                    int i12 = aVar.m - 1;
                    iArr2[i12] = iArr2[i12] + 1;
                } catch (NumberFormatException unused) {
                }
            }
            aVar.f49662h = 11;
            double parseDouble = Double.parseDouble(aVar.f49665k);
            parseInt = (int) parseDouble;
            if (parseInt != parseDouble) {
                throw new NumberFormatException("Expected an int but was " + aVar.f49665k + aVar.e());
            }
            aVar.f49665k = null;
            aVar.f49662h = 0;
            int[] iArr3 = aVar.f49667o;
            int i13 = aVar.m - 1;
            iArr3[i13] = iArr3[i13] + 1;
        }
        b();
        return parseInt;
    }

    @Override // io.sentry.ObjectReader
    public final long nextLong() {
        long j10;
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        int i10 = aVar.f49662h;
        if (i10 == 0) {
            i10 = aVar.b();
        }
        if (i10 == 15) {
            aVar.f49662h = 0;
            int[] iArr = aVar.f49667o;
            int i11 = aVar.m - 1;
            iArr[i11] = iArr[i11] + 1;
            j10 = aVar.f49663i;
        } else {
            if (i10 == 16) {
                aVar.f49665k = new String(aVar.f49657c, aVar.f49658d, aVar.f49664j);
                aVar.f49658d += aVar.f49664j;
            } else {
                if (i10 != 8 && i10 != 9 && i10 != 10) {
                    throw new IllegalStateException("Expected a long but was " + aVar.peek() + aVar.e());
                }
                if (i10 == 10) {
                    aVar.f49665k = aVar.h();
                } else {
                    aVar.f49665k = aVar.g(i10 == 8 ? '\'' : '\"');
                }
                try {
                    long parseLong = Long.parseLong(aVar.f49665k);
                    aVar.f49662h = 0;
                    int[] iArr2 = aVar.f49667o;
                    int i12 = aVar.m - 1;
                    iArr2[i12] = iArr2[i12] + 1;
                    j10 = parseLong;
                } catch (NumberFormatException unused) {
                }
            }
            aVar.f49662h = 11;
            double parseDouble = Double.parseDouble(aVar.f49665k);
            long j11 = (long) parseDouble;
            if (j11 != parseDouble) {
                throw new NumberFormatException("Expected a long but was " + aVar.f49665k + aVar.e());
            }
            aVar.f49665k = null;
            aVar.f49662h = 0;
            int[] iArr3 = aVar.f49667o;
            int i13 = aVar.m - 1;
            iArr3[i13] = iArr3[i13] + 1;
            j10 = j11;
        }
        b();
        return j10;
    }

    @Override // io.sentry.ObjectReader
    public final io.sentry.vendor.gson.stream.b peek() {
        return this.f47844a.peek();
    }

    @Override // io.sentry.ObjectReader
    public final Date q0(ILogger iLogger) {
        if (this.f47844a.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return ObjectReader.J0(W0(), iLogger);
        }
        d();
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final String q1() {
        if (this.f47844a.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return W0();
        }
        d();
        return null;
    }

    @Override // io.sentry.ObjectReader
    public final HashMap t1(ILogger iLogger, E e10) {
        boolean z5;
        io.sentry.vendor.gson.stream.a aVar = this.f47844a;
        if (aVar.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            d();
            return null;
        }
        D();
        HashMap hashMap = new HashMap();
        if (aVar.hasNext()) {
            while (true) {
                String l02 = aVar.l0();
                N n = new N(this.f47846c, aVar.peek());
                this.f47845b.addLast(n);
                try {
                    try {
                        hashMap.put(l02, e10.deserialize(this, iLogger));
                    } catch (Exception e11) {
                        iLogger.j(SentryLevel.WARNING, "Failed to deserialize object in map.", e11);
                        try {
                            e(n);
                            z5 = true;
                        } catch (Exception e12) {
                            iLogger.j(SentryLevel.ERROR, "Stream unrecoverable, aborting map deserialization.", e12);
                            z5 = false;
                        }
                        if (!z5) {
                            a(n);
                            break;
                        }
                    }
                    a(n);
                    if (aVar.peek() != io.sentry.vendor.gson.stream.b.BEGIN_OBJECT && aVar.peek() != io.sentry.vendor.gson.stream.b.NAME) {
                        break;
                    }
                } catch (Throwable th2) {
                    a(n);
                    throw th2;
                }
            }
        }
        F();
        return hashMap;
    }

    @Override // io.sentry.ObjectReader
    public final Boolean u0() {
        if (this.f47844a.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Boolean.valueOf(c());
        }
        d();
        return null;
    }
}
