package ci;

import android.content.Context;
import com.google.android.gms.maps.model.MarkerOptions;
import dc.C2914i0;

/* renamed from: ci.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1622f extends Ye.q {
    public final C1624g u;

    public C1622f(Context context, C2914i0 c2914i0, We.c cVar, C1624g c1624g) {
        super(context, c2914i0, cVar);
        this.u = c1624g;
    }

    @Override // Ye.q
    public final void i(C1611G c1611g, MarkerOptions markerOptions) {
        c1611g.f(markerOptions);
    }

    @Override // Ye.q
    public final void j(C1611G c1611g, lc.f fVar) {
        C1632k c1632k = this.u.f23914i;
        if (c1632k != null) {
            J j10 = c1632k.f23964s;
            j10.getClass();
            if (j10.f23799a.get(c1611g.f23782d) == c1611g) {
                String str = c1611g.f23782d;
                j10.f23800b.put(str, new H(fVar, c1611g.f23783e));
                j10.f23801c.put(fVar.a(), str);
            }
        }
    }
}
