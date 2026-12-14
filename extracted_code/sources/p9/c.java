package P9;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import v9.o;
import vl.InterfaceC5072a;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.y0;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final c f12403a;
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f12403a = cVar;
        C5159k0 c5159k0 = new C5159k0("com.checkout.components.rememberme.utils.JWTTokenEncoder.Header", cVar, 2);
        c5159k0.j("alg", false);
        c5159k0.j("typ", false);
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
        return new o(str, str2, i10);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        o value = (o) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        za.f fVar = (za.f) encoder.a(serialDescriptor);
        fVar.L(serialDescriptor, 0, value.f56755a);
        fVar.L(serialDescriptor, 1, value.f56756b);
        fVar.c(serialDescriptor);
    }
}
