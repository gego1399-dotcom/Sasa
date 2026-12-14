package wl;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: wl.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5142c extends S {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f57194b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5142c(SerialDescriptor serialDescriptor, int i10) {
        super(serialDescriptor);
        this.f57194b = i10;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        switch (this.f57194b) {
            case 0:
                return "kotlin.Array";
            case 1:
                return "kotlin.collections.HashSet";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
