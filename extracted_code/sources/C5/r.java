package C5;

import com.braze.brazeplugin.BrazePlugin;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2617a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f2618b;

    public /* synthetic */ r(HashMap hashMap, int i10) {
        this.f2617a = i10;
        this.f2618b = hashMap;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit processFeatureFlags$lambda$15;
        Unit processContentCards$lambda$3;
        switch (this.f2617a) {
            case 0:
                processFeatureFlags$lambda$15 = BrazePlugin.Companion.processFeatureFlags$lambda$15(this.f2618b, (BrazePlugin) obj);
                return processFeatureFlags$lambda$15;
            default:
                processContentCards$lambda$3 = BrazePlugin.Companion.processContentCards$lambda$3(this.f2618b, (BrazePlugin) obj);
                return processContentCards$lambda$3;
        }
    }
}
