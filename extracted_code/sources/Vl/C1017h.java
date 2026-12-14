package Vl;

import java.io.Closeable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Vl.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1017h implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public C1019j f17152a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f17153b;

    /* renamed from: c, reason: collision with root package name */
    public F f17154c;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f17156e;

    /* renamed from: d, reason: collision with root package name */
    public long f17155d = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f17157f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f17158g = -1;

    public final void a(long j10) {
        C1019j c1019j = this.f17152a;
        if (c1019j == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!this.f17153b) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long j11 = c1019j.f17162b;
        if (j10 <= j11) {
            if (j10 < 0) {
                throw new IllegalArgumentException(A.B.k(j10, "newSize < 0: ").toString());
            }
            long j12 = j11 - j10;
            while (true) {
                if (j12 <= 0) {
                    break;
                }
                F f6 = c1019j.f17161a;
                Intrinsics.checkNotNull(f6);
                F f10 = f6.f17122g;
                Intrinsics.checkNotNull(f10);
                int i10 = f10.f17118c;
                long j13 = i10 - f10.f17117b;
                if (j13 > j12) {
                    f10.f17118c = i10 - ((int) j12);
                    break;
                } else {
                    c1019j.f17161a = f10.a();
                    G.a(f10);
                    j12 -= j13;
                }
            }
            this.f17154c = null;
            this.f17155d = j10;
            this.f17156e = null;
            this.f17157f = -1;
            this.f17158g = -1;
        } else if (j10 > j11) {
            long j14 = j10 - j11;
            int i11 = 1;
            boolean z5 = true;
            for (long j15 = 0; j14 > j15; j15 = 0) {
                F q5 = c1019j.q(i11);
                int min = (int) Math.min(j14, 8192 - q5.f17118c);
                int i12 = q5.f17118c + min;
                q5.f17118c = i12;
                j14 -= min;
                if (z5) {
                    this.f17154c = q5;
                    this.f17155d = j11;
                    this.f17156e = q5.f17116a;
                    this.f17157f = i12 - min;
                    this.f17158g = i12;
                    z5 = false;
                }
                i11 = 1;
            }
        }
        c1019j.f17162b = j10;
    }

    public final int b(long j10) {
        F f6;
        C1019j c1019j = this.f17152a;
        if (c1019j == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j10 >= -1) {
            long j11 = c1019j.f17162b;
            if (j10 <= j11) {
                if (j10 == -1 || j10 == j11) {
                    this.f17154c = null;
                    this.f17155d = j10;
                    this.f17156e = null;
                    this.f17157f = -1;
                    this.f17158g = -1;
                    return -1;
                }
                F f10 = c1019j.f17161a;
                F f11 = this.f17154c;
                long j12 = 0;
                if (f11 != null) {
                    long j13 = this.f17155d;
                    int i10 = this.f17157f;
                    Intrinsics.checkNotNull(f11);
                    long j14 = j13 - (i10 - f11.f17117b);
                    if (j14 > j10) {
                        f6 = f10;
                        f10 = this.f17154c;
                        j11 = j14;
                    } else {
                        f6 = this.f17154c;
                        j12 = j14;
                    }
                } else {
                    f6 = f10;
                }
                if (j11 - j10 > j10 - j12) {
                    while (true) {
                        Intrinsics.checkNotNull(f6);
                        long j15 = (f6.f17118c - f6.f17117b) + j12;
                        if (j10 < j15) {
                            break;
                        }
                        f6 = f6.f17121f;
                        j12 = j15;
                    }
                } else {
                    while (j11 > j10) {
                        Intrinsics.checkNotNull(f10);
                        f10 = f10.f17122g;
                        Intrinsics.checkNotNull(f10);
                        j11 -= f10.f17118c - f10.f17117b;
                    }
                    f6 = f10;
                    j12 = j11;
                }
                if (this.f17153b) {
                    Intrinsics.checkNotNull(f6);
                    if (f6.f17119d) {
                        byte[] bArr = f6.f17116a;
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        Intrinsics.c(copyOf, "copyOf(...)");
                        F f12 = new F(copyOf, f6.f17117b, f6.f17118c, false, true);
                        if (c1019j.f17161a == f6) {
                            c1019j.f17161a = f12;
                        }
                        f6.b(f12);
                        F f13 = f12.f17122g;
                        Intrinsics.checkNotNull(f13);
                        f13.a();
                        f6 = f12;
                    }
                }
                this.f17154c = f6;
                this.f17155d = j10;
                Intrinsics.checkNotNull(f6);
                this.f17156e = f6.f17116a;
                int i11 = f6.f17117b + ((int) (j10 - j12));
                this.f17157f = i11;
                int i12 = f6.f17118c;
                this.f17158g = i12;
                return i12 - i11;
            }
        }
        StringBuilder n = j0.f.n("offset=", j10, " > size=");
        n.append(c1019j.f17162b);
        throw new ArrayIndexOutOfBoundsException(n.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f17152a == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        this.f17152a = null;
        this.f17154c = null;
        this.f17155d = -1L;
        this.f17156e = null;
        this.f17157f = -1;
        this.f17158g = -1;
    }
}
