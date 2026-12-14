package F4;

import g0.AbstractC3328c;
import h1.AbstractC3533l;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f extends Zl.b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4952a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4953b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4954c;

    /* renamed from: d, reason: collision with root package name */
    public final i f4955d;

    public f(Object value, String str, a aVar, int i10) {
        Intrinsics.d(value, "value");
        AbstractC3533l.p(i10, "verificationMode");
        this.f4952a = value;
        this.f4953b = str;
        this.f4954c = i10;
        String message = Zl.b.r(value, str);
        Intrinsics.d(message, "message");
        i iVar = new i(message);
        StackTraceElement[] stackTrace = iVar.getStackTrace();
        Intrinsics.c(stackTrace, "stackTrace");
        iVar.setStackTrace((StackTraceElement[]) ArraysKt.D(stackTrace).toArray(new StackTraceElement[0]));
        this.f4955d = iVar;
    }

    @Override // Zl.b
    public final Zl.b G(String str, Function1 condition) {
        Intrinsics.d(condition, "condition");
        return this;
    }

    @Override // Zl.b
    public final Object o() {
        int d7 = AbstractC3328c.d(this.f4954c);
        if (d7 == 0) {
            throw this.f4955d;
        }
        if (d7 != 1) {
            if (d7 == 2) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        String message = Zl.b.r(this.f4952a, this.f4953b);
        Intrinsics.d(message, "message");
        return null;
    }
}
