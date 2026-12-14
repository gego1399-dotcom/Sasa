package ua;

import com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao_Impl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import q4.InterfaceC4643a;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55450a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CachedHitEventsDao_Impl f55451b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f55452c;

    public /* synthetic */ a(CachedHitEventsDao_Impl cachedHitEventsDao_Impl, List list, int i10) {
        this.f55450a = i10;
        this.f55451b = cachedHitEventsDao_Impl;
        this.f55452c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit deleteHitEvents$lambda$0;
        List insertEventTimestamps$lambda$0;
        switch (this.f55450a) {
            case 0:
                deleteHitEvents$lambda$0 = CachedHitEventsDao_Impl.deleteHitEvents$lambda$0(this.f55451b, this.f55452c, (InterfaceC4643a) obj);
                return deleteHitEvents$lambda$0;
            default:
                insertEventTimestamps$lambda$0 = CachedHitEventsDao_Impl.insertEventTimestamps$lambda$0(this.f55451b, this.f55452c, (InterfaceC4643a) obj);
                return insertEventTimestamps$lambda$0;
        }
    }
}
