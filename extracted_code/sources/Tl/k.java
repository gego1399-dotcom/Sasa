package Tl;

import Vl.AbstractC1011b;
import Vl.C1017h;
import Vl.C1019j;
import Vl.C1022m;
import Vl.F;
import Vl.InterfaceC1020k;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class k implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1020k f15891a;

    /* renamed from: b, reason: collision with root package name */
    public final Random f15892b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15893c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15894d;

    /* renamed from: e, reason: collision with root package name */
    public final long f15895e;

    /* renamed from: f, reason: collision with root package name */
    public final C1019j f15896f;

    /* renamed from: g, reason: collision with root package name */
    public final C1019j f15897g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f15898h;

    /* renamed from: i, reason: collision with root package name */
    public a f15899i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f15900j;

    /* renamed from: k, reason: collision with root package name */
    public final C1017h f15901k;

    public k(InterfaceC1020k sink, Random random, boolean z5, boolean z6, long j10) {
        Intrinsics.d(sink, "sink");
        this.f15891a = sink;
        this.f15892b = random;
        this.f15893c = z5;
        this.f15894d = z6;
        this.f15895e = j10;
        this.f15896f = new C1019j();
        this.f15897g = sink.y();
        this.f15900j = new byte[4];
        this.f15901k = new C1017h();
    }

    public final void a(int i10, C1022m c1022m) {
        if (this.f15898h) {
            throw new IOException("closed");
        }
        int c2 = c1022m.c();
        if (c2 > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        C1019j c1019j = this.f15897g;
        c1019j.v(i10 | 128);
        c1019j.v(c2 | 128);
        byte[] bArr = this.f15900j;
        Intrinsics.checkNotNull(bArr);
        this.f15892b.nextBytes(bArr);
        c1019j.m3write(bArr);
        if (c2 > 0) {
            long j10 = c1019j.f17162b;
            c1019j.u(c1022m);
            C1017h c1017h = this.f15901k;
            Intrinsics.checkNotNull(c1017h);
            c1019j.i(c1017h);
            c1017h.b(j10);
            AbstractC2205j0.H(c1017h, bArr);
            c1017h.close();
        }
        this.f15891a.flush();
    }

    public final void b(int i10, C1022m c1022m) {
        if (this.f15898h) {
            throw new IOException("closed");
        }
        C1019j c1019j = this.f15896f;
        c1019j.u(c1022m);
        int i11 = i10 | 128;
        if (this.f15893c && c1022m.f17164a.length >= this.f15895e) {
            a aVar = this.f15899i;
            if (aVar == null) {
                aVar = new a(this.f15894d, 0);
                this.f15899i = aVar;
            }
            Ml.e eVar = (Ml.e) aVar.f15842e;
            C1019j c1019j2 = aVar.f15840c;
            if (c1019j2.f17162b != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (aVar.f15839b) {
                ((Deflater) aVar.f15841d).reset();
            }
            eVar.G1(c1019j, c1019j.f17162b);
            eVar.flush();
            if (c1019j2.H0(c1019j2.f17162b - r2.f17164a.length, b.f15843a)) {
                long j10 = c1019j2.f17162b - 4;
                C1017h i12 = c1019j2.i(AbstractC1011b.f17137a);
                try {
                    i12.a(j10);
                    i12.close();
                } finally {
                }
            } else {
                c1019j2.v(0);
            }
            c1019j.G1(c1019j2, c1019j2.f17162b);
            i11 = i10 | 192;
        }
        long j11 = c1019j.f17162b;
        C1019j c1019j3 = this.f15897g;
        c1019j3.v(i11);
        if (j11 <= 125) {
            c1019j3.v(((int) j11) | 128);
        } else if (j11 <= 65535) {
            c1019j3.v(254);
            c1019j3.e0((int) j11);
        } else {
            c1019j3.v(255);
            F q5 = c1019j3.q(8);
            byte[] bArr = q5.f17116a;
            int i13 = q5.f17118c;
            bArr[i13] = (byte) ((j11 >>> 56) & 255);
            bArr[i13 + 1] = (byte) ((j11 >>> 48) & 255);
            bArr[i13 + 2] = (byte) ((j11 >>> 40) & 255);
            bArr[i13 + 3] = (byte) ((j11 >>> 32) & 255);
            bArr[i13 + 4] = (byte) ((j11 >>> 24) & 255);
            bArr[i13 + 5] = (byte) ((j11 >>> 16) & 255);
            bArr[i13 + 6] = (byte) ((j11 >>> 8) & 255);
            bArr[i13 + 7] = (byte) (j11 & 255);
            q5.f17118c = i13 + 8;
            c1019j3.f17162b += 8;
        }
        byte[] bArr2 = this.f15900j;
        Intrinsics.checkNotNull(bArr2);
        this.f15892b.nextBytes(bArr2);
        c1019j3.m3write(bArr2);
        if (j11 > 0) {
            C1017h c1017h = this.f15901k;
            Intrinsics.checkNotNull(c1017h);
            c1019j.i(c1017h);
            c1017h.b(0L);
            AbstractC2205j0.H(c1017h, bArr2);
            c1017h.close();
        }
        c1019j3.G1(c1019j, j11);
        this.f15891a.M();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a aVar = this.f15899i;
        if (aVar != null) {
            aVar.close();
        }
    }
}
