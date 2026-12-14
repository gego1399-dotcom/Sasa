package A;

import B.C0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class c0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f103c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f104d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(d0 d0Var, int i10) {
        super(1);
        this.f103c = i10;
        this.f104d = d0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f103c) {
            case 0:
                C0 c0 = (C0) obj;
                T t9 = T.f70a;
                T t10 = T.f71b;
                boolean c2 = c0.c(t9, t10);
                Object obj2 = null;
                d0 d0Var = this.f104d;
                if (c2) {
                    O o3 = d0Var.f109r.f117a.f204b;
                    if (o3 != null) {
                        obj2 = o3.f62c;
                    }
                } else if (c0.c(t10, T.f72c)) {
                    O o10 = d0Var.f110s.f129a.f204b;
                    if (o10 != null) {
                        obj2 = o10.f62c;
                    }
                } else {
                    obj2 = Z.f92d;
                }
                return obj2 == null ? Z.f92d : obj2;
            default:
                C0 c02 = (C0) obj;
                T t11 = T.f70a;
                T t12 = T.f71b;
                boolean c4 = c02.c(t11, t12);
                d0 d0Var2 = this.f104d;
                if (c4) {
                    d0Var2.f109r.f117a.getClass();
                    return Z.f91c;
                }
                if (!c02.c(t12, T.f72c)) {
                    return Z.f91c;
                }
                d0Var2.f110s.f129a.getClass();
                return Z.f91c;
        }
    }
}
