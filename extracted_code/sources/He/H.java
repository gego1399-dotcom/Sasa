package He;

import java.util.Map;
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
public final /* synthetic */ class H implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final H f6336a;
    private static final SerialDescriptor descriptor;

    static {
        H h6 = new H();
        f6336a = h6;
        C5159k0 c5159k0 = new C5159k0("com.google.firebase.sessions.SessionData", h6, 3);
        c5159k0.j("sessionDetails", false);
        c5159k0.j("backgroundTime", true);
        c5159k0.j("processDataMap", true);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{M.f6344a, za.f.Z(g0.f6444a), za.f.Z(J.f6337d[2])};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = J.f6337d;
        O o3 = null;
        boolean z5 = true;
        int i10 = 0;
        i0 i0Var = null;
        Map map = null;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                o3 = (O) a2.G(serialDescriptor, 0, M.f6344a, o3);
                i10 |= 1;
            } else if (l10 == 1) {
                i0Var = (i0) a2.E(serialDescriptor, 1, g0.f6444a, i0Var);
                i10 |= 2;
            } else {
                if (l10 != 2) {
                    throw new sl.k(l10);
                }
                map = (Map) a2.E(serialDescriptor, 2, kSerializerArr[2], map);
                i10 |= 4;
            }
        }
        a2.c(serialDescriptor);
        return new J(i10, o3, i0Var, map);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        J value = (J) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = J.f6337d;
        M m = M.f6344a;
        O o3 = value.f6338a;
        Map map = value.f6340c;
        i0 i0Var = value.f6339b;
        za.f fVar = (za.f) a2;
        fVar.K(serialDescriptor, 0, m, o3);
        if (fVar.k(serialDescriptor) || i0Var != null) {
            fVar.g(serialDescriptor, 1, g0.f6444a, i0Var);
        }
        if (fVar.k(serialDescriptor) || map != null) {
            fVar.g(serialDescriptor, 2, kSerializerArr[2], map);
        }
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
