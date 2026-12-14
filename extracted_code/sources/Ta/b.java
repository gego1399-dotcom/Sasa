package Ta;

import A2.k;
import dc.C2936u;
import java.util.ArrayList;
import java.util.Iterator;
import kh.C4046a;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ya.s;
import ya.t;
import ya.y;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15722a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15723b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f15722a = i10;
        this.f15723b = obj;
    }

    @Override // ya.s
    public final void a(y yVar) {
        switch (this.f15722a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f15723b;
                try {
                    if (yVar.f58472c == null) {
                        JSONObject jSONObject = yVar.f58473d;
                        if (Intrinsics.areEqual(jSONObject == null ? null : Boolean.valueOf(jSONObject.getBoolean("success")), Boolean.TRUE)) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                k.m(((a) it.next()).f15719a);
                            }
                            break;
                        }
                    }
                } catch (JSONException unused) {
                    return;
                }
                break;
            case 1:
                C2936u c2936u = (C2936u) this.f15723b;
                JSONObject jSONObject2 = yVar.f58473d;
                if (jSONObject2 != null) {
                    c2936u.f42265c = jSONObject2.optString("access_token");
                    c2936u.f42263a = jSONObject2.optInt("expires_at");
                    c2936u.f42264b = jSONObject2.optInt("expires_in");
                    c2936u.f42267e = Long.valueOf(jSONObject2.optLong("data_access_expiration_time"));
                    c2936u.f42266d = jSONObject2.optString("graph_domain", null);
                    break;
                }
                break;
            default:
                t tVar = (t) this.f15723b;
                if (tVar != null) {
                    JSONObject jSONObject3 = yVar.f58471b;
                    io.flutter.plugin.common.a aVar = ((C4046a) tVar).f50705a;
                    try {
                        aVar.success(jSONObject3.toString());
                        break;
                    } catch (Exception e10) {
                        aVar.error("FAILED", e10.getMessage(), null);
                    }
                }
                break;
        }
    }
}
