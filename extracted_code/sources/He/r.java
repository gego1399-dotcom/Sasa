package He;

import android.content.Context;
import eh.AbstractC3214b;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6490a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f6491b;

    public /* synthetic */ r(Context context, int i10) {
        this.f6490a = i10;
        this.f6491b = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f6490a) {
            case 0:
                File p10 = Vb.c.p(this.f6491b, "firebaseSessions/sessionConfigsDataStore.data");
                C0437s.c(p10);
                return p10;
            case 1:
                File p11 = Vb.c.p(this.f6491b, "firebaseSessions/sessionDataStore.data");
                C0437s.c(p11);
                return p11;
            case 2:
                return com.braze.managers.y.a(this.f6491b);
            case 3:
                return AbstractC3214b.a(this.f6491b);
            default:
                return Boolean.valueOf(Ol.l.Q(this.f6491b));
        }
    }
}
