package Ml;

import Gl.t;
import Kl.n;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c extends a {

    /* renamed from: d, reason: collision with root package name */
    public final t f10444d;

    /* renamed from: e, reason: collision with root package name */
    public long f10445e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10446f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f10447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, t url) {
        super(gVar);
        Intrinsics.d(url, "url");
        this.f10447g = gVar;
        this.f10444d = url;
        this.f10445e = -1L;
        this.f10446f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (r11.f10446f == false) goto L30;
     */
    @Override // Ml.a, Vl.K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long J1(Vl.C1019j r12, long r13) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ml.c.J1(Vl.j, long):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z5;
        if (this.f10439b) {
            return;
        }
        if (this.f10446f) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = Hl.b.f6703a;
            Intrinsics.d(timeUnit, "timeUnit");
            try {
                z5 = Hl.b.u(this, 100);
            } catch (IOException unused) {
                z5 = false;
            }
            if (!z5) {
                ((n) this.f10447g.f10459d).k();
                a();
            }
        }
        this.f10439b = true;
    }
}
