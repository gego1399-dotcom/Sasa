package R8;

import io.sentry.protocol.User;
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
import wl.N;
import wl.y0;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final d f13791a;
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f13791a = dVar;
        C5159k0 c5159k0 = new C5159k0("com.checkout.components.kmp.rememberme.data.model.CreateChallengeResponse", dVar, 4);
        c5159k0.j(User.JsonKeys.ID, false);
        c5159k0.j("expires_at", false);
        c5159k0.j("attempt_count", false);
        c5159k0.j("max_attempt_count", false);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        y0 y0Var = y0.f57262a;
        N n = N.f57167a;
        return new KSerializer[]{y0Var, y0Var, n, n};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        String str = null;
        String str2 = null;
        boolean z5 = true;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                str = a2.k(serialDescriptor, 0);
                i10 |= 1;
            } else if (l10 == 1) {
                str2 = a2.k(serialDescriptor, 1);
                i10 |= 2;
            } else if (l10 == 2) {
                i11 = a2.i(serialDescriptor, 2);
                i10 |= 4;
            } else {
                if (l10 != 3) {
                    throw new sl.k(l10);
                }
                i12 = a2.i(serialDescriptor, 3);
                i10 |= 8;
            }
        }
        a2.c(serialDescriptor);
        return new f(str, i10, i11, i12, str2);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        f value = (f) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        za.f fVar = (za.f) a2;
        fVar.L(serialDescriptor, 0, value.f13792a);
        fVar.L(serialDescriptor, 1, value.f13793b);
        fVar.I(2, value.f13794c, serialDescriptor);
        fVar.I(3, value.f13795d, serialDescriptor);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
