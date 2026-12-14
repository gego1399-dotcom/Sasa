package wl;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* renamed from: wl.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5170t extends AbstractC5138a {

    /* renamed from: a, reason: collision with root package name */
    public final KSerializer f57249a;

    public AbstractC5170t(KSerializer kSerializer) {
        this.f57249a = kSerializer;
    }

    @Override // wl.AbstractC5138a
    public void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        i(i10, obj, interfaceC5072a.G(getDescriptor(), i10, this.f57249a, null));
    }

    public abstract void i(int i10, Object obj, Object obj2);

    @Override // sl.i
    public void serialize(Encoder encoder, Object obj) {
        int d7 = d(obj);
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC5073b s6 = encoder.s(descriptor);
        Iterator c2 = c(obj);
        for (int i10 = 0; i10 < d7; i10++) {
            ((za.f) s6).K(getDescriptor(), i10, this.f57249a, c2.next());
        }
        s6.c(descriptor);
    }
}
