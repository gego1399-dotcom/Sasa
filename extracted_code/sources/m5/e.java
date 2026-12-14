package M5;

import com.braze.storage.SdkMetadataDataStoreProvider$Companion;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f10164b;

    public /* synthetic */ e(int i10, List list) {
        this.f10163a = i10;
        this.f10164b = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String migrateMetadataToJson$lambda$4$lambda$3;
        switch (this.f10163a) {
            case 3:
                migrateMetadataToJson$lambda$4$lambda$3 = SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$4$lambda$3(this.f10164b);
                break;
        }
        return ((Rj.y) this.f10164b.get(0)).b();
    }
}
