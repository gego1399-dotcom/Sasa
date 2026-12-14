package R8;

import io.sentry.protocol.User;
import java.util.List;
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
import wl.y0;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final j f13799a;
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f13799a = jVar;
        C5159k0 c5159k0 = new C5159k0("com.checkout.components.kmp.rememberme.data.model.CreateHintResponse", jVar, 2);
        c5159k0.j(User.JsonKeys.ID, false);
        c5159k0.j("items", false);
        descriptor = c5159k0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{y0.f57262a, l.f13800c[1].getValue()};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        Lazy[] lazyArr = l.f13800c;
        String str = null;
        boolean z5 = true;
        int i10 = 0;
        List list = null;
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
                list = (List) a2.G(serialDescriptor, 1, (InterfaceC4815a) lazyArr[1].getValue(), list);
                i10 |= 2;
            }
        }
        a2.c(serialDescriptor);
        return new l(str, i10, list);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        l value = (l) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        Lazy[] lazyArr = l.f13800c;
        za.f fVar = (za.f) a2;
        fVar.L(serialDescriptor, 0, value.f13801a);
        fVar.K(serialDescriptor, 1, (sl.i) lazyArr[1].getValue(), value.f13802b);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
