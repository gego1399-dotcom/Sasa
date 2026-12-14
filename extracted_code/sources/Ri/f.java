package ri;

import Rd.A0;
import dl.AbstractC3026C;
import dl.C3027D;
import dl.C3029F;
import dl.C3059o0;
import dl.C3064r0;
import dl.G0;
import dl.InterfaceC3068u;
import dl.W;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.u;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public abstract class f implements d {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f54631c = AtomicIntegerFieldUpdater.newUpdater(f.class, "closed");

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f54632a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f54633b;
    private volatile /* synthetic */ int closed = 0;

    public f() {
        final int i10 = 0;
        this.f54632a = LazyKt.lazy(new Function0(this) { // from class: ri.e

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f54630b;

            {
                this.f54630b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                f fVar = this.f54630b;
                switch (i11) {
                    case 0:
                        ((si.c) fVar).f54898d.getClass();
                        C4061e c4061e = W.f42970a;
                        return ExecutorC4060d.f50774b;
                    default:
                        return A0.L(new G0(null), new Mi.g(C3027D.f42929a, 0)).plus((AbstractC3026C) fVar.f54632a.getValue()).plus(new C3029F("ktor-okhttp-context"));
                }
            }
        });
        final int i11 = 1;
        this.f54633b = LazyKt.lazy(new Function0(this) { // from class: ri.e

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f54630b;

            {
                this.f54630b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i11;
                f fVar = this.f54630b;
                switch (i112) {
                    case 0:
                        ((si.c) fVar).f54898d.getClass();
                        C4061e c4061e = W.f42970a;
                        return ExecutorC4060d.f50774b;
                    default:
                        return A0.L(new G0(null), new Mi.g(C3027D.f42929a, 0)).plus((AbstractC3026C) fVar.f54632a.getValue()).plus(new C3029F("ktor-okhttp-context"));
                }
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (f54631c.compareAndSet(this, 0, 1)) {
            Aj.i iVar = getCoroutineContext().get(C3059o0.f43021a);
            InterfaceC3068u interfaceC3068u = iVar instanceof InterfaceC3068u ? (InterfaceC3068u) iVar : null;
            if (interfaceC3068u == null) {
                return;
            }
            ((C3064r0) interfaceC3068u).h0();
        }
    }

    @Override // dl.G
    public Aj.k getCoroutineContext() {
        return (Aj.k) this.f54633b.getValue();
    }

    @Override // ri.d
    public Set p1() {
        return u.f50854a;
    }
}
