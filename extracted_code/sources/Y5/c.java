package Y5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18642a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.framework.h f18643b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f18644c;

    public /* synthetic */ c(long j10, com.braze.requests.framework.h hVar) {
        this.f18642a = 2;
        this.f18644c = j10;
        this.f18643b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f18642a) {
            case 0:
                return com.braze.requests.framework.b.a(this.f18643b, this.f18644c);
            case 1:
                return com.braze.requests.framework.e.a(this.f18643b, this.f18644c);
            case 2:
                return com.braze.requests.framework.g.b(this.f18644c, this.f18643b);
            default:
                return com.braze.requests.framework.h.a(this.f18643b, this.f18644c);
        }
    }

    public /* synthetic */ c(com.braze.requests.framework.h hVar, long j10, int i10) {
        this.f18642a = i10;
        this.f18643b = hVar;
        this.f18644c = j10;
    }
}
