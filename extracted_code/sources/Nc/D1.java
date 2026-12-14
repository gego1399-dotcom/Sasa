package nc;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class D1 {

    /* renamed from: a, reason: collision with root package name */
    public final E1 f52263a;

    /* renamed from: b, reason: collision with root package name */
    public int f52264b = 1;

    /* renamed from: c, reason: collision with root package name */
    public long f52265c = a();

    public D1(E1 e12) {
        this.f52263a = e12;
    }

    public final long a() {
        E1 e12 = this.f52263a;
        Preconditions.checkNotNull(e12);
        long longValue = ((Long) AbstractC4427z.f52991v.a(null)).longValue();
        long longValue2 = ((Long) AbstractC4427z.f52993w.a(null)).longValue();
        for (int i10 = 1; i10 < this.f52264b; i10++) {
            longValue += longValue;
            if (longValue >= longValue2) {
                break;
            }
        }
        return Math.min(longValue, longValue2) + e12.e().currentTimeMillis();
    }
}
