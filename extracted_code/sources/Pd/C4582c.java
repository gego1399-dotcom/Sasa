package pd;

import Bd.o;
import java.util.logging.Logger;
import od.InterfaceC4496a;
import od.InterfaceC4507l;

/* renamed from: pd.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4582c implements InterfaceC4507l {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f53960a = Logger.getLogger(C4582c.class.getName());

    @Override // od.InterfaceC4507l
    public final Class a() {
        return InterfaceC4496a.class;
    }

    @Override // od.InterfaceC4507l
    public final Class b() {
        return InterfaceC4496a.class;
    }

    @Override // od.InterfaceC4507l
    public final Object c(o oVar) {
        return new C4581b(oVar);
    }
}
