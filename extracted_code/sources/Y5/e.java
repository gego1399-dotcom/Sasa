package Y5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18650a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.framework.g f18651b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f18652c;

    public /* synthetic */ e(com.braze.requests.framework.g gVar, long j10, int i10) {
        this.f18650a = i10;
        this.f18651b = gVar;
        this.f18652c = j10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f18650a) {
            case 0:
                return com.braze.requests.framework.g.b(this.f18651b, this.f18652c);
            default:
                return com.braze.requests.framework.g.a(this.f18651b, this.f18652c);
        }
    }
}
