package od;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.logging.Logger;

/* renamed from: od.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4497b {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f53454a = new byte[0];

    public static C4502g a(String str) {
        Map unmodifiableMap;
        Logger logger = AbstractC4508m.f53471a;
        synchronized (AbstractC4508m.class) {
            unmodifiableMap = Collections.unmodifiableMap(AbstractC4508m.f53476f);
        }
        C4502g c4502g = (C4502g) unmodifiableMap.get(str);
        if (c4502g != null) {
            return c4502g;
        }
        throw new GeneralSecurityException("cannot find key template: ".concat(str));
    }

    public abstract AbstractC4497b b();
}
