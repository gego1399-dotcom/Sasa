package M2;

import Fi.N;
import android.net.Uri;
import hd.J;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l extends m {

    /* renamed from: f, reason: collision with root package name */
    public final j f10108f;

    /* renamed from: g, reason: collision with root package name */
    public final N f10109g;

    public l(androidx.media3.common.b bVar, J j10, r rVar, ArrayList arrayList) {
        super(bVar, j10, rVar, arrayList);
        Uri.parse(((b) j10.get(0)).f10059a);
        long j11 = rVar.f10128e;
        j jVar = j11 <= 0 ? null : new j(null, rVar.f10127d, j11);
        this.f10108f = jVar;
        this.f10109g = jVar == null ? new N(18, new j(null, 0L, -1L)) : null;
    }

    @Override // M2.m
    public final String b() {
        return null;
    }

    @Override // M2.m
    public final L2.j c() {
        return this.f10109g;
    }

    @Override // M2.m
    public final j d() {
        return this.f10108f;
    }
}
