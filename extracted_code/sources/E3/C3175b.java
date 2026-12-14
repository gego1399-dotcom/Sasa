package e3;

import H2.g;
import H2.i;
import H3.f;
import H3.j;
import H3.m;
import P4.y;
import java.nio.ByteBuffer;

/* renamed from: e3.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3175b extends i implements f {
    public final m n;

    public C3175b(m mVar) {
        super(new j[2], new H3.d[2]);
        int i10 = this.f6118g;
        H2.f[] fVarArr = this.f6116e;
        y.x(i10 == fVarArr.length);
        for (H2.f fVar : fVarArr) {
            fVar.m(1024);
        }
        this.n = mVar;
    }

    @Override // H3.f
    public final void a(long j10) {
    }

    @Override // H2.i
    public final H2.f f() {
        return new j(1);
    }

    @Override // H2.i
    public final g g() {
        return new H3.d(this);
    }

    @Override // H2.i
    public final H2.d h(Throwable th2) {
        return new H3.g("Unexpected decode error", th2);
    }

    @Override // H2.i
    public final H2.d i(H2.f fVar, g gVar, boolean z5) {
        j jVar = (j) fVar;
        H3.d dVar = (H3.d) gVar;
        try {
            ByteBuffer byteBuffer = jVar.f6104d;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            m mVar = this.n;
            if (z5) {
                mVar.reset();
            }
            H3.e D10 = mVar.D(0, limit, array);
            long j10 = jVar.f6106f;
            long j11 = jVar.f6148i;
            dVar.f6109b = j10;
            dVar.f6132d = D10;
            if (j11 != Long.MAX_VALUE) {
                j10 = j11;
            }
            dVar.f6133e = j10;
            dVar.f6110c = false;
            return null;
        } catch (H3.g e10) {
            return e10;
        }
    }
}
