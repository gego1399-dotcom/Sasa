package Tl;

import Vl.AbstractC1011b;
import Vl.C1019j;
import Vl.u;
import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* loaded from: classes4.dex */
public final class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15838a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15839b;

    /* renamed from: c, reason: collision with root package name */
    public final C1019j f15840c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f15841d;

    /* renamed from: e, reason: collision with root package name */
    public final Closeable f15842e;

    public a(boolean z5, int i10) {
        this.f15838a = i10;
        switch (i10) {
            case 1:
                this.f15839b = z5;
                C1019j c1019j = new C1019j();
                this.f15840c = c1019j;
                Inflater inflater = new Inflater(true);
                this.f15841d = inflater;
                this.f15842e = new u(AbstractC1011b.c(c1019j), inflater);
                break;
            default:
                this.f15839b = z5;
                C1019j c1019j2 = new C1019j();
                this.f15840c = c1019j2;
                Deflater deflater = new Deflater(-1, true);
                this.f15841d = deflater;
                this.f15842e = new Ml.e(c1019j2, deflater);
                break;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f15838a) {
            case 0:
                ((Ml.e) this.f15842e).close();
                break;
            default:
                ((u) this.f15842e).close();
                break;
        }
    }
}
