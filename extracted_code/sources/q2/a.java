package Q2;

import G2.e;
import R2.r;
import V2.B;
import V2.x;
import java.util.concurrent.Executor;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class a extends x {
    public a(e eVar) {
        super(eVar, new r());
    }

    @Override // V2.x
    public final B a(C5398y c5398y) {
        return new b(c5398y, this.f16538b, this.f16537a, this.f16539c, this.f16540d, this.f16541e, 0);
    }

    @Override // V2.x
    public final x b(long j10) {
        this.f16541e = j10;
        return this;
    }

    @Override // V2.x
    public final x c(Executor executor) {
        this.f16539c = executor;
        return this;
    }

    @Override // V2.x
    public final x d(long j10) {
        this.f16540d = j10;
        return this;
    }
}
