package Sk;

import Qk.Q;
import ak.InterfaceC1188g;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g implements Q {

    /* renamed from: a, reason: collision with root package name */
    public final h f15121a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f15122b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15123c;

    public g(h kind, String... formatParams) {
        Intrinsics.d(kind, "kind");
        Intrinsics.d(formatParams, "formatParams");
        this.f15121a = kind;
        this.f15122b = formatParams;
        String str = kind.f15151a;
        Object[] copyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f15123c = String.format("[Error type: %s]", Arrays.copyOf(new Object[]{String.format(str, Arrays.copyOf(copyOf, copyOf.length))}, 1));
    }

    @Override // Qk.Q
    public final List getParameters() {
        return CollectionsKt.emptyList();
    }

    @Override // Qk.Q
    public final Xj.h i() {
        Xj.e eVar = Xj.e.f18394f;
        return Xj.e.f18394f;
    }

    @Override // Qk.Q
    public final InterfaceC1188g j() {
        i.f15153a.getClass();
        return i.f15155c;
    }

    @Override // Qk.Q
    public final Collection k() {
        return CollectionsKt.emptyList();
    }

    @Override // Qk.Q
    public final boolean l() {
        return false;
    }

    public final String toString() {
        return this.f15123c;
    }
}
