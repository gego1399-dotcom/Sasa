package wl;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;
import vl.InterfaceC5072a;

/* renamed from: wl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5138a implements KSerializer {
    public abstract Object a();

    public abstract int b(Object obj);

    public abstract Iterator c(Object obj);

    public abstract int d(Object obj);

    @Override // sl.InterfaceC4815a
    public Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    public final Object e(Decoder decoder) {
        Object a2 = a();
        int b7 = b(a2);
        InterfaceC5072a a10 = decoder.a(getDescriptor());
        while (true) {
            int l10 = a10.l(getDescriptor());
            if (l10 == -1) {
                a10.c(getDescriptor());
                return h(a2);
            }
            f(a10, l10 + b7, a2);
        }
    }

    public abstract void f(InterfaceC5072a interfaceC5072a, int i10, Object obj);

    public abstract Object g(Object obj);

    public abstract Object h(Object obj);
}
