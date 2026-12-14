package d3;

import F2.InterfaceC0375h;

/* loaded from: classes3.dex */
public abstract class m extends AbstractC2855f {

    /* renamed from: j, reason: collision with root package name */
    public final long f41809j;

    public m(InterfaceC0375h interfaceC0375h, F2.l lVar, androidx.media3.common.b bVar, int i10, Object obj, long j10, long j11, long j12) {
        super(interfaceC0375h, lVar, 1, bVar, i10, obj, j10, j11);
        bVar.getClass();
        this.f41809j = j12;
    }

    public long a() {
        long j10 = this.f41809j;
        if (j10 != -1) {
            return j10 + 1;
        }
        return -1L;
    }

    public abstract boolean c();
}
