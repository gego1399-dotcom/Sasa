package C5;

import He.J;
import He.K;
import android.util.Log;
import androidx.room.C1396a;
import androidx.room.H;
import b2.C1439b;
import com.braze.BrazeUser;
import com.braze.brazeplugin.BrazePlugin;
import com.braze.enums.Gender;
import com.braze.models.outgoing.AttributionData;
import com.braze.storage.w2;
import com.deliveryhero.adtechsdk.DisplayAdFactory;
import com.deliveryhero.adtechsdk.data.data_source.SettingsDataSource;
import com.deliveryhero.adtechsdk.di.ServiceLocator;
import com.deliveryhero.adtechsdk.di.Services;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao_Impl;
import com.deliveryhero.perseus.data.local.db.entity.DatabaseEventInfo;
import f2.C3252b;
import f2.C3255e;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import q4.InterfaceC4643a;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2592a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2593b;

    public /* synthetic */ i(int i10, Object obj) {
        this.f2592a = i10;
        this.f2593b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit onMethodCall$lambda$4;
        Unit onMethodCall$lambda$50;
        Unit onMethodCall$lambda$56;
        Object singletonInstances$lambda$0;
        DisplayAdFactory registerServices$lambda$5;
        SettingsDataSource registerServices$lambda$6;
        DatabaseEventInfo loggingInformation$lambda$0;
        switch (this.f2592a) {
            case 0:
                onMethodCall$lambda$4 = BrazePlugin.onMethodCall$lambda$4((MethodChannel.Result) this.f2593b, (BrazeUser) obj);
                return onMethodCall$lambda$4;
            case 1:
                onMethodCall$lambda$50 = BrazePlugin.onMethodCall$lambda$50((Gender) this.f2593b, (BrazeUser) obj);
                return onMethodCall$lambda$50;
            case 2:
                onMethodCall$lambda$56 = BrazePlugin.onMethodCall$lambda$56((AttributionData) this.f2593b, (BrazeUser) obj);
                return onMethodCall$lambda$56;
            case 3:
                K k10 = (K) this.f2593b;
                C1439b ex = (C1439b) obj;
                Intrinsics.d(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", ex);
                return new J(k10.f6341a.a(null), null, null);
            case 4:
                H h6 = (H) this.f2593b;
                C1396a config = (C1396a) obj;
                Intrinsics.d(config, "config");
                return h6.createOpenHelper(config);
            case 5:
                return w2.a((w2) this.f2593b, (String) obj);
            case 6:
                singletonInstances$lambda$0 = ServiceLocator.singletonInstances$lambda$0((ServiceLocator) this.f2593b, (String) obj);
                return singletonInstances$lambda$0;
            case 7:
                registerServices$lambda$5 = Services.registerServices$lambda$5((Services) this.f2593b, (ServiceLocator) obj);
                return registerServices$lambda$5;
            case 8:
                registerServices$lambda$6 = Services.registerServices$lambda$6((AdtechSDKSettings) this.f2593b, (ServiceLocator) obj);
                return registerServices$lambda$6;
            case 9:
                loggingInformation$lambda$0 = CachedHitEventsDao_Impl.loggingInformation$lambda$0((CachedHitEventsDao_Impl) this.f2593b, (InterfaceC4643a) obj);
                return loggingInformation$lambda$0;
            default:
                xe.g gVar = (xe.g) this.f2593b;
                C3252b c3252b = (C3252b) obj;
                C3255e c3255e = xe.g.f57533c;
                long j10 = 0;
                for (Map.Entry entry : c3252b.a().entrySet()) {
                    if (entry.getValue() instanceof Set) {
                        C3255e c3255e2 = (C3255e) entry.getKey();
                        Set set = (Set) entry.getValue();
                        String b7 = gVar.b(System.currentTimeMillis());
                        if (set.contains(b7)) {
                            c3252b.f(c3255e2, AbstractC4307q.i(b7));
                            j10++;
                        } else {
                            c3252b.e(c3255e2);
                        }
                    }
                }
                if (j10 == 0) {
                    c3252b.e(c3255e);
                    return null;
                }
                c3252b.f(c3255e, Long.valueOf(j10));
                return null;
        }
    }
}
