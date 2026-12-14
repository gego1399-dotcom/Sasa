package b6;

import com.braze.storage.TriggerDataStoreProvider$Companion;
import com.braze.storage.t;
import com.braze.storage.y1;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22862a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22863b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22864c;

    public /* synthetic */ g(int i10, String str, Object obj) {
        this.f22862a = i10;
        this.f22863b = str;
        this.f22864c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String migrateTriggersStorageToJson$lambda$4$lambda$3;
        switch (this.f22862a) {
            case 0:
                migrateTriggersStorageToJson$lambda$4$lambda$3 = TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$4$lambda$3(this.f22863b, this.f22864c);
                return migrateTriggersStorageToJson$lambda$4$lambda$3;
            case 1:
                return t.a(this.f22863b, this.f22864c);
            case 2:
                return t.b(this.f22863b, this.f22864c);
            default:
                return y1.a(this.f22863b, this.f22864c);
        }
    }
}
