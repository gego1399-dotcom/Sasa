package Tl;

import A.B;
import Nl.r;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e extends Jl.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f15849f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i10, String str, Object obj) {
        super(str, true);
        this.f15848e = i10;
        this.f15849f = obj;
    }

    @Override // Jl.a
    public final long a() {
        switch (this.f15848e) {
            case 0:
                g gVar = (g) this.f15849f;
                try {
                    if (gVar.i()) {
                    }
                } catch (IOException e10) {
                    gVar.d(e10, null);
                    break;
                }
                break;
            case 1:
                Kl.j jVar = ((g) this.f15849f).f15860h;
                Intrinsics.checkNotNull(jVar);
                jVar.cancel();
                break;
            default:
                r rVar = (r) this.f15849f;
                rVar.getClass();
                try {
                    rVar.f10951w.f(2, 0, false);
                    break;
                } catch (IOException e11) {
                    rVar.b(e11);
                    return -1L;
                }
        }
        return -1L;
        return -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(B.q(new StringBuilder(), gVar.m, " writer"), true);
        this.f15848e = 0;
        this.f15849f = gVar;
    }
}
