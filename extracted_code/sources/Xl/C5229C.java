package xl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import wl.Q;
import wl.y0;

/* renamed from: xl.C, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5229C implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C5229C f57775a = new C5229C();

    /* renamed from: b, reason: collision with root package name */
    public static final C5228B f57776b = C5228B.f57772b;

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        q7.b.b(decoder);
        return new C5227A((Map) new Q(y0.f57262a, p.f57814a).deserialize(decoder));
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return f57776b;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        C5227A value = (C5227A) obj;
        Intrinsics.d(value, "value");
        q7.b.a(encoder);
        new Q(y0.f57262a, p.f57814a).serialize(encoder, value);
    }
}
