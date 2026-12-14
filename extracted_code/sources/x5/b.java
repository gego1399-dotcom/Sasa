package X5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18301a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18302b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f18301a = i10;
        this.f18302b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f18301a) {
            case 0:
                return com.braze.requests.c.a(this.f18302b);
            case 1:
                return com.braze.support.d.c(this.f18302b);
            case 2:
                return com.braze.support.d.d(this.f18302b);
            case 3:
                return com.braze.support.d.a(this.f18302b);
            default:
                return com.braze.support.d.b(this.f18302b);
        }
    }
}
