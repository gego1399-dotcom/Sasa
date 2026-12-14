package Uj;

import gk.AbstractC3410e;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class m0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16346c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f16347d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(n0 n0Var, int i10) {
        super(0);
        this.f16346c = i10;
        this.f16347d = n0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16346c) {
            case 0:
                t0 t0Var = this.f16347d.f16356b;
                Type type = t0Var != null ? (Type) t0Var.invoke() : null;
                Intrinsics.checkNotNull(type);
                return AbstractC3410e.c(type);
            default:
                n0 n0Var = this.f16347d;
                return n0Var.d(n0Var.f16355a);
        }
    }
}
