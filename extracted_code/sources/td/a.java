package td;

import Ad.F;
import Ad.s0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import od.AbstractC4508m;
import od.InterfaceC4498c;
import pd.C4583d;
import pd.f;
import sd.AbstractC4800a;
import vd.k;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f55173a = 0;

    static {
        int i10 = 8;
        Class<InterfaceC4498c> cls = InterfaceC4498c.class;
        k[] kVarArr = {new C4583d(i10, cls)};
        HashMap hashMap = new HashMap();
        k kVar = kVarArr[0];
        Class cls2 = kVar.f56805a;
        if (hashMap.containsKey(cls2)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls2.getCanonicalName());
        }
        hashMap.put(cls2, kVar);
        Class cls3 = kVarArr[0].f56805a;
        Collections.unmodifiableMap(hashMap);
        int i11 = s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            AbstractC4508m.g(new c());
            if (AbstractC4800a.a()) {
                return;
            }
            AbstractC4508m.e(new f(F.class, new k[]{new C4583d(i10, cls)}, i10), true);
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }
}
