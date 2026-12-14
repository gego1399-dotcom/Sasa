package d3;

import F2.D;
import F2.InterfaceC0375h;
import P4.y;
import Rj.J;
import V2.r;

/* renamed from: d3.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2861l extends AbstractC2855f {

    /* renamed from: j, reason: collision with root package name */
    public final C2854e f41806j;

    /* renamed from: k, reason: collision with root package name */
    public r f41807k;

    /* renamed from: l, reason: collision with root package name */
    public long f41808l;
    public volatile boolean m;

    public C2861l(InterfaceC0375h interfaceC0375h, F2.l lVar, androidx.media3.common.b bVar, int i10, Object obj, C2854e c2854e) {
        super(interfaceC0375h, lVar, 2, bVar, i10, obj, -9223372036854775807L, -9223372036854775807L);
        this.f41806j = c2854e;
    }

    @Override // g3.l
    public final void b() {
        if (this.f41808l == 0) {
            this.f41806j.b(this.f41807k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            F2.l b7 = this.f41765b.b(this.f41808l);
            D d7 = this.f41772i;
            k3.k kVar = new k3.k(d7, b7.f4847f, d7.d(b7));
            while (!this.m) {
                try {
                    int d8 = this.f41806j.f41754a.d(kVar, C2854e.f41753k);
                    boolean z5 = false;
                    y.x(d8 != 1);
                    if (d8 == 0) {
                        z5 = true;
                    }
                    if (!z5) {
                        break;
                    }
                } finally {
                    this.f41808l = kVar.f50472d - this.f41765b.f4847f;
                    this.f41806j.a();
                }
            }
        } finally {
            J.h(this.f41772i);
        }
    }

    @Override // g3.l
    public final void k() {
        this.m = true;
    }
}
