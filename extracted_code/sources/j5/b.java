package J5;

import com.braze.triggers.managers.f;
import com.braze.triggers.managers.h;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8248a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.actions.a f8249b;

    public /* synthetic */ b(com.braze.triggers.actions.a aVar, int i10) {
        this.f8248a = i10;
        this.f8249b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f8248a) {
            case 0:
                return com.braze.events.a.a(this.f8249b);
            case 1:
                return com.braze.triggers.managers.a.a(this.f8249b);
            case 2:
                return com.braze.triggers.managers.b.b(this.f8249b);
            case 3:
                return com.braze.triggers.managers.b.c(this.f8249b);
            case 4:
                return f.f(this.f8249b);
            case 5:
                return f.d(this.f8249b);
            case 6:
                return f.g(this.f8249b);
            case 7:
                return f.c(this.f8249b);
            case 8:
                return h.c(this.f8249b);
            case 9:
                return h.a(this.f8249b);
            default:
                return h.b(this.f8249b);
        }
    }
}
