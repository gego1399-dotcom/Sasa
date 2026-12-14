package K;

import Rj.InterfaceC0847c;
import dl.J;
import h0.O0;
import kotlin.jvm.internal.w;

/* loaded from: classes3.dex */
public final /* synthetic */ class k extends kotlin.jvm.internal.r implements Rj.s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8686b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i10, int i11, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i10);
        this.f8686b = i11;
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0847c computeReflected() {
        return w.f50902a.g(this);
    }

    @Override // Rj.s
    public final Object get() {
        switch (this.f8686b) {
            case 0:
                return ((O0) this.receiver).getValue();
            case 1:
                return ((O0) this.receiver).getValue();
            default:
                return this.receiver.getClass().getSimpleName();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return get();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(il.k kVar) {
        super(kVar, J.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
        this.f8686b = 2;
    }

    @Override // Rj.x
    public final Rj.r g() {
        return ((Rj.s) getReflected()).g();
    }
}
