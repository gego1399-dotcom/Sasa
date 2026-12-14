package wl;

import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oi.C4528d;
import q1.AbstractC4630b;
import vl.InterfaceC5072a;

/* loaded from: classes4.dex */
public final class z0 implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public final KSerializer f57269a;

    /* renamed from: b, reason: collision with root package name */
    public final KSerializer f57270b;

    /* renamed from: c, reason: collision with root package name */
    public final KSerializer f57271c;

    /* renamed from: d, reason: collision with root package name */
    public final ul.h f57272d = AbstractC4630b.e("kotlin.Triple", new SerialDescriptor[0], new C4528d(13, this));

    public z0(KSerializer kSerializer, KSerializer kSerializer2, KSerializer kSerializer3) {
        this.f57269a = kSerializer;
        this.f57270b = kSerializer2;
        this.f57271c = kSerializer3;
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        ul.h hVar = this.f57272d;
        InterfaceC5072a a2 = decoder.a(hVar);
        Object obj = AbstractC5155i0.f57211c;
        Object obj2 = obj;
        Object obj3 = obj2;
        Object obj4 = obj3;
        while (true) {
            int l10 = a2.l(hVar);
            if (l10 == -1) {
                a2.c(hVar);
                if (obj2 == obj) {
                    throw new sl.h("Element 'first' is missing");
                }
                if (obj3 == obj) {
                    throw new sl.h("Element 'second' is missing");
                }
                if (obj4 != obj) {
                    return new Triple(obj2, obj3, obj4);
                }
                throw new sl.h("Element 'third' is missing");
            }
            if (l10 == 0) {
                obj2 = a2.G(hVar, 0, this.f57269a, null);
            } else if (l10 == 1) {
                obj3 = a2.G(hVar, 1, this.f57270b, null);
            } else {
                if (l10 != 2) {
                    throw new sl.h(j0.f.f(l10, "Unexpected index "));
                }
                obj4 = a2.G(hVar, 2, this.f57271c, null);
            }
        }
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return this.f57272d;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        Triple value = (Triple) obj;
        Intrinsics.d(value, "value");
        ul.h hVar = this.f57272d;
        za.f fVar = (za.f) encoder.a(hVar);
        fVar.K(hVar, 0, this.f57269a, value.getFirst());
        fVar.K(hVar, 1, this.f57270b, value.getSecond());
        fVar.K(hVar, 2, this.f57271c, value.getThird());
        fVar.c(hVar);
    }
}
