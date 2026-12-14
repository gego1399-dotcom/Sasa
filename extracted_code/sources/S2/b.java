package S2;

import C2.P;
import H2.i;
import P4.y;
import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import z2.F;

/* loaded from: classes3.dex */
public final class b extends i {
    public final Context n;

    /* renamed from: o, reason: collision with root package name */
    public final int f14930o;

    public b(Context context) {
        super(new H2.f[1], new a[1]);
        this.n = context;
        this.f14930o = -1;
    }

    @Override // H2.i
    public final H2.f f() {
        return new H2.f(1);
    }

    @Override // H2.i
    public final H2.g g() {
        return new a(this);
    }

    @Override // H2.i
    public final H2.d h(Throwable th2) {
        return new c("Unexpected decode error", th2);
    }

    @Override // H2.i
    public final H2.d i(H2.f fVar, H2.g gVar, boolean z5) {
        a aVar = (a) gVar;
        ByteBuffer byteBuffer = fVar.f6104d;
        byteBuffer.getClass();
        y.x(byteBuffer.hasArray());
        y.k(byteBuffer.arrayOffset() == 0);
        try {
            int i10 = this.f14930o;
            if (i10 == -1) {
                Context context = this.n;
                if (context != null) {
                    Point y6 = P.y(context);
                    int i11 = y6.x;
                    int i12 = y6.y;
                    androidx.media3.common.b bVar = fVar.f6102b;
                    if (bVar != null) {
                        int i13 = bVar.f21793M;
                        if (i13 != -1) {
                            i11 *= i13;
                        }
                        int i14 = bVar.f21794N;
                        if (i14 != -1) {
                            i12 *= i14;
                        }
                    }
                    i10 = (Math.max(i11, i12) * 2) - 1;
                } else {
                    i10 = 4096;
                }
            }
            aVar.f14928d = Qb.a.i(byteBuffer.remaining(), i10, byteBuffer.array());
            aVar.f6109b = fVar.f6106f;
            return null;
        } catch (F e10) {
            return new c("Could not decode image data with BitmapFactory.", e10);
        } catch (IOException e11) {
            return new c(e11);
        }
    }
}
