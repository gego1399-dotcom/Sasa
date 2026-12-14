package com.braze.models;

import io.sentry.protocol.User;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.C5152h;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.y0;

/* loaded from: classes3.dex */
public final /* synthetic */ class i implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final i f24834a;
    private static final SerialDescriptor descriptor;

    static {
        i iVar = new i();
        f24834a = iVar;
        C5159k0 c5159k0 = new C5159k0("com.braze.models.FeatureFlag", iVar, 4);
        c5159k0.j(User.JsonKeys.ID, false);
        c5159k0.j("enabled", false);
        c5159k0.j("properties", false);
        c5159k0.j("fts", true);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        y0 y0Var = y0.f57262a;
        return new KSerializer[]{y0Var, C5152h.f57205a, y0Var, za.f.Z(y0Var)};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        Intrinsics.d(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        int i10 = 0;
        boolean z5 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z6 = true;
        while (z6) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z6 = false;
            } else if (l10 == 0) {
                str = a2.k(serialDescriptor, 0);
                i10 |= 1;
            } else if (l10 == 1) {
                z5 = a2.C(serialDescriptor, 1);
                i10 |= 2;
            } else if (l10 == 2) {
                str2 = a2.k(serialDescriptor, 2);
                i10 |= 4;
            } else {
                if (l10 != 3) {
                    throw new sl.k(l10);
                }
                str3 = (String) a2.E(serialDescriptor, 3, y0.f57262a, str3);
                i10 |= 8;
            }
        }
        a2.c(serialDescriptor);
        return new FeatureFlag(i10, str, z5, str2, str3, null);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        FeatureFlag value = (FeatureFlag) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        FeatureFlag.write$Self$android_sdk_base_release(value, a2, serialDescriptor);
        a2.c(serialDescriptor);
    }
}
