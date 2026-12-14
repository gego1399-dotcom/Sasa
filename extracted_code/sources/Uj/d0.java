package Uj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class d0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16306c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f16307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(e0 e0Var, int i10) {
        super(0);
        this.f16306c = i10;
        this.f16307d = e0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16306c) {
            case 0:
                return new c0(this.f16307d);
            default:
                return this.f16307d.w();
        }
    }
}
