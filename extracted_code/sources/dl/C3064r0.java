package dl;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* renamed from: dl.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3064r0 extends w0 implements InterfaceC3068u {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f43026c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3064r0(InterfaceC3061p0 interfaceC3061p0) {
        super(true);
        boolean z5 = true;
        Q(interfaceC3061p0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w0.f43045b;
        InterfaceC3062q interfaceC3062q = (InterfaceC3062q) atomicReferenceFieldUpdater.get(this);
        r rVar = interfaceC3062q instanceof r ? (r) interfaceC3062q : null;
        if (rVar != null) {
            w0 h6 = rVar.h();
            while (!h6.L()) {
                InterfaceC3062q interfaceC3062q2 = (InterfaceC3062q) atomicReferenceFieldUpdater.get(h6);
                r rVar2 = interfaceC3062q2 instanceof r ? (r) interfaceC3062q2 : null;
                if (rVar2 != null) {
                    h6 = rVar2.h();
                }
            }
            this.f43026c = z5;
        }
        z5 = false;
        this.f43026c = z5;
    }

    @Override // dl.w0
    public final boolean L() {
        return this.f43026c;
    }

    @Override // dl.w0
    public final boolean M() {
        return true;
    }

    public final boolean h0() {
        return U(Unit.INSTANCE);
    }
}
