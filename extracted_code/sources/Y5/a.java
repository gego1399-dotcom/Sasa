package Y5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18636a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.framework.b f18637b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f18638c;

    public /* synthetic */ a(com.braze.requests.framework.b bVar, long j10, int i10) {
        this.f18636a = i10;
        this.f18637b = bVar;
        this.f18638c = j10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f18636a) {
            case 0:
                return com.braze.requests.framework.b.d(this.f18637b, this.f18638c);
            case 1:
                return com.braze.requests.framework.b.a(this.f18637b, this.f18638c);
            default:
                return com.braze.requests.framework.b.b(this.f18637b, this.f18638c);
        }
    }
}
