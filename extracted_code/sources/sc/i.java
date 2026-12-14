package sc;

import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class i extends AbstractC1600a implements h {
    public i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.ICustomEvaluatorProxy", 3);
    }

    @Override // sc.h
    public final String p(String str, HashMap hashMap) {
        Parcel E02 = E0();
        E02.writeString(str);
        E02.writeMap(hashMap);
        Parcel F02 = F0(2, E02);
        String readString = F02.readString();
        F02.recycle();
        return readString;
    }

    @Override // sc.h
    public final void r0(String str, HashMap hashMap) {
        Parcel E02 = E0();
        E02.writeString(str);
        E02.writeMap(hashMap);
        J0(1, E02);
    }
}
