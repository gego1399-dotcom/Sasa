package Ig;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class D extends E {

    /* renamed from: j, reason: collision with root package name */
    public Object[] f7949j;

    /* renamed from: k, reason: collision with root package name */
    public String f7950k;

    @Override // Ig.E
    public final E a() {
        if (this.f7958h) {
            throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + f());
        }
        int i10 = this.f7951a;
        int i11 = this.f7959i;
        if (i10 == i11 && this.f7952b[i10 - 1] == 1) {
            this.f7959i = ~i11;
            return this;
        }
        c();
        ArrayList arrayList = new ArrayList();
        u(arrayList);
        Object[] objArr = this.f7949j;
        int i12 = this.f7951a;
        objArr[i12] = arrayList;
        this.f7954d[i12] = 0;
        j(1);
        return this;
    }

    @Override // Ig.E
    public final E b() {
        if (this.f7958h) {
            throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + f());
        }
        int i10 = this.f7951a;
        int i11 = this.f7959i;
        if (i10 == i11 && this.f7952b[i10 - 1] == 3) {
            this.f7959i = ~i11;
            return this;
        }
        c();
        I i12 = new I();
        u(i12);
        this.f7949j[this.f7951a] = i12;
        j(3);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = this.f7951a;
        if (i10 > 1 || (i10 == 1 && this.f7952b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f7951a = 0;
    }

    @Override // Ig.E
    public final E d() {
        if (i() != 1) {
            throw new IllegalStateException("Nesting problem.");
        }
        int i10 = this.f7951a;
        int i11 = this.f7959i;
        if (i10 == (~i11)) {
            this.f7959i = ~i11;
            return this;
        }
        int i12 = i10 - 1;
        this.f7951a = i12;
        this.f7949j[i12] = null;
        int[] iArr = this.f7954d;
        int i13 = i10 - 2;
        iArr[i13] = iArr[i13] + 1;
        return this;
    }

    @Override // Ig.E
    public final E e() {
        if (i() != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f7950k != null) {
            throw new IllegalStateException("Dangling name: " + this.f7950k);
        }
        int i10 = this.f7951a;
        int i11 = this.f7959i;
        if (i10 == (~i11)) {
            this.f7959i = ~i11;
            return this;
        }
        this.f7958h = false;
        int i12 = i10 - 1;
        this.f7951a = i12;
        this.f7949j[i12] = null;
        this.f7953c[i12] = null;
        int[] iArr = this.f7954d;
        int i13 = i10 - 2;
        iArr[i13] = iArr[i13] + 1;
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f7951a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    @Override // Ig.E
    public final E g(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f7951a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        if (i() != 3 || this.f7950k != null || this.f7958h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f7950k = str;
        this.f7953c[this.f7951a - 1] = str;
        return this;
    }

    @Override // Ig.E
    public final E h() {
        if (this.f7958h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + f());
        }
        u(null);
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final E l(double d7) {
        if (!this.f7956f && (Double.isNaN(d7) || d7 == Double.NEGATIVE_INFINITY || d7 == Double.POSITIVE_INFINITY)) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d7);
        }
        if (this.f7958h) {
            this.f7958h = false;
            g(Double.toString(d7));
            return this;
        }
        u(Double.valueOf(d7));
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final E m(long j10) {
        if (this.f7958h) {
            this.f7958h = false;
            g(Long.toString(j10));
            return this;
        }
        u(Long.valueOf(j10));
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final E o(Float f6) {
        if (f6 != null) {
            l(f6.doubleValue());
            return this;
        }
        if (f6 == null) {
            h();
            return this;
        }
        BigDecimal bigDecimal = new BigDecimal(f6.toString());
        if (this.f7958h) {
            this.f7958h = false;
            g(bigDecimal.toString());
            return this;
        }
        u(bigDecimal);
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final E p(String str) {
        if (this.f7958h) {
            this.f7958h = false;
            g(str);
            return this;
        }
        u(str);
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final E q(boolean z5) {
        if (this.f7958h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + f());
        }
        u(Boolean.valueOf(z5));
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    public final void u(Serializable serializable) {
        String str;
        Object put;
        int i10 = i();
        int i11 = this.f7951a;
        if (i11 == 1) {
            if (i10 != 6) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
            int i12 = i11 - 1;
            this.f7952b[i12] = 7;
            this.f7949j[i12] = serializable;
            return;
        }
        if (i10 != 3 || (str = this.f7950k) == null) {
            if (i10 == 1) {
                ((List) this.f7949j[i11 - 1]).add(serializable);
                return;
            } else {
                if (i10 != 9) {
                    throw new IllegalStateException("Nesting problem.");
                }
                throw new IllegalStateException("Sink from valueSink() was not closed");
            }
        }
        if ((serializable == null && !this.f7957g) || (put = ((Map) this.f7949j[i11 - 1]).put(str, serializable)) == null) {
            this.f7950k = null;
            return;
        }
        throw new IllegalArgumentException("Map key '" + this.f7950k + "' has multiple values at path " + f() + ": " + put + " and " + serializable);
    }
}
