package F0;

import A.P;
import A.s0;
import A0.C0065i;
import A0.C0070n;
import C0.b;
import C0.d;
import S0.M;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import q1.t;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public C0065i f4778a;

    /* renamed from: b, reason: collision with root package name */
    public C0070n f4779b;

    /* renamed from: c, reason: collision with root package name */
    public float f4780c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public t f4781d = t.f54259a;

    public a() {
        new P(7, this);
    }

    public abstract void a(float f6);

    public abstract void b(C0070n c0070n);

    public final void c(M m, long j10, float f6, C0070n c0070n) {
        b bVar = m.f14674a;
        if (this.f4780c != f6) {
            a(f6);
            this.f4780c = f6;
        }
        if (!Intrinsics.areEqual(this.f4779b, c0070n)) {
            b(c0070n);
            this.f4779b = c0070n;
        }
        t layoutDirection = m.getLayoutDirection();
        if (this.f4781d != layoutDirection) {
            this.f4781d = layoutDirection;
        }
        int i10 = (int) (j10 >> 32);
        float intBitsToFloat = Float.intBitsToFloat((int) (bVar.d() >> 32)) - Float.intBitsToFloat(i10);
        int i11 = (int) (j10 & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (bVar.d() & 4294967295L)) - Float.intBitsToFloat(i11);
        ((s0) bVar.f2201b.f28677b).F(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, intBitsToFloat, intBitsToFloat2);
        if (f6 > BitmapDescriptorFactory.HUE_RED) {
            try {
                if (Float.intBitsToFloat(i10) > BitmapDescriptorFactory.HUE_RED && Float.intBitsToFloat(i11) > BitmapDescriptorFactory.HUE_RED) {
                    e(m);
                }
            } finally {
                ((s0) bVar.f2201b.f28677b).F(-0.0f, -0.0f, -intBitsToFloat, -intBitsToFloat2);
            }
        }
    }

    public abstract long d();

    public abstract void e(d dVar);
}
