package ug;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4950w {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f55811a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f55812b;

    public C4950w(Boolean bool, Boolean bool2) {
        this.f55811a = bool;
        this.f55812b = bool2;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f55811a, this.f55812b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4950w.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4950w c4950w = (C4950w) obj;
        return r0.r.f(this.f55811a, c4950w.f55811a) && r0.r.f(this.f55812b, c4950w.f55812b);
    }

    public final int hashCode() {
        return r0.r.g(this.f55812b) + ((r0.r.g(this.f55811a) + (C4950w.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PeripheralAndroidOptions(addManufacturerDataInScanResponse=" + this.f55811a + ", addServicesInScanResponse=" + this.f55812b + ')';
    }
}
