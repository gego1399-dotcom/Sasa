package wl;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* renamed from: wl.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5139a0 extends AbstractC5138a {

    /* renamed from: a, reason: collision with root package name */
    public final KSerializer f57191a;

    /* renamed from: b, reason: collision with root package name */
    public final KSerializer f57192b;

    public AbstractC5139a0(KSerializer kSerializer, KSerializer kSerializer2) {
        this.f57191a = kSerializer;
        this.f57192b = kSerializer2;
    }

    @Override // wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        Map builder = (Map) obj;
        Intrinsics.d(builder, "builder");
        Object G5 = interfaceC5072a.G(getDescriptor(), i10, this.f57191a, null);
        int l10 = interfaceC5072a.l(getDescriptor());
        if (l10 != i10 + 1) {
            throw new IllegalArgumentException(j0.f.g(i10, "Value must follow key in a map, index for key: ", l10, ", returned index for value: ").toString());
        }
        boolean containsKey = builder.containsKey(G5);
        KSerializer kSerializer = this.f57192b;
        builder.put(G5, (!containsKey || (kSerializer.getDescriptor().l() instanceof ul.g)) ? interfaceC5072a.G(getDescriptor(), l10, kSerializer, null) : interfaceC5072a.G(getDescriptor(), l10, kSerializer, kotlin.collections.y.o(G5, builder)));
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        d(obj);
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC5073b s6 = encoder.s(descriptor);
        Iterator c2 = c(obj);
        int i10 = 0;
        while (c2.hasNext()) {
            Map.Entry entry = (Map.Entry) c2.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            za.f fVar = (za.f) s6;
            fVar.K(getDescriptor(), i10, this.f57191a, key);
            i10 += 2;
            fVar.K(getDescriptor(), i11, this.f57192b, value);
        }
        s6.c(descriptor);
    }
}
