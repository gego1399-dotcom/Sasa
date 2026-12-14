package xk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.y;

/* loaded from: classes4.dex */
public final class a extends AbstractC0115l implements y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f57687b;

    /* renamed from: c, reason: collision with root package name */
    public int f57688c;

    /* renamed from: d, reason: collision with root package name */
    public int f57689d;

    /* renamed from: e, reason: collision with root package name */
    public int f57690e;

    public /* synthetic */ a(int i10) {
        this.f57687b = i10;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        switch (this.f57687b) {
            case 0:
                b d7 = d();
                d7.isInitialized();
                return d7;
            default:
                c e10 = e();
                e10.isInitialized();
                return e10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003f  */
    @Override // Ak.AbstractC0115l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ak.AbstractC0115l b(Ak.C0109f r2, Ak.C0113j r3) {
        /*
            r1 = this;
            int r3 = r1.f57687b
            switch(r3) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            r3 = 0
            uk.a r0 = xk.c.f57700h     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            r0.getClass()     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            xk.c r0 = new xk.c     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            r1.g(r0)
            return r1
        L14:
            r2 = move-exception
            goto L1e
        L16:
            r2 = move-exception
            Ak.b r0 = r2.f944a     // Catch: java.lang.Throwable -> L14
            xk.c r0 = (xk.c) r0     // Catch: java.lang.Throwable -> L14
            throw r2     // Catch: java.lang.Throwable -> L1c
        L1c:
            r2 = move-exception
            r3 = r0
        L1e:
            if (r3 == 0) goto L23
            r1.g(r3)
        L23:
            throw r2
        L24:
            r3 = 0
            uk.a r0 = xk.b.f57692h     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            r0.getClass()     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            xk.b r0 = new xk.b     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            r1.f(r0)
            return r1
        L33:
            r2 = move-exception
            goto L3d
        L35:
            r2 = move-exception
            Ak.b r0 = r2.f944a     // Catch: java.lang.Throwable -> L33
            xk.b r0 = (xk.b) r0     // Catch: java.lang.Throwable -> L33
            throw r2     // Catch: java.lang.Throwable -> L3b
        L3b:
            r2 = move-exception
            r3 = r0
        L3d:
            if (r3 == 0) goto L42
            r1.f(r3)
        L42:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xk.a.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        switch (this.f57687b) {
            case 0:
                f((b) abstractC0120q);
                break;
            default:
                g((c) abstractC0120q);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f57687b) {
            case 0:
                a aVar = new a(0);
                aVar.f(d());
                return aVar;
            default:
                a aVar2 = new a(1);
                aVar2.g(e());
                return aVar2;
        }
    }

    public b d() {
        b bVar = new b(this);
        int i10 = this.f57688c;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        bVar.f57695c = this.f57689d;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        bVar.f57696d = this.f57690e;
        bVar.f57694b = i11;
        return bVar;
    }

    public c e() {
        c cVar = new c(this);
        int i10 = this.f57688c;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        cVar.f57703c = this.f57689d;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        cVar.f57704d = this.f57690e;
        cVar.f57702b = i11;
        return cVar;
    }

    public void f(b bVar) {
        if (bVar == b.f57691g) {
            return;
        }
        int i10 = bVar.f57694b;
        if ((i10 & 1) == 1) {
            int i11 = bVar.f57695c;
            this.f57688c = 1 | this.f57688c;
            this.f57689d = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = bVar.f57696d;
            this.f57688c = 2 | this.f57688c;
            this.f57690e = i12;
        }
        this.f931a = this.f931a.n(bVar.f57693a);
    }

    public void g(c cVar) {
        if (cVar == c.f57699g) {
            return;
        }
        if (cVar.j()) {
            int i10 = cVar.f57703c;
            this.f57688c |= 1;
            this.f57689d = i10;
        }
        if (cVar.i()) {
            int i11 = cVar.f57704d;
            this.f57688c |= 2;
            this.f57690e = i11;
        }
        this.f931a = this.f931a.n(cVar.f57701a);
    }
}
