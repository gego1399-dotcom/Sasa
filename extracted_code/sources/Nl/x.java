package Nl;

import Vl.C1019j;
import Vl.K;
import Vl.M;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class x implements K {

    /* renamed from: a, reason: collision with root package name */
    public final long f10976a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10977b;

    /* renamed from: c, reason: collision with root package name */
    public final C1019j f10978c = new C1019j();

    /* renamed from: d, reason: collision with root package name */
    public final C1019j f10979d = new C1019j();

    /* renamed from: e, reason: collision with root package name */
    public boolean f10980e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f10981f;

    public x(z zVar, long j10, boolean z5) {
        this.f10981f = zVar;
        this.f10976a = j10;
        this.f10977b = z5;
    }

    @Override // Vl.K
    public final M B() {
        return this.f10981f.f10992k;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0097 A[LOOP:0: B:3:0x000e->B:40:0x0097, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b A[SYNTHETIC] */
    @Override // Vl.K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long J1(Vl.C1019j r15, long r16) {
        /*
            Method dump skipped, instructions count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Nl.x.J1(Vl.j, long):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j10;
        z zVar = this.f10981f;
        synchronized (zVar) {
            this.f10980e = true;
            C1019j c1019j = this.f10979d;
            j10 = c1019j.f17162b;
            c1019j.a();
            zVar.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
        if (j10 > 0) {
            z zVar2 = this.f10981f;
            byte[] bArr = Hl.b.f6703a;
            zVar2.f10983b.f(j10);
        }
        this.f10981f.a();
    }
}
