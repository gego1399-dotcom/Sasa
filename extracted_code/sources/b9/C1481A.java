package b9;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import sl.InterfaceC4815a;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.N;
import wl.y0;

/* renamed from: b9.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1481A implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final C1481A f22882a;
    private static final SerialDescriptor descriptor;

    static {
        C1481A c1481a = new C1481A();
        f22882a = c1481a;
        C5159k0 c5159k0 = new C5159k0("com.checkout.components.kmp.rememberme.shared.model.Hint", c1481a, 3);
        c5159k0.j("ordinal", false);
        c5159k0.j("type", false);
        c5159k0.j(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        descriptor = c5159k0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{N.f57167a, C1483C.f22883d[1].getValue(), y0.f57262a};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        Lazy[] lazyArr = C1483C.f22883d;
        EnumC1484D enumC1484D = null;
        boolean z5 = true;
        int i10 = 0;
        int i11 = 0;
        String str = null;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                i11 = a2.i(serialDescriptor, 0);
                i10 |= 1;
            } else if (l10 == 1) {
                enumC1484D = (EnumC1484D) a2.G(serialDescriptor, 1, (InterfaceC4815a) lazyArr[1].getValue(), enumC1484D);
                i10 |= 2;
            } else {
                if (l10 != 2) {
                    throw new sl.k(l10);
                }
                str = a2.k(serialDescriptor, 2);
                i10 |= 4;
            }
        }
        a2.c(serialDescriptor);
        return new C1483C(i10, i11, enumC1484D, str);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        C1483C value = (C1483C) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        Lazy[] lazyArr = C1483C.f22883d;
        za.f fVar = (za.f) a2;
        fVar.I(0, value.f22884a, serialDescriptor);
        fVar.K(serialDescriptor, 1, (sl.i) lazyArr[1].getValue(), value.f22885b);
        fVar.L(serialDescriptor, 2, value.f22886c);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
