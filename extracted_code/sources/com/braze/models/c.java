package com.braze.models;

import com.huawei.hms.flutter.map.constants.Param;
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
import wl.C5174x;
import wl.InterfaceC5133F;
import wl.N;
import wl.y0;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements InterfaceC5133F {

    /* renamed from: a, reason: collision with root package name */
    public static final c f24814a;
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f24814a = cVar;
        C5159k0 c5159k0 = new C5159k0("com.braze.models.BrazeGeofence", cVar, 12);
        c5159k0.j(User.JsonKeys.ID, false);
        c5159k0.j(Param.LATITUDE, false);
        c5159k0.j(Param.LONGITUDE, false);
        c5159k0.j(Param.RADIUS, false);
        c5159k0.j("cooldown_enter", false);
        c5159k0.j("cooldown_exit", false);
        c5159k0.j("analytics_enabled_enter", false);
        c5159k0.j("analytics_enabled_exit", false);
        c5159k0.j("enter_events", false);
        c5159k0.j("exit_events", false);
        c5159k0.j("notification_responsiveness", false);
        c5159k0.j("distanceFromGeofenceRefresh", true);
        descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        C5174x c5174x = C5174x.f57256a;
        N n = N.f57167a;
        C5152h c5152h = C5152h.f57205a;
        return new KSerializer[]{y0.f57262a, c5174x, c5174x, n, n, n, c5152h, c5152h, c5152h, c5152h, n, c5174x};
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        Intrinsics.d(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z10 = false;
        boolean z11 = false;
        int i14 = 0;
        String str = null;
        double d7 = 0.0d;
        double d8 = 0.0d;
        double d10 = 0.0d;
        boolean z12 = true;
        while (z12) {
            int l10 = a2.l(serialDescriptor);
            switch (l10) {
                case -1:
                    z12 = false;
                    break;
                case 0:
                    str = a2.k(serialDescriptor, 0);
                    i10 |= 1;
                    break;
                case 1:
                    d7 = a2.F(serialDescriptor, 1);
                    i10 |= 2;
                    break;
                case 2:
                    d8 = a2.F(serialDescriptor, 2);
                    i10 |= 4;
                    break;
                case 3:
                    i11 = a2.i(serialDescriptor, 3);
                    i10 |= 8;
                    break;
                case 4:
                    i12 = a2.i(serialDescriptor, 4);
                    i10 |= 16;
                    break;
                case 5:
                    i13 = a2.i(serialDescriptor, 5);
                    i10 |= 32;
                    break;
                case 6:
                    z5 = a2.C(serialDescriptor, 6);
                    i10 |= 64;
                    break;
                case 7:
                    z6 = a2.C(serialDescriptor, 7);
                    i10 |= 128;
                    break;
                case 8:
                    z10 = a2.C(serialDescriptor, 8);
                    i10 |= 256;
                    break;
                case 9:
                    z11 = a2.C(serialDescriptor, 9);
                    i10 |= 512;
                    break;
                case 10:
                    i14 = a2.i(serialDescriptor, 10);
                    i10 |= 1024;
                    break;
                case 11:
                    d10 = a2.F(serialDescriptor, 11);
                    i10 |= 2048;
                    break;
                default:
                    throw new sl.k(l10);
            }
        }
        a2.c(serialDescriptor);
        return new BrazeGeofence(i10, str, d7, d8, i11, i12, i13, z5, z6, z10, z11, i14, d10, null);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        BrazeGeofence value = (BrazeGeofence) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        BrazeGeofence.write$Self$android_sdk_base_release(value, a2, serialDescriptor);
        a2.c(serialDescriptor);
    }
}
