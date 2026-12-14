package wd;

import Bd.o;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import od.AbstractC4497b;
import od.C4505j;
import od.InterfaceC4504i;
import od.InterfaceC4507l;

/* loaded from: classes.dex */
public final class g implements InterfaceC4507l {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f57029a = Logger.getLogger(g.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f57030b = {0};

    @Override // od.InterfaceC4507l
    public final Class a() {
        return InterfaceC4504i.class;
    }

    @Override // od.InterfaceC4507l
    public final Class b() {
        return InterfaceC4504i.class;
    }

    @Override // od.InterfaceC4507l
    public final Object c(o oVar) {
        Iterator it = ((ConcurrentMap) oVar.f1973b).values().iterator();
        while (it.hasNext()) {
            for (C4505j c4505j : (List) it.next()) {
                AbstractC4497b abstractC4497b = c4505j.f53469f;
                if (abstractC4497b instanceof C5100a) {
                    C5100a c5100a = (C5100a) abstractC4497b;
                    byte[] bArr = c4505j.f53465b;
                    Cd.a a2 = Cd.a.a(bArr == null ? null : Arrays.copyOf(bArr, bArr.length));
                    if (!a2.equals(c5100a.d())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + c5100a.f57013b + " has wrong output prefix (" + c5100a.d() + ") instead of (" + a2 + ")");
                    }
                }
            }
        }
        return new C5105f(oVar);
    }
}
