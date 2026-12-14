package kk;

import Ck.m;
import Ck.n;
import M0.G;
import Mk.l;
import ak.InterfaceC1184c;
import java.util.Collection;
import java.util.LinkedHashSet;

/* renamed from: kk.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4052a extends n {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f50720b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f50721c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f50722d;

    public C4052a(l lVar, LinkedHashSet linkedHashSet, boolean z5) {
        this.f50720b = lVar;
        this.f50721c = linkedHashSet;
        this.f50722d = z5;
    }

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "fromSuper";
        } else if (i10 == 2) {
            objArr[0] = "fromCurrent";
        } else if (i10 == 3) {
            objArr[0] = "member";
        } else if (i10 != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i10 == 1 || i10 == 2) {
            objArr[2] = "conflict";
        } else if (i10 == 3 || i10 == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Ck.n
    public final void b(InterfaceC1184c interfaceC1184c) {
        if (interfaceC1184c == null) {
            a(0);
            throw null;
        }
        m.r(interfaceC1184c, new G(6, this));
        this.f50721c.add(interfaceC1184c);
    }

    @Override // Ck.n
    public final void d(InterfaceC1184c interfaceC1184c, InterfaceC1184c interfaceC1184c2) {
        if (interfaceC1184c2 != null) {
            return;
        }
        a(2);
        throw null;
    }

    @Override // Ck.n
    public final void r(InterfaceC1184c interfaceC1184c, Collection collection) {
        if (interfaceC1184c == null) {
            a(3);
            throw null;
        }
        if (!this.f50722d || interfaceC1184c.l() == 2) {
            interfaceC1184c.d2(collection);
        }
    }
}
