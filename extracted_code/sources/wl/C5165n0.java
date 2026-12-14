package wl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: wl.n0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5165n0 extends S {

    /* renamed from: b, reason: collision with root package name */
    public final String f57232b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5165n0(SerialDescriptor primitive) {
        super(primitive);
        Intrinsics.d(primitive, "primitive");
        this.f57232b = primitive.h() + "Array";
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        return this.f57232b;
    }
}
