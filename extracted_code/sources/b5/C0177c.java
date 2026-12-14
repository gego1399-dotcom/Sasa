package B5;

import com.braze.Braze;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0177c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1552b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1553c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1554d;

    public /* synthetic */ C0177c(int i10, long j10, Object obj, Object obj2) {
        this.f1551a = i10;
        this.f1553c = obj;
        this.f1554d = obj2;
        this.f1552b = j10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit logPushDelivery$lambda$193;
        switch (this.f1551a) {
            case 0:
                logPushDelivery$lambda$193 = Braze.logPushDelivery$lambda$193((Braze) this.f1553c, (String) this.f1554d, this.f1552b);
                return logPushDelivery$lambda$193;
            case 1:
                return com.braze.requests.framework.e.a((com.braze.requests.framework.h) this.f1553c, this.f1552b, (com.braze.models.response.d) this.f1554d);
            case 2:
                return com.braze.requests.framework.e.a((com.braze.requests.framework.g) this.f1553c, (com.braze.requests.framework.h) this.f1554d, this.f1552b);
            default:
                return com.braze.requests.framework.queue.c.a((com.braze.requests.framework.h) this.f1553c, this.f1552b, (com.braze.requests.framework.h) this.f1554d);
        }
    }

    public /* synthetic */ C0177c(com.braze.requests.framework.h hVar, long j10, Object obj, int i10) {
        this.f1551a = i10;
        this.f1553c = hVar;
        this.f1552b = j10;
        this.f1554d = obj;
    }
}
