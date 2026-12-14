package yl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import xl.AbstractC5236d;

/* loaded from: classes4.dex */
public final class u extends AbstractC5356b {

    /* renamed from: f, reason: collision with root package name */
    public final xl.n f58633f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AbstractC5236d json, xl.n value, String str) {
        super(json, str);
        Intrinsics.d(json, "json");
        Intrinsics.d(value, "value");
        this.f58633f = value;
        this.f58599a.add("primitive");
    }

    @Override // yl.AbstractC5356b
    public final xl.n T() {
        return this.f58633f;
    }

    @Override // vl.InterfaceC5072a
    public final int l(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        return 0;
    }

    @Override // yl.AbstractC5356b
    public final xl.n o(String tag) {
        Intrinsics.d(tag, "tag");
        if (tag == "primitive") {
            return this.f58633f;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }
}
