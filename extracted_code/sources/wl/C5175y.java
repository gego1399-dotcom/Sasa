package wl;

import bl.C1543a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: wl.y, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5175y implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5175y f57260a = new C5175y();

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f57261b = new p0("kotlin.time.Duration", ul.e.f56456o);

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        io.sentry.util.g gVar = C1543a.f23213b;
        String value = decoder.B();
        Intrinsics.d(value, "value");
        try {
            long q02 = za.f.q0(value);
            if (q02 == C1543a.f23216e) {
                throw new IllegalStateException("invariant failed");
            }
            return new C1543a(q02);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(A.B.m("Invalid ISO duration string format: '", value, "'."), e10);
        }
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57261b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        long j10 = ((C1543a) obj).f23217a;
        io.sentry.util.g gVar = C1543a.f23213b;
        StringBuilder sb2 = new StringBuilder();
        if (j10 < 0) {
            sb2.append('-');
        }
        sb2.append("PT");
        long i10 = j10 < 0 ? C1543a.i(j10) : j10;
        long h6 = C1543a.h(i10, bl.c.f23224g);
        boolean z5 = false;
        int h10 = C1543a.f(i10) ? 0 : (int) (C1543a.h(i10, bl.c.f23223f) % 60);
        int h11 = C1543a.f(i10) ? 0 : (int) (C1543a.h(i10, bl.c.f23222e) % 60);
        int e10 = C1543a.e(i10);
        if (C1543a.f(j10)) {
            h6 = 9999999999999L;
        }
        boolean z6 = h6 != 0;
        boolean z10 = (h11 == 0 && e10 == 0) ? false : true;
        if (h10 != 0 || (z10 && z6)) {
            z5 = true;
        }
        if (z6) {
            sb2.append(h6);
            sb2.append('H');
        }
        if (z5) {
            sb2.append(h10);
            sb2.append('M');
        }
        if (z10 || (!z6 && !z5)) {
            C1543a.b(sb2, h11, e10, 9, "S", true);
        }
        encoder.t(sb2.toString());
    }
}
