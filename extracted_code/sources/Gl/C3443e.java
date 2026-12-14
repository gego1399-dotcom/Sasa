package gl;

import fl.EnumC3320a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: gl.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3443e extends hl.e {

    /* renamed from: d, reason: collision with root package name */
    public final Cj.i f45605d;

    /* JADX WARN: Multi-variable type inference failed */
    public C3443e(Function2 function2, Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        super(kVar, i10, enumC3320a);
        this.f45605d = (Cj.i) function2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // hl.e
    public Object d(fl.w wVar, Continuation continuation) {
        Object invoke = this.f45605d.invoke(wVar, continuation);
        return invoke == Bj.h.getCOROUTINE_SUSPENDED() ? invoke : Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // hl.e
    public hl.e e(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return new C3443e(this.f45605d, kVar, i10, enumC3320a);
    }

    @Override // hl.e
    public final String toString() {
        return "block[" + this.f45605d + "] -> " + super.toString();
    }
}
