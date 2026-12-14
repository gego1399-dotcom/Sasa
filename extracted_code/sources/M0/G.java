package M0;

import P.Z;
import P.y0;
import Q0.InterfaceC0716w;
import Q0.j0;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import dk.C3001A;
import dk.C3005a;
import dl.C3064r0;
import dl.Y;
import java.util.concurrent.CancellationException;
import kk.C4052a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes3.dex */
public final class G implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9945a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9946b;

    public /* synthetic */ G() {
        this.f9945a = 0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9945a) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                D d7 = (D) this.f9946b;
                if (d7 != null) {
                    d7.f9940c = booleanValue;
                }
                return Unit.INSTANCE;
            case 1:
                InterfaceC0716w interfaceC0716w = (InterfaceC0716w) obj;
                y0 d8 = ((Z) this.f9946b).d();
                if (d8 != null) {
                    d8.f11996c = interfaceC0716w;
                }
                return Unit.INSTANCE;
            case 2:
                float[] fArr = ((A0.F) obj).f232a;
                InterfaceC0716w interfaceC0716w2 = (InterfaceC0716w) this.f9946b;
                if (interfaceC0716w2.f()) {
                    j0.h(interfaceC0716w2).q(interfaceC0716w2, fArr);
                }
                return Unit.INSTANCE;
            case 3:
                C5435f c5435f = (C5435f) obj;
                C3001A k10 = ((Xj.h) this.f9946b).k();
                C5432c c5432c = Xj.n.f18484j;
                Jk.k kVar = ((dk.w) k10.Q1(c5432c)).f42915g;
                if (kVar == null) {
                    Xj.h.a(11);
                    throw null;
                }
                InterfaceC1188g b7 = kVar.b(c5435f, ik.b.f47203a);
                if (b7 == null) {
                    throw new AssertionError("Built-in class " + c5432c.c(c5435f) + " is not found");
                }
                if (b7 instanceof InterfaceC1186e) {
                    return (InterfaceC1186e) b7;
                }
                throw new AssertionError("Must be a class descriptor " + c5435f + ", but was " + b7);
            case 4:
                C3005a c3005a = (C3005a) this.f9946b;
                ((Rk.f) obj).getClass();
                return (Qk.F) c3005a.f42819b.f42821b.invoke();
            case 5:
                Zc.j jVar = (Zc.j) obj;
                Aj.m mVar = (Aj.m) this.f9946b;
                Result.Companion companion = Result.INSTANCE;
                mVar.resumeWith(Result.m66constructorimpl(jVar != null ? jVar.f19256a : null));
                return Unit.INSTANCE;
            case 6:
                InterfaceC1184c interfaceC1184c = (InterfaceC1184c) obj;
                if (interfaceC1184c == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
                }
                ((C4052a) this.f9946b).f50720b.b(interfaceC1184c);
                return Unit.INSTANCE;
            case 7:
                ((Y) this.f9946b).dispose();
                return Unit.INSTANCE;
            case 8:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    ((C3064r0) this.f9946b).C(new CancellationException(th2.getMessage()));
                }
                return Unit.INSTANCE;
            default:
                ((Kl.j) this.f9946b).cancel();
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ G(int i10, Object obj) {
        this.f9945a = i10;
        this.f9946b = obj;
    }
}
