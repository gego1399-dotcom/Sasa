package Ig;

import java.io.Closeable;
import java.util.Arrays;

/* loaded from: classes4.dex */
public abstract class y implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public int f8070a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f8071b;

    /* renamed from: c, reason: collision with root package name */
    public String[] f8072c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f8073d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8074e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8075f;

    public y() {
        this.f8071b = new int[32];
        this.f8072c = new String[32];
        this.f8073d = new int[32];
    }

    public abstract void D();

    public abstract void F();

    public abstract void I0();

    public abstract void N();

    public abstract void N0();

    public abstract String W0();

    public final String a() {
        return S.c(this.f8070a, this.f8071b, this.f8072c, this.f8073d);
    }

    public abstract boolean b();

    public abstract void c();

    public abstract x d();

    public abstract y e();

    public abstract void f();

    public final void g(int i10) {
        int i11 = this.f8070a;
        int[] iArr = this.f8071b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new C0533t("Nesting too deep at " + a());
            }
            this.f8071b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f8072c;
            this.f8072c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f8073d;
            this.f8073d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f8071b;
        int i12 = this.f8070a;
        this.f8070a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int h(w wVar);

    public abstract boolean hasNext();

    public abstract int i(w wVar);

    public abstract void j();

    public final void k(String str) {
        StringBuilder o3 = j0.f.o(str, " at path ");
        o3.append(a());
        throw new u(o3.toString());
    }

    public final C0533t l(Object obj, Object obj2) {
        if (obj == null) {
            return new C0533t("Expected " + obj2 + " but was null at path " + a());
        }
        return new C0533t("Expected " + obj2 + " but was " + obj + ", a " + obj.getClass().getName() + ", at path " + a());
    }

    public abstract double nextDouble();

    public abstract int nextInt();

    public abstract long nextLong();

    public y(y yVar) {
        this.f8070a = yVar.f8070a;
        this.f8071b = (int[]) yVar.f8071b.clone();
        this.f8072c = (String[]) yVar.f8072c.clone();
        this.f8073d = (int[]) yVar.f8073d.clone();
        this.f8074e = yVar.f8074e;
        this.f8075f = yVar.f8075f;
    }
}
