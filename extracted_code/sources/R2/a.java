package R2;

import C2.P;
import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class a implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f13233a;

    public a(c cVar) {
        this.f13233a = cVar;
    }

    @Override // R2.t
    public final void a() {
        this.f13233a.f13251e.remove(this);
    }

    @Override // R2.t
    public final boolean e(Uri uri, C3.h hVar, boolean z5) {
        b bVar;
        c cVar = this.f13233a;
        HashMap hashMap = cVar.f13250d;
        if (cVar.f13258l == null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            o oVar = cVar.f13256j;
            String str = P.f2293a;
            List list = oVar.f13348e;
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                b bVar2 = (b) hashMap.get(((n) list.get(i11)).f13340a);
                if (bVar2 != null && elapsedRealtime < bVar2.f13241h) {
                    i10++;
                }
            }
            g3.h hVar2 = new g3.h(1, 0, cVar.f13256j.f13348e.size(), i10);
            cVar.f13249c.getClass();
            S3.f f6 = x5.f.f(hVar2, hVar);
            if (f6 != null && f6.f14990b == 2 && (bVar = (b) hashMap.get(uri)) != null) {
                return b.a(bVar, f6.f14989a);
            }
        }
        return false;
    }
}
