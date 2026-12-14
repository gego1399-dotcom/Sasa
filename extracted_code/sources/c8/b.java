package c8;

import Ig.r;
import a4.C1123a;
import kotlin.jvm.internal.Intrinsics;
import r8.C4700a;
import r8.C4702c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class b implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23593a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4725d f23594b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4725d f23595c;

    public /* synthetic */ b(C1123a c1123a, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, int i10) {
        this.f23593a = i10;
        this.f23594b = interfaceC4725d;
        this.f23595c = interfaceC4725d2;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f23593a) {
            case 0:
                r errorResponseAdapter = (r) this.f23594b.get();
                Z7.a repository = (Z7.a) this.f23595c.get();
                Intrinsics.d(errorResponseAdapter, "errorResponseAdapter");
                Intrinsics.d(repository, "repository");
                return new C4700a(errorResponseAdapter, repository);
            default:
                r errorResponseAdapter2 = (r) this.f23594b.get();
                Z7.a repository2 = (Z7.a) this.f23595c.get();
                Intrinsics.d(errorResponseAdapter2, "errorResponseAdapter");
                Intrinsics.d(repository2, "repository");
                return new C4702c(errorResponseAdapter2, repository2);
        }
    }
}
