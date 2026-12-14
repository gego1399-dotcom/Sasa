package e0;

import A0.C0076u;
import A0.InterfaceC0077v;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class z1 implements InterfaceC0077v, kotlin.jvm.internal.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K.k f43867a;

    public z1(K.k kVar) {
        this.f43867a = kVar;
    }

    @Override // A0.InterfaceC0077v
    public final long a() {
        return ((C0076u) this.f43867a.get()).f328a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC0077v) || !(obj instanceof kotlin.jvm.internal.f)) {
            return false;
        }
        return Intrinsics.areEqual(this.f43867a, ((kotlin.jvm.internal.f) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.f
    public final kotlin.e getFunctionDelegate() {
        return this.f43867a;
    }

    public final int hashCode() {
        return this.f43867a.hashCode();
    }
}
