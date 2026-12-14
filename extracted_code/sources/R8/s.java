package R8;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.C5152h;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.y0;

/* loaded from: classes3.dex */
public final /* synthetic */ class s implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final s f13808a;
    private static final SerialDescriptor descriptor;

    static {
        s sVar = new s();
        f13808a = sVar;
        C5159k0 c5159k0 = new C5159k0("com.checkout.components.kmp.rememberme.data.model.RespondChallengeResponse", sVar, 3);
        c5159k0.j("challenge", false);
        c5159k0.j("success", false);
        c5159k0.j("client_token", false);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{d.f13791a, C5152h.f57205a, za.f.Z(y0.f57262a)};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        f fVar = null;
        boolean z5 = true;
        int i10 = 0;
        boolean z6 = false;
        String str = null;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                fVar = (f) a2.G(serialDescriptor, 0, d.f13791a, fVar);
                i10 |= 1;
            } else if (l10 == 1) {
                z6 = a2.C(serialDescriptor, 1);
                i10 |= 2;
            } else {
                if (l10 != 2) {
                    throw new sl.k(l10);
                }
                str = (String) a2.E(serialDescriptor, 2, y0.f57262a, str);
                i10 |= 4;
            }
        }
        a2.c(serialDescriptor);
        return new u(i10, fVar, z6, str);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        u value = (u) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        za.f fVar = (za.f) a2;
        fVar.K(serialDescriptor, 0, d.f13791a, value.f13809a);
        fVar.E(serialDescriptor, 1, value.f13810b);
        fVar.g(serialDescriptor, 2, y0.f57262a, value.f13811c);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
