package Qa;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ya.s;
import ya.y;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12806a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12807b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f12806a = i10;
        this.f12807b = obj;
    }

    @Override // ya.s
    public final void a(y yVar) {
        switch (this.f12806a) {
            case 0:
                List list = (List) this.f12807b;
                try {
                    if (yVar.f58472c == null) {
                        JSONObject jSONObject = yVar.f58473d;
                        if (Intrinsics.areEqual(jSONObject == null ? null : Boolean.valueOf(jSONObject.getBoolean("success")), Boolean.TRUE)) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((Pa.c) it.next()).a();
                            }
                            break;
                        }
                    }
                } catch (JSONException unused) {
                    return;
                }
                break;
            case 1:
                List list2 = (List) this.f12807b;
                try {
                    if (yVar.f58472c == null) {
                        JSONObject jSONObject2 = yVar.f58473d;
                        if (Intrinsics.areEqual(jSONObject2 == null ? null : Boolean.valueOf(jSONObject2.getBoolean("success")), Boolean.TRUE)) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                ((Pa.c) it2.next()).a();
                            }
                            break;
                        }
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
            default:
                Pa.c cVar = (Pa.c) this.f12807b;
                try {
                    if (yVar.f58472c == null) {
                        JSONObject jSONObject3 = yVar.f58473d;
                        if (Intrinsics.areEqual(jSONObject3 == null ? null : Boolean.valueOf(jSONObject3.getBoolean("success")), Boolean.TRUE)) {
                            cVar.a();
                            break;
                        }
                    }
                } catch (JSONException unused3) {
                    return;
                }
                break;
        }
    }
}
