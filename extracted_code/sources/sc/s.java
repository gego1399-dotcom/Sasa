package sc;

import android.content.Intent;
import android.os.Parcel;
import cc.AbstractC1600a;
import dc.i1;

/* loaded from: classes.dex */
public final class s extends AbstractC1600a implements q {
    @Override // sc.q
    public final void initialize(Ub.c cVar, n nVar, h hVar) {
        Parcel E02 = E0();
        i1.b(E02, cVar);
        i1.b(E02, nVar);
        i1.b(E02, hVar);
        J0(1, E02);
    }

    @Override // sc.q
    public final void previewIntent(Intent intent, Ub.c cVar, Ub.c cVar2, n nVar, h hVar) {
        Parcel E02 = E0();
        i1.c(E02, intent);
        i1.b(E02, cVar);
        i1.b(E02, cVar2);
        i1.b(E02, nVar);
        i1.b(E02, hVar);
        J0(3, E02);
    }
}
