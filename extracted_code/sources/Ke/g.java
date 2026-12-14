package Ke;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.C5152h;
import wl.C5159k0;
import wl.C5174x;
import wl.InterfaceC5133F;
import wl.N;
import wl.V;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final g f9154a;
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f9154a = gVar;
        C5159k0 c5159k0 = new C5159k0("com.google.firebase.sessions.settings.SessionConfigs", gVar, 5);
        c5159k0.j("sessionsEnabled", false);
        c5159k0.j("sessionSamplingRate", false);
        c5159k0.j("sessionTimeoutSeconds", false);
        c5159k0.j("cacheDurationSeconds", false);
        c5159k0.j("cacheUpdatedTimeSeconds", false);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        KSerializer Z10 = za.f.Z(C5152h.f57205a);
        KSerializer Z11 = za.f.Z(C5174x.f57256a);
        N n = N.f57167a;
        return new KSerializer[]{Z10, Z11, za.f.Z(n), za.f.Z(n), za.f.Z(V.f57177a)};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        int i10 = 0;
        Boolean bool = null;
        Double d7 = null;
        Integer num = null;
        Integer num2 = null;
        Long l10 = null;
        boolean z5 = true;
        while (z5) {
            int l11 = a2.l(serialDescriptor);
            if (l11 == -1) {
                z5 = false;
            } else if (l11 == 0) {
                bool = (Boolean) a2.E(serialDescriptor, 0, C5152h.f57205a, bool);
                i10 |= 1;
            } else if (l11 == 1) {
                d7 = (Double) a2.E(serialDescriptor, 1, C5174x.f57256a, d7);
                i10 |= 2;
            } else if (l11 == 2) {
                num = (Integer) a2.E(serialDescriptor, 2, N.f57167a, num);
                i10 |= 4;
            } else if (l11 == 3) {
                num2 = (Integer) a2.E(serialDescriptor, 3, N.f57167a, num2);
                i10 |= 8;
            } else {
                if (l11 != 4) {
                    throw new sl.k(l11);
                }
                l10 = (Long) a2.E(serialDescriptor, 4, V.f57177a, l10);
                i10 |= 16;
            }
        }
        a2.c(serialDescriptor);
        return new i(i10, bool, d7, num, num2, l10);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        i value = (i) obj;
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        a2.g(serialDescriptor, 0, C5152h.f57205a, value.f9155a);
        a2.g(serialDescriptor, 1, C5174x.f57256a, value.f9156b);
        N n = N.f57167a;
        a2.g(serialDescriptor, 2, n, value.f9157c);
        a2.g(serialDescriptor, 3, n, value.f9158d);
        a2.g(serialDescriptor, 4, V.f57177a, value.f9159e);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
