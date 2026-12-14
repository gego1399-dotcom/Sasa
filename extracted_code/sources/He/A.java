package He;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.mp4parser.boxes.UserBox;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.y0;

/* loaded from: classes.dex */
public final /* synthetic */ class A implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final A f6321a;
    private static final SerialDescriptor descriptor;

    static {
        A a2 = new A();
        f6321a = a2;
        C5159k0 c5159k0 = new C5159k0("com.google.firebase.sessions.ProcessData", a2, 2);
        c5159k0.j("pid", false);
        c5159k0.j(UserBox.TYPE, false);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{wl.N.f57167a, y0.f57262a};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        String str = null;
        boolean z5 = true;
        int i10 = 0;
        int i11 = 0;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                i11 = a2.i(serialDescriptor, 0);
                i10 |= 1;
            } else {
                if (l10 != 1) {
                    throw new sl.k(l10);
                }
                str = a2.k(serialDescriptor, 1);
                i10 |= 2;
            }
        }
        a2.c(serialDescriptor);
        return new C(i10, i11, str);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        C value = (C) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        za.f fVar = (za.f) a2;
        fVar.I(0, value.f6322a, serialDescriptor);
        fVar.L(serialDescriptor, 1, value.f6323b);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
