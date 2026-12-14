package Q0;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import y.C5252J;

/* loaded from: classes3.dex */
public final class E implements N {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f12552b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I f12553c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N f12555e;

    public /* synthetic */ E(N n, I i10, int i11, N n3, int i12) {
        this.f12551a = i12;
        this.f12553c = i10;
        this.f12554d = i11;
        this.f12555e = n3;
        this.f12552b = n;
    }

    @Override // Q0.N
    public final Map a() {
        switch (this.f12551a) {
        }
        return this.f12552b.a();
    }

    @Override // Q0.N
    public final void b() {
        switch (this.f12551a) {
            case 0:
                int i10 = this.f12554d;
                I i11 = this.f12553c;
                i11.f12565e = i10;
                this.f12555e.b();
                C5252J c5252j = i11.f12572l;
                long[] jArr = c5252j.f57870a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j10 = jArr[i12];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((255 & j10) < 128) {
                                    int i15 = (i12 << 3) + i14;
                                    Object obj = c5252j.f57871b[i15];
                                    l0 l0Var = (l0) c5252j.f57872c[i15];
                                    int k10 = i11.m.k(obj);
                                    if (k10 < 0 || k10 >= i11.f12565e) {
                                        l0Var.dispose();
                                        c5252j.l(i15);
                                    }
                                }
                                j10 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            }
                        }
                        if (i12 == length) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
                break;
            default:
                int i16 = this.f12554d;
                I i17 = this.f12553c;
                i17.f12564d = i16;
                this.f12555e.b();
                i17.d(i17.f12564d);
                break;
        }
    }

    @Override // Q0.N
    public final Function1 c() {
        switch (this.f12551a) {
        }
        return this.f12552b.c();
    }

    @Override // Q0.N
    public final int getHeight() {
        switch (this.f12551a) {
        }
        return this.f12552b.getHeight();
    }

    @Override // Q0.N
    public final int getWidth() {
        switch (this.f12551a) {
        }
        return this.f12552b.getWidth();
    }
}
