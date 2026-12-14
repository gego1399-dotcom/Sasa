package Vb;

import android.os.Parcel;
import cc.AbstractC1600a;
import cc.j;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
public final class g extends AbstractC1600a {
    public final Ub.c N0(Ub.c cVar, String str, int i10, Ub.c cVar2) {
        Parcel I02 = I0();
        j.b(I02, cVar);
        I02.writeString(str);
        I02.writeInt(i10);
        j.b(I02, cVar2);
        Parcel G02 = G0(2, I02);
        Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
        G02.recycle();
        return G03;
    }

    public final Ub.c O0(Ub.c cVar, String str, int i10, Ub.c cVar2) {
        Parcel I02 = I0();
        j.b(I02, cVar);
        I02.writeString(str);
        I02.writeInt(i10);
        j.b(I02, cVar2);
        Parcel G02 = G0(3, I02);
        Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
        G02.recycle();
        return G03;
    }
}
