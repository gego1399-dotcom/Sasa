package h0;

import kotlin.jvm.functions.Function1;
import r0.C4680e;

/* loaded from: classes3.dex */
public final class Y implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45778a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f45779b;

    public /* synthetic */ Y(int i10, Function1 function1) {
        this.f45778a = i10;
        this.f45779b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j10;
        switch (this.f45778a) {
            case 0:
                return this.f45779b.invoke(Long.valueOf(((Number) obj).longValue() / 1000000));
            default:
                r0.l lVar = (r0.l) obj;
                synchronized (r0.n.f54460c) {
                    j10 = r0.n.f54462e;
                    r0.n.f54462e = 1 + j10;
                }
                return new C4680e(j10, lVar, this.f45779b);
        }
    }
}
