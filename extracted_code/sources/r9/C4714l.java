package r9;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: r9.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4714l implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4715m f54564b;

    public /* synthetic */ C4714l(C4715m c4715m, int i10) {
        this.f54563a = i10;
        this.f54564b = c4715m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f54563a) {
            case 0:
                C4715m c4715m = this.f54564b;
                c4715m.f54567c.invoke(c4715m.f54572h.a("dismissed", "user_cancelled", null));
                c4715m.c();
                break;
            default:
                C4715m c4715m2 = this.f54564b;
                C4708f c4708f = c4715m2.f54576l;
                if (c4708f != null) {
                    c4708f.f54538a.getApplication().unregisterActivityLifecycleCallbacks(c4708f);
                }
                c4715m2.f54576l = null;
                c4715m2.c();
                break;
        }
        return Unit.INSTANCE;
    }
}
