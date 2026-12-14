package A0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;
import z0.C5366d;

/* renamed from: A0.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0067k {

    /* renamed from: a, reason: collision with root package name */
    public final Path f309a;

    /* renamed from: b, reason: collision with root package name */
    public RectF f310b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f311c;

    /* renamed from: d, reason: collision with root package name */
    public Matrix f312d;

    public C0067k(Path path) {
        this.f309a = path;
    }

    public static void a(C0067k c0067k, C5366d c5366d) {
        J[] jArr = J.f237a;
        if (c0067k.f310b == null) {
            c0067k.f310b = new RectF();
        }
        RectF rectF = c0067k.f310b;
        Intrinsics.checkNotNull(rectF);
        float f6 = c5366d.f58664a;
        long j10 = c5366d.f58671h;
        long j11 = c5366d.f58670g;
        long j12 = c5366d.f58669f;
        long j13 = c5366d.f58668e;
        rectF.set(f6, c5366d.f58665b, c5366d.f58666c, c5366d.f58667d);
        if (c0067k.f311c == null) {
            c0067k.f311c = new float[8];
        }
        float[] fArr = c0067k.f311c;
        Intrinsics.checkNotNull(fArr);
        fArr[0] = Float.intBitsToFloat((int) (j13 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j13 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j12 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j12 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j11 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j11 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j10 >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j10 & 4294967295L));
        Path path = c0067k.f309a;
        RectF rectF2 = c0067k.f310b;
        Intrinsics.checkNotNull(rectF2);
        float[] fArr2 = c0067k.f311c;
        Intrinsics.checkNotNull(fArr2);
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    public final C5365c b() {
        if (this.f310b == null) {
            this.f310b = new RectF();
        }
        RectF rectF = this.f310b;
        Intrinsics.checkNotNull(rectF);
        this.f309a.computeBounds(rectF, true);
        return new C5365c(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void c(float f6, float f10) {
        this.f309a.lineTo(f6, f10);
    }

    public final boolean d(C0067k c0067k, C0067k c0067k2, int i10) {
        Path.Op op = i10 == 0 ? Path.Op.DIFFERENCE : i10 == 1 ? Path.Op.INTERSECT : i10 == 4 ? Path.Op.REVERSE_DIFFERENCE : i10 == 2 ? Path.Op.UNION : Path.Op.XOR;
        if (!(c0067k instanceof C0067k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = c0067k.f309a;
        if (c0067k2 instanceof C0067k) {
            return this.f309a.op(path, c0067k2.f309a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void e() {
        this.f309a.reset();
    }
}
