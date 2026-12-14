package dk;

import ak.C1171O;
import kotlin.jvm.functions.Function0;

/* renamed from: dk.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3009e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Pk.o f42825a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1171O f42826b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC3012h f42827c;

    public C3009e(AbstractC3012h abstractC3012h, Pk.o oVar, C1171O c1171o) {
        this.f42827c = abstractC3012h;
        this.f42825a = oVar;
        this.f42826b = c1171o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new C3011g(this.f42827c, this.f42825a, this.f42826b);
    }
}
