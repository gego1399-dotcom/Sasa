package L;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class C implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9401a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F f9402b;

    public /* synthetic */ C(F f6, int i10) {
        this.f9401a = i10;
        this.f9402b = f6;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9401a) {
            case 0:
                K.j jVar = (K.j) this.f9402b.f9408o.invoke();
                int c2 = jVar.c();
                int i10 = 0;
                while (true) {
                    if (i10 >= c2) {
                        i10 = -1;
                    } else if (!Intrinsics.areEqual(jVar.d(i10), obj)) {
                        i10++;
                    }
                }
                return Integer.valueOf(i10);
            default:
                int intValue = ((Integer) obj).intValue();
                F f6 = this.f9402b;
                K.j jVar2 = (K.j) f6.f9408o.invoke();
                if (intValue < 0 || intValue >= jVar2.c()) {
                    StringBuilder l10 = j0.f.l(intValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                    l10.append(jVar2.c());
                    l10.append(')');
                    H.b.a(l10.toString());
                }
                dl.J.x(f6.y0(), null, null, new E(f6, intValue, null, 0), 3);
                return Boolean.TRUE;
        }
    }
}
