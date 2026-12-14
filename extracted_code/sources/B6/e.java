package b6;

import com.braze.storage.PushDeliveryDataStoreProvider$Companion;
import com.braze.storage.PushMaxDataStoreProvider$Companion;
import com.braze.storage.SessionStorageDataStoreProvider$Companion;
import com.braze.storage.r1;
import com.braze.storage.z0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22858a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f22859b;

    public /* synthetic */ e(LinkedHashMap linkedHashMap, int i10) {
        this.f22858a = i10;
        this.f22859b = linkedHashMap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String migratePushDeliveryEventsToJson$lambda$4$lambda$3;
        String migratePushMaxStorageToJson$lambda$5$lambda$4;
        String migrateSealedSessionsMapToJson$lambda$4$lambda$3;
        switch (this.f22858a) {
            case 0:
                migratePushDeliveryEventsToJson$lambda$4$lambda$3 = PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$4$lambda$3(this.f22859b);
                return migratePushDeliveryEventsToJson$lambda$4$lambda$3;
            case 1:
                migratePushMaxStorageToJson$lambda$5$lambda$4 = PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$5$lambda$4(this.f22859b);
                return migratePushMaxStorageToJson$lambda$5$lambda$4;
            case 2:
                migrateSealedSessionsMapToJson$lambda$4$lambda$3 = SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$4$lambda$3(this.f22859b);
                return migrateSealedSessionsMapToJson$lambda$4$lambda$3;
            case 3:
                return r1.a(this.f22859b);
            case 4:
                return z0.a((Map) this.f22859b);
            default:
                return com.braze.triggers.managers.h.a(this.f22859b);
        }
    }
}
