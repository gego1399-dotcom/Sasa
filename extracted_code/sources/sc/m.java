package sc;

import android.os.Bundle;
import android.os.Parcel;
import cc.AbstractC1600a;
import dc.i1;

/* loaded from: classes.dex */
public final class m extends AbstractC1600a implements l {
    @Override // sc.l
    public final void interceptEvent(String str, String str2, Bundle bundle, long j10) {
        Parcel E02 = E0();
        E02.writeString(str);
        E02.writeString(str2);
        i1.c(E02, bundle);
        E02.writeLong(j10);
        J0(2, E02);
    }
}
