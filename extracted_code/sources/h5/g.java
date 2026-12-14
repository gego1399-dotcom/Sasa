package H5;

import com.braze.dispatch.h;
import com.braze.managers.h0;
import com.braze.managers.r;
import com.braze.models.k;
import com.braze.storage.d1;
import com.braze.storage.j;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6175a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f6176b;

    public /* synthetic */ g(k kVar, int i10) {
        this.f6175a = i10;
        this.f6176b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f6175a) {
            case 0:
                return h.a(this.f6176b);
            case 1:
                return h0.b(this.f6176b);
            case 2:
                return r.b(this.f6176b);
            case 3:
                return r.c(this.f6176b);
            case 4:
                return r.d(this.f6176b);
            case 5:
                return r.e(this.f6176b);
            case 6:
                return r.f(this.f6176b);
            case 7:
                return d1.b(this.f6176b);
            default:
                return j.c(this.f6176b);
        }
    }
}
