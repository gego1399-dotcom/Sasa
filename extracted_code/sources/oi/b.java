package Oi;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import sl.InterfaceC4815a;
import sl.i;
import sl.k;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.N;
import wl.V;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final b f11453a;
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f11453a = bVar;
        C5159k0 c5159k0 = new C5159k0("io.ktor.util.date.GMTDate", bVar, 9);
        c5159k0.j("seconds", false);
        c5159k0.j("minutes", false);
        c5159k0.j("hours", false);
        c5159k0.j("dayOfWeek", false);
        c5159k0.j("dayOfMonth", false);
        c5159k0.j("dayOfYear", false);
        c5159k0.j("month", false);
        c5159k0.j("year", false);
        c5159k0.j("timestamp", false);
        descriptor = c5159k0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = d.f11454j;
        N n = N.f57167a;
        return new KSerializer[]{n, n, n, lazyArr[3].getValue(), n, n, lazyArr[6].getValue(), n, V.f57177a};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        Lazy[] lazyArr = d.f11454j;
        e eVar = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        f fVar = null;
        long j10 = 0;
        boolean z5 = true;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            switch (l10) {
                case -1:
                    z5 = false;
                    break;
                case 0:
                    i11 = a2.i(serialDescriptor, 0);
                    i10 |= 1;
                    break;
                case 1:
                    i12 = a2.i(serialDescriptor, 1);
                    i10 |= 2;
                    break;
                case 2:
                    i13 = a2.i(serialDescriptor, 2);
                    i10 |= 4;
                    break;
                case 3:
                    fVar = (f) a2.G(serialDescriptor, 3, (InterfaceC4815a) lazyArr[3].getValue(), fVar);
                    i10 |= 8;
                    break;
                case 4:
                    i14 = a2.i(serialDescriptor, 4);
                    i10 |= 16;
                    break;
                case 5:
                    i15 = a2.i(serialDescriptor, 5);
                    i10 |= 32;
                    break;
                case 6:
                    eVar = (e) a2.G(serialDescriptor, 6, (InterfaceC4815a) lazyArr[6].getValue(), eVar);
                    i10 |= 64;
                    break;
                case 7:
                    i16 = a2.i(serialDescriptor, 7);
                    i10 |= 128;
                    break;
                case 8:
                    j10 = a2.e(serialDescriptor, 8);
                    i10 |= 256;
                    break;
                default:
                    throw new k(l10);
            }
        }
        a2.c(serialDescriptor);
        return new d(i10, i11, i12, i13, fVar, i14, i15, eVar, i16, j10);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        d value = (d) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        Lazy[] lazyArr = d.f11454j;
        za.f fVar = (za.f) a2;
        fVar.I(0, value.f11455a, serialDescriptor);
        fVar.I(1, value.f11456b, serialDescriptor);
        fVar.I(2, value.f11457c, serialDescriptor);
        fVar.K(serialDescriptor, 3, (i) lazyArr[3].getValue(), value.f11458d);
        fVar.I(4, value.f11459e, serialDescriptor);
        fVar.I(5, value.f11460f, serialDescriptor);
        fVar.K(serialDescriptor, 6, (i) lazyArr[6].getValue(), value.f11461g);
        fVar.I(7, value.f11462h, serialDescriptor);
        fVar.J(serialDescriptor, 8, value.f11463i);
        a2.c(serialDescriptor);
    }
}
