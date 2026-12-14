package Qd;

import Rd.C0810k0;
import Rd.C0812l0;
import Rd.C0814m0;
import nc.J0;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final J0 f12873a;

    static {
        ue.d dVar = new ue.d();
        a aVar = a.f12831a;
        dVar.a(p.class, aVar);
        dVar.a(b.class, aVar);
        f12873a = new J0(13, dVar);
    }

    public static b a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j10 = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new b(string, string2, string3, string4, j10);
    }

    public final C0812l0 b() {
        C0810k0 c0810k0 = new C0810k0();
        b bVar = (b) this;
        String str = bVar.f12840e;
        if (str == null) {
            throw new NullPointerException("Null variantId");
        }
        String str2 = bVar.f12837b;
        if (str2 == null) {
            throw new NullPointerException("Null rolloutId");
        }
        c0810k0.f14209a = new C0814m0(str2, str);
        c0810k0.b(bVar.f12838c);
        c0810k0.c(bVar.f12839d);
        c0810k0.d(bVar.f12841f);
        return c0810k0.a();
    }
}
