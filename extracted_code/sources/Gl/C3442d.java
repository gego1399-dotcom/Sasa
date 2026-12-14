package gl;

import fl.EnumC3320a;
import hl.C3609A;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: gl.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3442d extends hl.e {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f45600f = AtomicIntegerFieldUpdater.newUpdater(C3442d.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final fl.y f45601d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f45602e;

    public /* synthetic */ C3442d(fl.y yVar, boolean z5) {
        this(yVar, z5, Aj.l.f841a, -3, EnumC3320a.f44789a);
    }

    @Override // hl.e
    public final String c() {
        return "channel=" + this.f45601d;
    }

    @Override // hl.e, gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        if (this.f46445b != -3) {
            Object collect = super.collect(interfaceC3448j, continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
        boolean z5 = this.f45602e;
        if (z5 && f45600f.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
        Object k10 = a0.k(interfaceC3448j, this.f45601d, z5, continuation);
        return k10 == Bj.h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }

    @Override // hl.e
    public final Object d(fl.w wVar, Continuation continuation) {
        Object k10 = a0.k(new C3609A(wVar), this.f45601d, this.f45602e, continuation);
        return k10 == Bj.h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }

    @Override // hl.e
    public final hl.e e(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return new C3442d(this.f45601d, this.f45602e, kVar, i10, enumC3320a);
    }

    @Override // hl.e
    public final InterfaceC3447i f() {
        return new C3442d(this.f45601d, this.f45602e);
    }

    @Override // hl.e
    public final fl.y g(dl.G g8) {
        if (this.f45602e && f45600f.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
        return this.f46445b == -3 ? this.f45601d : super.g(g8);
    }

    public C3442d(fl.y yVar, boolean z5, Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        super(kVar, i10, enumC3320a);
        this.f45601d = yVar;
        this.f45602e = z5;
    }
}
