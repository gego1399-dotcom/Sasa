package nk;

import gk.C3404D;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: nk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4442b implements InterfaceC4443c {

    /* renamed from: a, reason: collision with root package name */
    public static final C4442b f53219a = new C4442b();

    @Override // nk.InterfaceC4443c
    public final Set a() {
        return kotlin.collections.u.f50854a;
    }

    @Override // nk.InterfaceC4443c
    public final Collection b(C5435f name) {
        Intrinsics.d(name, "name");
        return CollectionsKt.emptyList();
    }

    @Override // nk.InterfaceC4443c
    public final gk.x c(C5435f name) {
        Intrinsics.d(name, "name");
        return null;
    }

    @Override // nk.InterfaceC4443c
    public final Set d() {
        return kotlin.collections.u.f50854a;
    }

    @Override // nk.InterfaceC4443c
    public final Set e() {
        return kotlin.collections.u.f50854a;
    }

    @Override // nk.InterfaceC4443c
    public final C3404D f(C5435f name) {
        Intrinsics.d(name, "name");
        return null;
    }
}
