package M2;

import C2.P;
import P4.y;
import hd.J;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.common.b f10110a;

    /* renamed from: b, reason: collision with root package name */
    public final J f10111b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10112c;

    /* renamed from: d, reason: collision with root package name */
    public final List f10113d;

    /* renamed from: e, reason: collision with root package name */
    public final j f10114e;

    public m(androidx.media3.common.b bVar, List list, s sVar, List list2) {
        y.k(!list.isEmpty());
        this.f10110a = bVar;
        this.f10111b = J.D(list);
        this.f10113d = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f10114e = sVar.a(this);
        long j10 = sVar.f10131c;
        long j11 = sVar.f10130b;
        String str = P.f2293a;
        this.f10112c = P.Z(j10, 1000000L, j11, RoundingMode.DOWN);
    }

    public abstract String b();

    public abstract L2.j c();

    public abstract j d();
}
