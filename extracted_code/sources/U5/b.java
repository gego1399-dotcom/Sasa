package U5;

import com.braze.models.response.g;
import com.braze.models.response.m;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16104a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f16105b;

    public /* synthetic */ b(JSONObject jSONObject, int i10) {
        this.f16104a = i10;
        this.f16105b = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16104a) {
            case 0:
                return g.a(this.f16105b);
            case 1:
                return g.b(this.f16105b);
            case 2:
                return m.k(this.f16105b);
            default:
                return com.braze.triggers.utils.c.a(this.f16105b);
        }
    }
}
