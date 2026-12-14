package Y5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18645a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.framework.h f18646b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f18647c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f18648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f18649e;

    public /* synthetic */ d(com.braze.requests.framework.h hVar, long j10, long j11, Object obj, int i10) {
        this.f18645a = i10;
        this.f18646b = hVar;
        this.f18647c = j10;
        this.f18648d = j11;
        this.f18649e = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f18645a) {
            case 0:
                return com.braze.requests.framework.b.a(this.f18646b, this.f18647c, this.f18648d, (com.braze.requests.util.f) this.f18649e);
            default:
                return com.braze.requests.framework.g.a(this.f18646b, this.f18647c, this.f18648d, (com.braze.requests.framework.g) this.f18649e);
        }
    }
}
