package Id;

import java.util.Set;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public interface c {
    default Object a(Class cls) {
        return c(t.a(cls));
    }

    InterfaceC5344b b(t tVar);

    default Object c(t tVar) {
        InterfaceC5344b b7 = b(tVar);
        if (b7 == null) {
            return null;
        }
        return b7.get();
    }

    InterfaceC5344b d(t tVar);

    default Set e(t tVar) {
        return (Set) d(tVar).get();
    }

    default InterfaceC5344b f(Class cls) {
        return b(t.a(cls));
    }

    r g(t tVar);

    default r h(Class cls) {
        return g(t.a(cls));
    }
}
