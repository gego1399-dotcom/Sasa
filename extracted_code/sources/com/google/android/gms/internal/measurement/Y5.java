package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class Y5 implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final long f30087a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30088b;

    /* renamed from: c, reason: collision with root package name */
    public final int f30089c;

    /* renamed from: d, reason: collision with root package name */
    public final long f30090d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f30091e;

    /* renamed from: f, reason: collision with root package name */
    public final RuntimeException f30092f;

    public Y5(int i10, long j10, long j11, Object obj, String str) {
        P4.y.k(((j10 > 0L ? 1 : (j10 == 0L ? 0 : -1)) == 0) == (str != null));
        this.f30087a = j10;
        this.f30088b = str;
        this.f30089c = i10;
        this.f30090d = j11;
        this.f30091e = obj;
        if (i10 != 5) {
            this.f30092f = null;
            return;
        }
        if (obj == null) {
            this.f30092f = new NullPointerException("Null stringOrBytes");
        } else if ((obj instanceof byte[]) || (obj instanceof V)) {
            this.f30092f = null;
        } else {
            this.f30092f = new RuntimeException("Wrong stringOrBytes type: ".concat(String.valueOf(obj.getClass())));
        }
    }

    public final Object a() {
        int i10 = this.f30089c;
        if (i10 == 0) {
            return Boolean.FALSE;
        }
        if (i10 == 1) {
            return Boolean.TRUE;
        }
        long j10 = this.f30090d;
        if (i10 == 2) {
            return Long.valueOf(j10);
        }
        if (i10 == 3) {
            return Double.valueOf(Double.longBitsToDouble(j10));
        }
        Object obj = this.f30091e;
        if (i10 == 4) {
            obj.getClass();
            return obj;
        }
        if (i10 != 5) {
            throw new AssertionError("Impossible, this was validated when parsed or created");
        }
        obj.getClass();
        try {
            return obj instanceof byte[] ? (byte[]) obj : ((V) obj).A();
        } catch (Throwable th2) {
            RuntimeException runtimeException = this.f30092f;
            if (runtimeException != null) {
                th2.addSuppressed(runtimeException);
            }
            throw th2;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Y5 y52 = (Y5) obj;
        long j10 = y52.f30087a;
        long j11 = this.f30087a;
        int compare = Long.compare(j11, j10);
        if (compare != 0) {
            return compare;
        }
        if (j11 != 0) {
            return 0;
        }
        String str = this.f30088b;
        str.getClass();
        String str2 = y52.f30088b;
        str2.getClass();
        return str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y5)) {
            return false;
        }
        Y5 y52 = (Y5) obj;
        return this.f30087a == y52.f30087a && Objects.equals(this.f30088b, y52.f30088b);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f30087a), this.f30088b);
    }

    public final String toString() {
        String str = this.f30088b;
        if (str == null) {
            str = Long.toString(this.f30087a);
        }
        String valueOf = String.valueOf(a());
        return Rh.C.u(new StringBuilder(String.valueOf(str).length() + 1 + valueOf.length()), str, ":", valueOf);
    }
}
