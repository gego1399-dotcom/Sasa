package P9;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import v9.p;
import vl.InterfaceC5072a;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.V;
import wl.y0;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final e f12404a;
    private static final SerialDescriptor descriptor;

    static {
        e eVar = new e();
        f12404a = eVar;
        C5159k0 c5159k0 = new C5159k0("com.checkout.components.rememberme.utils.JWTTokenEncoder.Payload", eVar, 4);
        c5159k0.j("email", false);
        c5159k0.j("phone", false);
        c5159k0.j("country_code", false);
        c5159k0.j("iat", false);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        y0 y0Var = y0.f57262a;
        return new KSerializer[]{y0Var, y0Var, y0Var, V.f57177a};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        int i10 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        long j10 = 0;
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
                str3 = a2.k(serialDescriptor, 2);
                i10 |= 4;
            } else {
                if (l10 != 3) {
                    throw new sl.k(l10);
                }
                j10 = a2.e(serialDescriptor, 3);
                i10 |= 8;
            }
        }
        a2.c(serialDescriptor);
        return new p(i10, str, str2, str3, j10);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        p value = (p) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        za.f fVar = (za.f) encoder.a(serialDescriptor);
        fVar.L(serialDescriptor, 0, value.f56758a);
        fVar.L(serialDescriptor, 1, value.f56759b);
        fVar.L(serialDescriptor, 2, value.f56760c);
        fVar.J(serialDescriptor, 3, value.f56761d);
        fVar.c(serialDescriptor);
    }
}
