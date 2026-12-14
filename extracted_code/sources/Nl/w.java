package Nl;

import Vl.C1019j;
import Vl.I;
import Vl.M;
import java.io.InterruptedIOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class w implements I {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f10972a;

    /* renamed from: b, reason: collision with root package name */
    public final C1019j f10973b = new C1019j();

    /* renamed from: c, reason: collision with root package name */
    public boolean f10974c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f10975d;

    public w(z zVar, boolean z5) {
        this.f10975d = zVar;
        this.f10972a = z5;
    }

    @Override // Vl.I
    public final M B() {
        return this.f10975d.f10993l;
    }

    @Override // Vl.I
    public final void G1(C1019j source, long j10) {
        Intrinsics.d(source, "source");
        byte[] bArr = Hl.b.f6703a;
        C1019j c1019j = this.f10973b;
        c1019j.G1(source, j10);
        while (c1019j.f17162b >= 16384) {
            a(false);
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void a(boolean z5) {
        long min;
        boolean z6;
        z zVar = this.f10975d;
        synchronized (zVar) {
            try {
                zVar.f10993l.i();
                while (zVar.f10986e >= zVar.f10987f && !this.f10972a && !this.f10974c) {
                    try {
                        synchronized (zVar) {
                            EnumC0630b enumC0630b = zVar.m;
                            if (enumC0630b != null) {
                                break;
                            }
                            try {
                                zVar.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                    } catch (Throwable th2) {
                        zVar.f10993l.l();
                        throw th2;
                    }
                }
                zVar.f10993l.l();
                zVar.b();
                min = Math.min(zVar.f10987f - zVar.f10986e, this.f10973b.f17162b);
                zVar.f10986e += min;
                z6 = z5 && min == this.f10973b.f17162b;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f10975d.f10993l.i();
        try {
            z zVar2 = this.f10975d;
            zVar2.f10983b.g(zVar2.f10982a, z6, this.f10973b, min);
        } finally {
            this.f10975d.f10993l.l();
        }
    }

    @Override // Vl.I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z5;
        z zVar = this.f10975d;
        byte[] bArr = Hl.b.f6703a;
        synchronized (zVar) {
            if (this.f10974c) {
                return;
            }
            synchronized (zVar) {
                z5 = zVar.m == null;
                Unit unit = Unit.INSTANCE;
            }
            z zVar2 = this.f10975d;
            if (!zVar2.f10991j.f10972a) {
                if (this.f10973b.f17162b > 0) {
                    while (this.f10973b.f17162b > 0) {
                        a(true);
                    }
                } else if (z5) {
                    zVar2.f10983b.g(zVar2.f10982a, true, null, 0L);
                }
            }
            synchronized (this.f10975d) {
                this.f10974c = true;
                Unit unit2 = Unit.INSTANCE;
            }
            this.f10975d.f10983b.flush();
            this.f10975d.a();
        }
    }

    @Override // Vl.I, java.io.Flushable
    public final void flush() {
        z zVar = this.f10975d;
        byte[] bArr = Hl.b.f6703a;
        synchronized (zVar) {
            zVar.b();
            Unit unit = Unit.INSTANCE;
        }
        while (this.f10973b.f17162b > 0) {
            a(false);
            this.f10975d.f10983b.flush();
        }
    }
}
