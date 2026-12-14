package b6;

import com.braze.storage.PushDeliveryDataStoreProvider$Companion;
import com.braze.storage.PushMaxDataStoreProvider$Companion;
import com.braze.storage.r1;
import kotlin.jvm.functions.Function0;

/* renamed from: b6.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1480d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f22857c;

    public /* synthetic */ C1480d(String str, Long l10, int i10) {
        this.f22855a = i10;
        this.f22856b = str;
        this.f22857c = l10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String migratePushMaxStorageToJson$lambda$3$lambda$1;
        switch (this.f22855a) {
            case 0:
                return PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$2$lambda$1(this.f22856b, this.f22857c);
            case 1:
                migratePushMaxStorageToJson$lambda$3$lambda$1 = PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$3$lambda$1(this.f22856b, this.f22857c);
                return migratePushMaxStorageToJson$lambda$3$lambda$1;
            default:
                return r1.a(this.f22856b, this.f22857c);
        }
    }
}
