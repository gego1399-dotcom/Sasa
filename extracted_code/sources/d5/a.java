package D5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3371a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.util.d f3372b;

    public /* synthetic */ a(com.braze.requests.util.d dVar, int i10) {
        this.f3371a = i10;
        this.f3372b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f3371a) {
            case 0:
                return com.braze.communication.b.a(this.f3372b);
            default:
                return com.braze.requests.d.a(this.f3372b);
        }
    }
}
