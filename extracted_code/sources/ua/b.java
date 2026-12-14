package ua;

import com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao_Impl;
import f2.C3252b;
import kotlin.jvm.functions.Function1;
import q4.InterfaceC4643a;
import xe.g;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55453a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f55454b;

    public /* synthetic */ b(long j10, int i10) {
        this.f55453a = i10;
        this.f55454b = j10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int deleteEventsOlderThan$lambda$0;
        switch (this.f55453a) {
            case 0:
                deleteEventsOlderThan$lambda$0 = CachedHitEventsDao_Impl.deleteEventsOlderThan$lambda$0("DELETE FROM tracking_perseus_events WHERE timestamp < ?", this.f55454b, (InterfaceC4643a) obj);
                return Integer.valueOf(deleteEventsOlderThan$lambda$0);
            default:
                ((C3252b) obj).f(g.f57532b, Long.valueOf(this.f55454b));
                return null;
        }
    }
}
