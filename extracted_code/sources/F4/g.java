package F4;

import h1.AbstractC3533l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g extends Zl.b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4956a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4957b;

    /* renamed from: c, reason: collision with root package name */
    public final a f4958c;

    public g(Object value, int i10, a aVar) {
        Intrinsics.d(value, "value");
        AbstractC3533l.p(i10, "verificationMode");
        this.f4956a = value;
        this.f4957b = i10;
        this.f4958c = aVar;
    }

    @Override // Zl.b
    public final Zl.b G(String str, Function1 condition) {
        Intrinsics.d(condition, "condition");
        Object obj = this.f4956a;
        return ((Boolean) condition.invoke(obj)).booleanValue() ? this : new f(obj, str, this.f4958c, this.f4957b);
    }

    @Override // Zl.b
    public final Object o() {
        return this.f4956a;
    }
}
