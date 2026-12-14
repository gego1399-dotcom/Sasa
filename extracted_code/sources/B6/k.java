package b6;

import com.braze.storage.g0;
import com.braze.storage.o0;
import f2.C3255e;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22871a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22872b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3255e f22873c;

    public /* synthetic */ k(C3255e c3255e, Object obj) {
        this.f22871a = 0;
        this.f22873c = c3255e;
        this.f22872b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f22871a) {
            case 0:
                return g0.a(this.f22873c, this.f22872b);
            case 1:
                return o0.a(this.f22872b, this.f22873c);
            default:
                return o0.b(this.f22872b, this.f22873c);
        }
    }

    public /* synthetic */ k(Object obj, C3255e c3255e, int i10) {
        this.f22871a = i10;
        this.f22872b = obj;
        this.f22873c = c3255e;
    }
}
