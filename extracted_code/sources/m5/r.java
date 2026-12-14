package M5;

import com.braze.managers.k0;
import com.braze.models.FeatureFlag;
import com.braze.storage.FeatureFlagsDataStoreProvider$Companion;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final /* synthetic */ class r implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeatureFlag f10189b;

    public /* synthetic */ r(FeatureFlag featureFlag, int i10) {
        this.f10188a = i10;
        this.f10189b = featureFlag;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        JSONObject properties_delegate$lambda$1;
        JSONObject _init_$lambda$4;
        String properties_delegate$lambda$1$lambda$0;
        String _init_$lambda$4$lambda$3;
        String migrateFeatureFlagStorageToJson$lambda$6$lambda$4;
        switch (this.f10188a) {
            case 0:
                return k0.a(this.f10189b);
            case 1:
                properties_delegate$lambda$1 = FeatureFlag.properties_delegate$lambda$1(this.f10189b);
                return properties_delegate$lambda$1;
            case 2:
                _init_$lambda$4 = FeatureFlag._init_$lambda$4(this.f10189b);
                return _init_$lambda$4;
            case 3:
                properties_delegate$lambda$1$lambda$0 = FeatureFlag.properties_delegate$lambda$1$lambda$0(this.f10189b);
                return properties_delegate$lambda$1$lambda$0;
            case 4:
                _init_$lambda$4$lambda$3 = FeatureFlag._init_$lambda$4$lambda$3(this.f10189b);
                return _init_$lambda$4$lambda$3;
            case 5:
                return com.braze.models.outgoing.event.a.b(this.f10189b);
            default:
                migrateFeatureFlagStorageToJson$lambda$6$lambda$4 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$6$lambda$4(this.f10189b);
                return migrateFeatureFlagStorageToJson$lambda$6$lambda$4;
        }
    }
}
