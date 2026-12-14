package I3;

import C2.P;
import P4.y;
import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public abstract class j implements H3.f {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f7464a = new ArrayDeque();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f7465b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f7466c;

    /* renamed from: d, reason: collision with root package name */
    public i f7467d;

    /* renamed from: e, reason: collision with root package name */
    public long f7468e;

    /* renamed from: f, reason: collision with root package name */
    public long f7469f;

    /* renamed from: g, reason: collision with root package name */
    public long f7470g;

    public j() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f7464a.add(new i(1));
        }
        this.f7465b = new ArrayDeque();
        for (int i11 = 0; i11 < 2; i11++) {
            ArrayDeque arrayDeque = this.f7465b;
            Ch.d dVar = new Ch.d(13, this);
            H3.d dVar2 = new H3.d();
            dVar2.f6135g = dVar;
            arrayDeque.add(dVar2);
        }
        this.f7466c = new ArrayDeque();
        this.f7470g = -9223372036854775807L;
    }

    @Override // H3.f
    public final void a(long j10) {
        this.f7468e = j10;
    }

    @Override // H2.c
    public final void c(long j10) {
        this.f7470g = j10;
    }

    @Override // H2.c
    public final Object d() {
        y.x(this.f7467d == null);
        ArrayDeque arrayDeque = this.f7464a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        i iVar = (i) arrayDeque.pollFirst();
        this.f7467d = iVar;
        return iVar;
    }

    @Override // H2.c
    public final void e(H3.j jVar) {
        y.k(jVar == this.f7467d);
        i iVar = (i) jVar;
        if (!iVar.b(4)) {
            long j10 = iVar.f6106f;
            if (j10 != Long.MIN_VALUE) {
                long j11 = this.f7470g;
                if (j11 != -9223372036854775807L && j10 < j11) {
                    iVar.k();
                    this.f7464a.add(iVar);
                    this.f7467d = null;
                }
            }
        }
        long j12 = this.f7469f;
        this.f7469f = 1 + j12;
        iVar.f7463j = j12;
        this.f7466c.add(iVar);
        this.f7467d = null;
    }

    public abstract k f();

    @Override // H2.c
    public void flush() {
        ArrayDeque arrayDeque;
        this.f7469f = 0L;
        this.f7468e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.f7466c;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.f7464a;
            if (isEmpty) {
                break;
            }
            i iVar = (i) arrayDeque2.poll();
            String str = P.f2293a;
            iVar.k();
            arrayDeque.add(iVar);
        }
        i iVar2 = this.f7467d;
        if (iVar2 != null) {
            iVar2.k();
            arrayDeque.add(iVar2);
            this.f7467d = null;
        }
    }

    public abstract void g(i iVar);

    @Override // H2.c
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public H3.d b() {
        ArrayDeque arrayDeque = this.f7465b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.f7466c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            i iVar = (i) arrayDeque2.peek();
            String str = P.f2293a;
            if (iVar.f6106f > this.f7468e) {
                return null;
            }
            i iVar2 = (i) arrayDeque2.poll();
            boolean b7 = iVar2.b(4);
            ArrayDeque arrayDeque3 = this.f7464a;
            if (b7) {
                H3.d dVar = (H3.d) arrayDeque.pollFirst();
                dVar.a(4);
                iVar2.k();
                arrayDeque3.add(iVar2);
                return dVar;
            }
            g(iVar2);
            if (i()) {
                k f6 = f();
                H3.d dVar2 = (H3.d) arrayDeque.pollFirst();
                long j10 = iVar2.f6106f;
                dVar2.f6109b = j10;
                dVar2.f6132d = f6;
                dVar2.f6133e = j10;
                iVar2.k();
                arrayDeque3.add(iVar2);
                return dVar2;
            }
            iVar2.k();
            arrayDeque3.add(iVar2);
        }
    }

    public abstract boolean i();

    @Override // H2.c
    public void release() {
    }
}
