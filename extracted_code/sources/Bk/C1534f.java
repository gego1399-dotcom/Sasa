package bk;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* renamed from: bk.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1534f implements InterfaceC1536h {
    @Override // bk.InterfaceC1536h
    public final InterfaceC1530b E0(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        return null;
    }

    @Override // bk.InterfaceC1536h
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return CollectionsKt.emptyList().iterator();
    }

    public final String toString() {
        return "EMPTY";
    }

    @Override // bk.InterfaceC1536h
    public final boolean y0(C5432c c5432c) {
        return Cm.l.C(this, c5432c);
    }
}
