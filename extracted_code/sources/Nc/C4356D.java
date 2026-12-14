package nc;

import android.os.Parcel;
import cc.AbstractC1600a;
import java.util.List;

/* renamed from: nc.D, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4356D extends AbstractC1600a implements InterfaceC4357E {
    @Override // nc.InterfaceC4357E
    public final void Q(List list) {
        Parcel I02 = I0();
        I02.writeTypedList(list);
        M0(I02);
    }
}
