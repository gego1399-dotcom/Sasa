package U2;

import C2.P;
import I2.AbstractC0483a;
import I2.C;
import P4.y;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c3.C1550C;
import java.util.ArrayList;
import r2.AbstractC4687a;
import t3.C4849a;
import z2.D;
import z2.InterfaceC5374C;

/* loaded from: classes.dex */
public final class b extends AbstractC0483a implements Handler.Callback {

    /* renamed from: A, reason: collision with root package name */
    public D f16004A;

    /* renamed from: B, reason: collision with root package name */
    public long f16005B;

    /* renamed from: s, reason: collision with root package name */
    public final a f16006s;

    /* renamed from: t, reason: collision with root package name */
    public final C f16007t;
    public final Handler u;

    /* renamed from: v, reason: collision with root package name */
    public final C4849a f16008v;

    /* renamed from: w, reason: collision with root package name */
    public AbstractC4687a f16009w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16010x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f16011y;

    /* renamed from: z, reason: collision with root package name */
    public long f16012z;

    public b(C c2, Looper looper) {
        super(5);
        this.f16007t = c2;
        this.u = looper == null ? null : new Handler(looper, this);
        this.f16006s = a.f16003a;
        this.f16008v = new C4849a(1);
        this.f16005B = -9223372036854775807L;
    }

    @Override // I2.AbstractC0483a
    public final int D(androidx.media3.common.b bVar) {
        if (this.f16006s.b(bVar)) {
            return AbstractC0483a.f(bVar.f21795O == 0 ? 4 : 2, 0, 0, 0);
        }
        return AbstractC0483a.f(0, 0, 0, 0);
    }

    public final void G(D d7, ArrayList arrayList) {
        int i10 = 0;
        while (true) {
            InterfaceC5374C[] interfaceC5374CArr = d7.f58760a;
            if (i10 >= interfaceC5374CArr.length) {
                return;
            }
            androidx.media3.common.b a2 = interfaceC5374CArr[i10].a();
            if (a2 != null) {
                a aVar = this.f16006s;
                if (aVar.b(a2)) {
                    AbstractC4687a a10 = aVar.a(a2);
                    byte[] c2 = interfaceC5374CArr[i10].c();
                    c2.getClass();
                    C4849a c4849a = this.f16008v;
                    c4849a.k();
                    c4849a.m(c2.length);
                    c4849a.f6104d.put(c2);
                    c4849a.p();
                    D c4 = a10.c(c4849a);
                    if (c4 != null) {
                        G(c4, arrayList);
                    }
                    i10++;
                }
            }
            arrayList.add(interfaceC5374CArr[i10]);
            i10++;
        }
    }

    public final long H(long j10) {
        y.x(j10 != -9223372036854775807L);
        y.x(this.f16005B != -9223372036854775807L);
        return j10 - this.f16005B;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        this.f16007t.c((D) message.obj);
        return true;
    }

    @Override // I2.AbstractC0483a
    public final String k() {
        return "MetadataRenderer";
    }

    @Override // I2.AbstractC0483a
    public final boolean m() {
        return this.f16011y;
    }

    @Override // I2.AbstractC0483a
    public final boolean o() {
        return true;
    }

    @Override // I2.AbstractC0483a
    public final void p() {
        this.f16004A = null;
        this.f16009w = null;
        this.f16005B = -9223372036854775807L;
    }

    @Override // I2.AbstractC0483a
    public final void r(long j10, boolean z5, boolean z6) {
        this.f16004A = null;
        this.f16010x = false;
        this.f16011y = false;
    }

    @Override // I2.AbstractC0483a
    public final void w(androidx.media3.common.b[] bVarArr, long j10, long j11, C1550C c1550c) {
        this.f16009w = this.f16006s.a(bVarArr[0]);
        D d7 = this.f16004A;
        if (d7 != null) {
            long j12 = d7.f58761b;
            long j13 = (this.f16005B + j12) - j11;
            if (j12 != j13) {
                d7 = new D(j13, d7.f58760a);
            }
            this.f16004A = d7;
        }
        this.f16005B = j11;
    }

    @Override // I2.AbstractC0483a
    public final void z(long j10, long j11) {
        boolean z5 = true;
        while (z5) {
            if (!this.f16010x && this.f16004A == null) {
                C4849a c4849a = this.f16008v;
                c4849a.k();
                io.sentry.internal.debugmeta.b bVar = this.f7137c;
                bVar.D();
                int y6 = y(bVar, c4849a, 0);
                if (y6 == -4) {
                    if (c4849a.b(4)) {
                        this.f16010x = true;
                    } else if (c4849a.f6106f >= this.f7146l) {
                        c4849a.f55093i = this.f16012z;
                        c4849a.p();
                        AbstractC4687a abstractC4687a = this.f16009w;
                        String str = P.f2293a;
                        D c2 = abstractC4687a.c(c4849a);
                        if (c2 != null) {
                            ArrayList arrayList = new ArrayList(c2.f58760a.length);
                            G(c2, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f16004A = new D(H(c4849a.f6106f), (InterfaceC5374C[]) arrayList.toArray(new InterfaceC5374C[0]));
                            }
                        }
                    }
                } else if (y6 == -5) {
                    androidx.media3.common.b bVar2 = (androidx.media3.common.b) bVar.f49153c;
                    bVar2.getClass();
                    this.f16012z = bVar2.f21813s;
                }
            }
            D d7 = this.f16004A;
            if (d7 == null || d7.f58761b > H(j10)) {
                z5 = false;
            } else {
                D d8 = this.f16004A;
                Handler handler = this.u;
                if (handler != null) {
                    handler.obtainMessage(1, d8).sendToTarget();
                } else {
                    this.f16007t.c(d8);
                }
                this.f16004A = null;
                z5 = true;
            }
            if (this.f16010x && this.f16004A == null) {
                this.f16011y = true;
            }
        }
    }
}
