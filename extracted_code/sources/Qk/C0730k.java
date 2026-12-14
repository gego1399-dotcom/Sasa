package Qk;

import bk.InterfaceC1536h;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0730k {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1536h f13042a;

    public C0730k(InterfaceC1536h annotations) {
        Intrinsics.d(annotations, "annotations");
        this.f13042a = annotations;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0730k) {
            return Intrinsics.areEqual(((C0730k) obj).f13042a, this.f13042a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13042a.hashCode();
    }
}
