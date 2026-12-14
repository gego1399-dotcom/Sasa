package g3;

import C2.P;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class e implements b {

    /* renamed from: c, reason: collision with root package name */
    public int f45141c;

    /* renamed from: d, reason: collision with root package name */
    public int f45142d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f45139a = true;

    /* renamed from: b, reason: collision with root package name */
    public final int f45140b = 65536;

    /* renamed from: e, reason: collision with root package name */
    public int f45143e = 0;

    /* renamed from: f, reason: collision with root package name */
    public C3352a[] f45144f = new C3352a[100];

    public final synchronized void a(int i10) {
        boolean z5 = i10 < this.f45141c;
        this.f45141c = i10;
        if (z5) {
            q();
        }
    }

    @Override // g3.b
    public final synchronized C3352a e() {
        C3352a c3352a;
        try {
            int i10 = this.f45142d + 1;
            this.f45142d = i10;
            int i11 = this.f45143e;
            if (i11 > 0) {
                C3352a[] c3352aArr = this.f45144f;
                int i12 = i11 - 1;
                this.f45143e = i12;
                c3352a = c3352aArr[i12];
                c3352a.getClass();
                this.f45144f[this.f45143e] = null;
            } else {
                C3352a c3352a2 = new C3352a(0, new byte[this.f45140b]);
                C3352a[] c3352aArr2 = this.f45144f;
                if (i10 > c3352aArr2.length) {
                    this.f45144f = (C3352a[]) Arrays.copyOf(c3352aArr2, c3352aArr2.length * 2);
                }
                c3352a = c3352a2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c3352a;
    }

    @Override // g3.b
    public final synchronized void f(C3352a c3352a) {
        C3352a[] c3352aArr = this.f45144f;
        int i10 = this.f45143e;
        this.f45143e = i10 + 1;
        c3352aArr[i10] = c3352a;
        this.f45142d--;
        notifyAll();
    }

    @Override // g3.b
    public final synchronized void m(E3.d dVar) {
        while (dVar != null) {
            try {
                C3352a[] c3352aArr = this.f45144f;
                int i10 = this.f45143e;
                this.f45143e = i10 + 1;
                C3352a c3352a = (C3352a) dVar.f3794c;
                c3352a.getClass();
                c3352aArr[i10] = c3352a;
                this.f45142d--;
                dVar = (E3.d) dVar.f3795d;
                if (dVar == null || ((C3352a) dVar.f3794c) == null) {
                    dVar = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        notifyAll();
    }

    @Override // g3.b
    public final synchronized void q() {
        int max = Math.max(0, P.g(this.f45141c, this.f45140b) - this.f45142d);
        int i10 = this.f45143e;
        if (max >= i10) {
            return;
        }
        Arrays.fill(this.f45144f, max, i10, (Object) null);
        this.f45143e = max;
    }

    @Override // g3.b
    public final int x() {
        return this.f45140b;
    }
}
