package nk;

import ak.InterfaceC1186e;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: nk.B, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4437B implements Zk.b {

    /* renamed from: a, reason: collision with root package name */
    public static final C4437B f53202a = new C4437B();

    @Override // Zk.b
    public final Iterable d(Object obj) {
        int i10 = G.f53209p;
        Collection k10 = ((InterfaceC1186e) obj).v().k();
        Intrinsics.c(k10, "it.typeConstructor.supertypes");
        return new al.t(0, al.m.o2(CollectionsKt.A(k10), C4440E.f53205c));
    }
}
