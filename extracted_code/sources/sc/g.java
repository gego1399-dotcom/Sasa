package sc;

import A.B;
import android.os.Parcel;
import dc.c1;
import dc.i1;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class g extends c1 implements h {
    public g() {
        super("com.google.android.gms.tagmanager.ICustomEvaluatorProxy");
    }

    @Override // dc.c1
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            r0(parcel.readString(), parcel.readHashMap(i1.f42133a));
            parcel2.writeNoException();
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        p(parcel.readString(), parcel.readHashMap(i1.f42133a));
        parcel2.writeNoException();
        parcel2.writeString(null);
        return true;
    }

    @Override // sc.h
    public final String p(String str, HashMap hashMap) {
        HashMap hashMap2 = c.f54867d;
        if (hashMap2.containsKey(str)) {
            B.u(hashMap2.get(str));
            return null;
        }
        B.u(c.a(str, b.class));
        hashMap2.put(str, null);
        return null;
    }

    @Override // sc.h
    public final void r0(String str, HashMap hashMap) {
        InterfaceC4799a interfaceC4799a;
        HashMap hashMap2 = c.f54866c;
        if (hashMap2.containsKey(str)) {
            interfaceC4799a = (InterfaceC4799a) hashMap2.get(str);
        } else {
            interfaceC4799a = (InterfaceC4799a) c.a(str, InterfaceC4799a.class);
            hashMap2.put(str, interfaceC4799a);
        }
        if (interfaceC4799a != null) {
            interfaceC4799a.execute(hashMap);
        }
    }
}
