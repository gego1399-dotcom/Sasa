package R8;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.y0;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final g f13796a;
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f13796a = gVar;
        C5159k0 c5159k0 = new C5159k0("com.checkout.components.kmp.rememberme.data.model.CreateHintRequest", gVar, 2);
        c5159k0.j("type", false);
        c5159k0.j("email", false);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        y0 y0Var = y0.f57262a;
        return new KSerializer[]{y0Var, y0Var};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        String str = null;
        boolean z5 = true;
        int i10 = 0;
        String str2 = null;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                str = a2.k(serialDescriptor, 0);
                i10 |= 1;
            } else {
                if (l10 != 1) {
                    throw new sl.k(l10);
                }
                str2 = a2.k(serialDescriptor, 1);
                i10 |= 2;
            }
        }
        a2.c(serialDescriptor);
        return new i(i10, str, str2);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        i value = (i) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        za.f fVar = (za.f) a2;
        fVar.L(serialDescriptor, 0, value.f13797a);
        fVar.L(serialDescriptor, 1, value.f13798b);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
