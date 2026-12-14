package gk;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4669b;
import zk.C5432c;

/* renamed from: gk.B, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3402B extends v implements InterfaceC4669b {

    /* renamed from: a, reason: collision with root package name */
    public final C5432c f45478a;

    public C3402B(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        this.f45478a = fqName;
    }

    @Override // qk.InterfaceC4669b
    public final C3411f a(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3402B) {
            return Intrinsics.areEqual(this.f45478a, ((C3402B) obj).f45478a);
        }
        return false;
    }

    @Override // qk.InterfaceC4669b
    public final Collection getAnnotations() {
        return CollectionsKt.emptyList();
    }

    public final int hashCode() {
        return this.f45478a.hashCode();
    }

    public final String toString() {
        return C3402B.class.getName() + ": " + this.f45478a;
    }
}
