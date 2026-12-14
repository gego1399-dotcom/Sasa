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
public final /* synthetic */ class p implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final p f13806a;
    private static final SerialDescriptor descriptor;

    static {
        p pVar = new p();
        f13806a = pVar;
        C5159k0 c5159k0 = new C5159k0("com.checkout.components.kmp.rememberme.data.model.RespondChallengeRequest", pVar, 1);
        c5159k0.j("response", false);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{y0.f57262a};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        String str = null;
        boolean z5 = true;
        int i10 = 0;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else {
                if (l10 != 0) {
                    throw new sl.k(l10);
                }
                str = a2.k(serialDescriptor, 0);
                i10 = 1;
            }
        }
        a2.c(serialDescriptor);
        return new r(i10, str);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        r value = (r) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        ((za.f) a2).L(serialDescriptor, 0, value.f13807a);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
