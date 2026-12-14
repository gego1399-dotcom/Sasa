package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: wl.J, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5137J extends C5159k0 {

    /* renamed from: l, reason: collision with root package name */
    public final boolean f57155l;

    public C5137J(String str, K k10) {
        super(str, k10, 1);
        this.f57155l = true;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // wl.C5159k0
    public final boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5137J) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (Intrinsics.areEqual(this.f57217a, serialDescriptor.h())) {
                C5137J c5137j = (C5137J) obj;
                if (c5137j.f57155l && Arrays.equals((SerialDescriptor[]) this.f57226j.getValue(), (SerialDescriptor[]) c5137j.f57226j.getValue())) {
                    int d7 = serialDescriptor.d();
                    int i11 = this.f57219c;
                    if (i11 == d7) {
                        for (0; i10 < i11; i10 + 1) {
                            i10 = (Intrinsics.areEqual(g(i10).h(), serialDescriptor.g(i10).h()) && Intrinsics.areEqual(g(i10).l(), serialDescriptor.g(i10).l())) ? i10 + 1 : 0;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // wl.C5159k0
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isInline() {
        return this.f57155l;
    }
}
