package B5;

import com.braze.BrazeUser;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final /* synthetic */ class S implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1523a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1524b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f1525c;

    public /* synthetic */ S(JSONObject jSONObject, String str, int i10) {
        this.f1523a = i10;
        this.f1524b = str;
        this.f1525c = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String customUserAttribute$lambda$49;
        switch (this.f1523a) {
            case 0:
                customUserAttribute$lambda$49 = BrazeUser.setCustomUserAttribute$lambda$49(this.f1524b, this.f1525c);
                return customUserAttribute$lambda$49;
            default:
                return com.braze.models.outgoing.event.a.b(this.f1524b, this.f1525c);
        }
    }
}
