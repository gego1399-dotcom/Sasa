package fk;

import ak.InterfaceC1170N;
import gk.v;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g implements InterfaceC1170N {

    /* renamed from: a, reason: collision with root package name */
    public final v f44787a;

    public g(v javaElement) {
        Intrinsics.d(javaElement, "javaElement");
        this.f44787a = javaElement;
    }

    public final v a() {
        return this.f44787a;
    }

    public final String toString() {
        return g.class.getName() + ": " + this.f44787a;
    }
}
