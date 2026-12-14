package R1;

import android.graphics.Rect;
import java.util.List;

/* loaded from: classes.dex */
public abstract class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final H0 f13207a;

    /* renamed from: b, reason: collision with root package name */
    public I1.b[] f13208b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect[][] f13209c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect[][] f13210d;

    public v0() {
        this(new H0((H0) null));
    }

    public final void a() {
        I1.b[] bVarArr = this.f13208b;
        if (bVarArr != null) {
            I1.b bVar = bVarArr[0];
            I1.b bVar2 = bVarArr[1];
            H0 h02 = this.f13207a;
            if (bVar2 == null) {
                bVar2 = h02.f13098a.i(2);
            }
            if (bVar == null) {
                bVar = h02.f13098a.i(1);
            }
            h(I1.b.a(bVar, bVar2));
            I1.b bVar3 = this.f13208b[za.f.g0(16)];
            if (bVar3 != null) {
                g(bVar3);
            }
            I1.b bVar4 = this.f13208b[za.f.g0(32)];
            if (bVar4 != null) {
                e(bVar4);
            }
            I1.b bVar5 = this.f13208b[za.f.g0(64)];
            if (bVar5 != null) {
                i(bVar5);
            }
        }
    }

    public abstract H0 b();

    public void c(H0 h02) {
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            List<Rect> f6 = h02.f13098a.f(i10);
            int g02 = za.f.g0(i10);
            this.f13209c[g02] = (Rect[]) f6.toArray(new Rect[f6.size()]);
            if (i10 != 8) {
                List<Rect> g8 = h02.f13098a.g(i10);
                this.f13210d[g02] = (Rect[]) g8.toArray(new Rect[g8.size()]);
            }
        }
    }

    public void d(int i10, I1.b bVar) {
        if (this.f13208b == null) {
            this.f13208b = new I1.b[10];
        }
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((i10 & i11) != 0) {
                this.f13208b[za.f.g0(i11)] = bVar;
            }
        }
    }

    public void e(I1.b bVar) {
    }

    public abstract void f(I1.b bVar);

    public void g(I1.b bVar) {
    }

    public abstract void h(I1.b bVar);

    public void i(I1.b bVar) {
    }

    public v0(H0 h02) {
        this.f13209c = new Rect[10][];
        this.f13210d = new Rect[10][];
        this.f13207a = h02;
        c(h02);
    }
}
