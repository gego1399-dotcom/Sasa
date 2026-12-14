package b2;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class f0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1428A f22736c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Em.X f22737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f22738e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(C1428A c1428a, Em.X x10, Function2 function2) {
        super(1);
        this.f22736c = c1428a;
        this.f22737d = x10;
        this.f22738e = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit;
        Throwable th2 = (Throwable) obj;
        this.f22736c.invoke(th2);
        fl.i iVar = (fl.i) this.f22737d.f4420d;
        iVar.h(th2, false);
        do {
            Object a2 = fl.p.a(iVar.r());
            if (a2 != null) {
                this.f22738e.invoke(a2, th2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
        } while (unit != null);
        return Unit.INSTANCE;
    }
}
