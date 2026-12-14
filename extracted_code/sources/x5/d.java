package X5;

import com.braze.requests.v;
import com.braze.requests.w;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18306a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.models.response.d f18307b;

    public /* synthetic */ d(com.braze.models.response.d dVar, int i10) {
        this.f18306a = i10;
        this.f18307b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f18306a) {
            case 0:
                return com.braze.requests.d.b(this.f18307b);
            case 1:
                return v.a(this.f18307b);
            default:
                return w.a(this.f18307b);
        }
    }
}
