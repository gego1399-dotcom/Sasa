package B5;

import com.braze.BrazeUser;
import com.braze.configuration.CachedConfigurationProvider;
import com.braze.storage.w2;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class P implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1518b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1519c;

    public /* synthetic */ P(int i10, String str, Object obj) {
        this.f1517a = i10;
        this.f1518b = str;
        this.f1519c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String customAttribute$lambda$73$lambda$71;
        String customAttribute$lambda$73$lambda$72;
        String resourceConfigurationValue$lambda$1;
        String runtimeConfigurationValue$lambda$0;
        String readResourceValue$lambda$2;
        switch (this.f1517a) {
            case 0:
                customAttribute$lambda$73$lambda$71 = BrazeUser.setCustomAttribute$lambda$73$lambda$71(this.f1518b, this.f1519c);
                return customAttribute$lambda$73$lambda$71;
            case 1:
                customAttribute$lambda$73$lambda$72 = BrazeUser.setCustomAttribute$lambda$73$lambda$72(this.f1518b, this.f1519c);
                return customAttribute$lambda$73$lambda$72;
            case 2:
                resourceConfigurationValue$lambda$1 = CachedConfigurationProvider.getResourceConfigurationValue$lambda$1(this.f1518b, this.f1519c);
                return resourceConfigurationValue$lambda$1;
            case 3:
                runtimeConfigurationValue$lambda$0 = CachedConfigurationProvider.getRuntimeConfigurationValue$lambda$0(this.f1518b, this.f1519c);
                return runtimeConfigurationValue$lambda$0;
            case 4:
                readResourceValue$lambda$2 = CachedConfigurationProvider.readResourceValue$lambda$2(this.f1518b, this.f1519c);
                return readResourceValue$lambda$2;
            case 5:
                return w2.d(this.f1518b, this.f1519c);
            default:
                return w2.b(this.f1518b, this.f1519c);
        }
    }
}
