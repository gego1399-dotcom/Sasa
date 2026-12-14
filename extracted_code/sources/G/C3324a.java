package g;

import Y3.e;
import e.C3080a;
import f.C3227c;
import f.C3229e;
import fl.i;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: g.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3324a extends e {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C3227c f44860f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3324a(C3227c c3227c, C3229e c3229e) {
        super(c3229e, false);
        this.f44860f = c3227c;
    }

    @Override // Y3.e
    public final void a() {
        this.f44860f.b();
    }

    @Override // Y3.e
    public final void b() {
        this.f44860f.c();
    }

    @Override // Y3.e
    public final void c(Y3.b bVar) {
        C3080a c3080a = new C3080a(bVar);
        i iVar = this.f44860f.f44257e;
        if (iVar != null) {
            iVar.n(c3080a);
        }
    }

    @Override // Y3.e
    public final void d(Y3.b navigationEvent) {
        Intrinsics.d(navigationEvent, "navigationEvent");
        this.f44860f.d();
    }
}
