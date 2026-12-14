package He;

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

/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f6444a;
    private static final SerialDescriptor descriptor;

    static {
        g0 g0Var = new g0();
        f6444a = g0Var;
        C5159k0 c5159k0 = new C5159k0("com.google.firebase.sessions.Time", g0Var, 3);
        c5159k0.j("ms", false);
        c5159k0.j("us", true);
        c5159k0.j("seconds", true);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        wl.V v10 = wl.V.f57177a;
        return new KSerializer[]{v10, v10, v10};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        int i10 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        boolean z5 = true;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                j10 = a2.e(serialDescriptor, 0);
                i10 |= 1;
            } else if (l10 == 1) {
                j11 = a2.e(serialDescriptor, 1);
                i10 |= 2;
            } else {
                if (l10 != 2) {
                    throw new sl.k(l10);
                }
                j12 = a2.e(serialDescriptor, 2);
                i10 |= 4;
            }
        }
        a2.c(serialDescriptor);
        return new i0(i10, j10, j11, j12);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        i0 value = (i0) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        long j10 = value.f6467a;
        long j11 = value.f6469c;
        long j12 = value.f6468b;
        za.f fVar = (za.f) a2;
        fVar.J(serialDescriptor, 0, j10);
        if (fVar.k(serialDescriptor) || j12 != 1000 * j10) {
            fVar.J(serialDescriptor, 1, j12);
        }
        if (fVar.k(serialDescriptor) || j11 != j10 / 1000) {
            fVar.J(serialDescriptor, 2, j11);
        }
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
