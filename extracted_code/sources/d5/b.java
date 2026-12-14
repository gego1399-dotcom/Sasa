package D5;

import android.content.Context;
import com.braze.configuration.CachedConfigurationProvider;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.storage.b1;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3373a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3374b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3375c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3376d;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i10) {
        this.f3373a = i10;
        this.f3374b = obj;
        this.f3375c = obj2;
        this.f3376d = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String readResourceValue$lambda$4;
        switch (this.f3373a) {
            case 0:
                return com.braze.communication.e.a((com.braze.requests.util.d) this.f3374b, (Map) this.f3375c, (JSONObject) this.f3376d);
            case 1:
                readResourceValue$lambda$4 = CachedConfigurationProvider.readResourceValue$lambda$4((com.braze.configuration.d) this.f3374b, (String) this.f3375c, this.f3376d);
                return readResourceValue$lambda$4;
            case 2:
                return com.braze.events.d.a((com.braze.events.d) this.f3374b, (Class) this.f3375c, this.f3376d);
            case 3:
                return com.braze.requests.d.a((com.braze.requests.d) this.f3374b, (com.braze.models.response.c) this.f3375c, (String) this.f3376d);
            case 4:
                return com.braze.requests.d.a((com.braze.requests.d) this.f3374b, (IInAppMessage) this.f3375c, (String) this.f3376d);
            default:
                return b1.a((Context) this.f3374b, (String) this.f3375c, (String) this.f3376d);
        }
    }
}
