package M5;

import com.braze.managers.k0;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class q implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10186a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f10187b;

    public /* synthetic */ q(k0 k0Var, int i10) {
        this.f10186a = i10;
        this.f10187b = k0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10186a) {
            case 0:
                return k0.a(this.f10187b);
            default:
                return k0.b(this.f10187b);
        }
    }
}
