package Qf;

import B9.q;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final /* synthetic */ class d implements Q1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f12903b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12904c;

    public /* synthetic */ d(q qVar, int i10, int i11) {
        this.f12902a = i11;
        this.f12903b = qVar;
        this.f12904c = i10;
    }

    @Override // Q1.a
    public final void accept(Object obj) {
        switch (this.f12902a) {
            case 0:
                String str = (String) obj;
                this.f12903b.f(q.a("__onSuccess", Integer.valueOf(this.f12904c), str != null ? JSONObject.quote(str) : "null"));
                break;
            case 1:
                this.f12903b.f(q.a("__onFailure", Integer.valueOf(this.f12904c)));
                break;
            case 2:
                String str2 = (String) obj;
                this.f12903b.f(q.a("__onSuccess", Integer.valueOf(this.f12904c), str2 != null ? JSONObject.quote(str2) : "null"));
                break;
            default:
                this.f12903b.f(q.a("__onFailure", Integer.valueOf(this.f12904c)));
                break;
        }
    }
}
