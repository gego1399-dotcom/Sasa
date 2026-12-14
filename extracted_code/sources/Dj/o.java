package dj;

import aj.EnumC1155a;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class o extends Wi.b {

    /* renamed from: a, reason: collision with root package name */
    public final Wi.g f42739a;

    /* renamed from: b, reason: collision with root package name */
    public final long f42740b;

    public o(long j10, Wi.g gVar) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f42740b = j10;
        this.f42739a = gVar;
    }

    @Override // Wi.b
    public final void b(Wi.d dVar) {
        n nVar = new n(dVar);
        dVar.c(nVar);
        Xi.b c2 = this.f42739a.c(nVar, this.f42740b, TimeUnit.MILLISECONDS);
        while (!nVar.compareAndSet(null, c2)) {
            if (nVar.get() != null) {
                if (nVar.get() == EnumC1155a.f19994a) {
                    c2.dispose();
                    return;
                }
                return;
            }
        }
    }
}
