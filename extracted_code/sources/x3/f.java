package X3;

import A.B;
import V3.AbstractC0975e;
import V3.W;
import java.util.LinkedHashMap;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import nc.C4417u;
import zl.AbstractC5440a;

/* loaded from: classes3.dex */
public final class f extends za.f {

    /* renamed from: c, reason: collision with root package name */
    public final KSerializer f18254c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f18255d;

    /* renamed from: e, reason: collision with root package name */
    public final C4417u f18256e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f18257f;

    /* renamed from: g, reason: collision with root package name */
    public int f18258g;

    public f(KSerializer kSerializer, LinkedHashMap linkedHashMap) {
        super(27);
        this.f18254c = kSerializer;
        this.f18255d = linkedHashMap;
        this.f18256e = AbstractC5440a.f59243a;
        this.f18257f = new LinkedHashMap();
        this.f18258g = -1;
    }

    @Override // za.f
    public final void G(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        this.f18258g = i10;
    }

    @Override // za.f
    public final void M(Object value) {
        Intrinsics.d(value, "value");
        X0(value);
    }

    public final void X0(Object obj) {
        String e10 = this.f18254c.getDescriptor().e(this.f18258g);
        W w6 = (W) this.f18255d.get(e10);
        if (w6 == null) {
            throw new IllegalStateException(B.m("Cannot find NavType for argument ", e10, ". Please provide NavType through typeMap.").toString());
        }
        this.f18257f.put(e10, w6 instanceof AbstractC0975e ? ((AbstractC0975e) w6).h(obj) : o.h(w6.f(obj)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final C4417u d() {
        return this.f18256e;
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final Encoder i(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        if (d.f(descriptor)) {
            this.f18258g = 0;
        }
        return this;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void l(Object obj, sl.i serializer) {
        Intrinsics.d(serializer, "serializer");
        X0(obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void m() {
        X0(null);
    }
}
