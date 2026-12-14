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
import wl.y0;

/* loaded from: classes.dex */
public final /* synthetic */ class M implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final M f6344a;
    private static final SerialDescriptor descriptor;

    static {
        M m = new M();
        f6344a = m;
        C5159k0 c5159k0 = new C5159k0("com.google.firebase.sessions.SessionDetails", m, 4);
        c5159k0.j("sessionId", false);
        c5159k0.j("firstSessionId", false);
        c5159k0.j("sessionIndex", false);
        c5159k0.j("sessionStartTimestampUs", false);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        y0 y0Var = y0.f57262a;
        return new KSerializer[]{y0Var, y0Var, wl.N.f57167a, wl.V.f57177a};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        int i10 = 0;
        int i11 = 0;
        String str = null;
        String str2 = null;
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
                i11 = a2.i(serialDescriptor, 2);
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
        return new O(i10, str, str2, i11, j10);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        O value = (O) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        za.f fVar = (za.f) a2;
        fVar.L(serialDescriptor, 0, value.f6345a);
        fVar.L(serialDescriptor, 1, value.f6346b);
        fVar.I(2, value.f6347c, serialDescriptor);
        fVar.J(serialDescriptor, 3, value.f6348d);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
