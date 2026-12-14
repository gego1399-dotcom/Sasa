package G0;

import A.s0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class F extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5290c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G f5291d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(G g8, int i10) {
        super(1);
        this.f5290c = i10;
        this.f5291d = g8;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f5290c) {
            case 0:
                G g8 = this.f5291d;
                g8.f5294d = true;
                g8.f5296f.invoke();
                return Unit.INSTANCE;
            default:
                C0.d dVar = (C0.d) obj;
                G g9 = this.f5291d;
                C0394c c0394c = g9.f5292b;
                float f6 = g9.f5301k;
                float f10 = g9.f5302l;
                com.google.android.gms.auth.api.signin.internal.i j02 = dVar.j0();
                long G5 = j02.G();
                j02.v().k();
                try {
                    ((s0) j02.f28677b).H(f6, f10, 0L);
                    c0394c.a(dVar);
                    j02.v().i();
                    j02.O(G5);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    j02.v().i();
                    j02.O(G5);
                    throw th2;
                }
        }
    }
}
