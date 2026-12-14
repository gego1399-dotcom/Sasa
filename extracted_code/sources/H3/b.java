package H3;

import hd.J;
import java.util.List;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final J f6125a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6126b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6127c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6128d;

    public b(List list, long j10, long j11) {
        this.f6125a = J.D(list);
        this.f6126b = j10;
        this.f6127c = j11;
        long j12 = -9223372036854775807L;
        if (j10 != -9223372036854775807L && j11 != -9223372036854775807L) {
            j12 = j10 + j11;
        }
        this.f6128d = j12;
    }
}
