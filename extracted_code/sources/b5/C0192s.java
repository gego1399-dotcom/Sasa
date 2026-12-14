package B5;

import A0.AbstractC0073q;
import com.braze.Braze;
import com.braze.managers.k0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0192s implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1598b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1599c;

    public /* synthetic */ C0192s(long j10, com.braze.dispatch.f fVar) {
        this.f1597a = 1;
        this.f1598b = j10;
        this.f1599c = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit schedulePushDelivery$lambda$195;
        switch (this.f1597a) {
            case 0:
                schedulePushDelivery$lambda$195 = Braze.schedulePushDelivery$lambda$195((Braze) this.f1599c, this.f1598b);
                return schedulePushDelivery$lambda$195;
            case 1:
                return com.braze.dispatch.f.a(this.f1598b, (com.braze.dispatch.f) this.f1599c);
            case 2:
                return k0.a((k0) this.f1599c, this.f1598b);
            case 3:
                return com.braze.requests.framework.b.c((com.braze.requests.framework.b) this.f1599c, this.f1598b);
            case 4:
                return com.braze.triggers.managers.h.b((com.braze.triggers.actions.g) this.f1599c, this.f1598b);
            default:
                return ((A0.O) ((AbstractC0073q) this.f1599c)).b(this.f1598b);
        }
    }

    public /* synthetic */ C0192s(Object obj, long j10, int i10) {
        this.f1597a = i10;
        this.f1599c = obj;
        this.f1598b = j10;
    }
}
