package wd;

import Ad.C0080b;
import Ad.s0;
import Em.X;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import od.AbstractC4508m;
import od.InterfaceC4504i;
import pd.C4583d;
import sd.AbstractC4800a;
import vd.C5053a;
import vd.C5054b;
import vd.h;
import vd.i;
import vd.j;
import vd.k;
import vd.p;

/* renamed from: wd.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5104e {
    static {
        k[] kVarArr = {new C4583d(10, InterfaceC4504i.class)};
        HashMap hashMap = new HashMap();
        k kVar = kVarArr[0];
        Class cls = kVar.f56805a;
        if (hashMap.containsKey(cls)) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
        }
        hashMap.put(cls, kVar);
        Class cls2 = kVarArr[0].f56805a;
        Collections.unmodifiableMap(hashMap);
        int i10 = s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() {
        AbstractC4508m.g(new g());
        AbstractC4508m.e(new pd.f(), true);
        if (AbstractC4800a.a()) {
            return;
        }
        AbstractC4508m.e(new pd.f(C0080b.class, new k[]{new C4583d(9, InterfaceC4504i.class)}, 9), true);
        j jVar = AbstractC5103d.f57022a;
        h hVar = h.f56802b;
        j jVar2 = AbstractC5103d.f57022a;
        synchronized (hVar) {
            X x10 = new X((p) hVar.f56803a.get());
            x10.n(jVar2);
            hVar.f56803a.set(new p(x10));
        }
        i iVar = AbstractC5103d.f57023b;
        synchronized (hVar) {
            X x11 = new X((p) hVar.f56803a.get());
            x11.m(iVar);
            hVar.f56803a.set(new p(x11));
        }
        C5054b c5054b = AbstractC5103d.f57024c;
        synchronized (hVar) {
            X x12 = new X((p) hVar.f56803a.get());
            x12.l(c5054b);
            hVar.f56803a.set(new p(x12));
        }
        C5053a c5053a = AbstractC5103d.f57025d;
        synchronized (hVar) {
            X x13 = new X((p) hVar.f56803a.get());
            x13.k(c5053a);
            hVar.f56803a.set(new p(x13));
        }
    }
}
