package h0;

import gh.C3377a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oi.C4529e;

/* loaded from: classes3.dex */
public final class C extends androidx.compose.runtime.e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45707b = 1;

    /* renamed from: c, reason: collision with root package name */
    public final Object f45708c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(Function0 function0) {
        super(function0);
        W w6 = W.f45776f;
        this.f45708c = w6;
    }

    @Override // androidx.compose.runtime.e
    public final C4529e a(Object obj) {
        switch (this.f45707b) {
            case 0:
                return new C4529e(this, obj, obj == null, null, true);
            default:
                return new C4529e(this, obj, obj == null, (I0) this.f45708c, true);
        }
    }

    @Override // androidx.compose.runtime.e
    public R0 b() {
        switch (this.f45707b) {
            case 0:
                return (D) this.f45708c;
            default:
                return super.b();
        }
    }

    public C(Function1 function1) {
        super(new C3377a(1));
        this.f45708c = new D(function1);
    }
}
