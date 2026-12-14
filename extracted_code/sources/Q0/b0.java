package Q0;

import kotlin.jvm.functions.Function1;
import q1.C4631c;

/* loaded from: classes3.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public int f12597a;

    /* renamed from: b, reason: collision with root package name */
    public int f12598b;

    /* renamed from: c, reason: collision with root package name */
    public long f12599c;

    /* renamed from: d, reason: collision with root package name */
    public long f12600d = d0.f12608b;

    /* renamed from: e, reason: collision with root package name */
    public long f12601e = 0;

    public b0() {
        long j10 = 0;
        this.f12599c = (j10 & 4294967295L) | (j10 << 32);
    }

    public abstract int V(C0707m c0707m);

    public int W() {
        return (int) (this.f12599c & 4294967295L);
    }

    public int X() {
        return (int) (this.f12599c >> 32);
    }

    public final void Y() {
        this.f12597a = androidx.room.I.U((int) (this.f12599c >> 32), C4631c.j(this.f12600d), C4631c.h(this.f12600d));
        this.f12598b = androidx.room.I.U((int) (this.f12599c & 4294967295L), C4631c.i(this.f12600d), C4631c.g(this.f12600d));
        int i10 = this.f12597a;
        long j10 = this.f12599c;
        this.f12601e = (((i10 - ((int) (j10 >> 32))) / 2) << 32) | (4294967295L & ((r0 - ((int) (j10 & 4294967295L))) / 2));
    }

    public abstract void Z(long j10, float f6, Function1 function1);

    public final void c0(long j10) {
        if (q1.r.a(this.f12599c, j10)) {
            return;
        }
        this.f12599c = j10;
        Y();
    }

    public final void e0(long j10) {
        if (C4631c.b(this.f12600d, j10)) {
            return;
        }
        this.f12600d = j10;
        Y();
    }

    public Object j() {
        return null;
    }
}
