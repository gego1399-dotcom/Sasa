package be;

import A.B;
import dc.C2914i0;
import de.AbstractC2952c;
import java.util.Map;

/* loaded from: classes3.dex */
public final class h implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f23010a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f23011b;

    public h(s sVar, boolean z5) {
        this.f23011b = sVar;
        this.f23010a = z5;
    }

    @Override // be.l
    public final void a(Map map) {
        s sVar = this.f23011b;
        C2914i0 c2914i0 = sVar.f23074y;
        String str = (String) map.get("s");
        if (str.equals("ok")) {
            sVar.f23060h = m.f23026e;
            sVar.f23048C = 0;
            sVar.i(this.f23010a);
            return;
        }
        sVar.f23067q = null;
        sVar.f23068r = true;
        de.p pVar = sVar.f23053a;
        pVar.getClass();
        pVar.t(AbstractC2952c.f42373c, Boolean.FALSE);
        c2914i0.i(B.o("Authentication failed: ", str, " (", (String) map.get("d"), ")"), null, new Object[0]);
        sVar.f23059g.e(2);
        if (str.equals("invalid_token")) {
            int i10 = sVar.f23048C + 1;
            sVar.f23048C = i10;
            if (i10 >= 3) {
                ce.a aVar = sVar.f23075z;
                aVar.f23721i = aVar.f23716d;
                c2914i0.x("Provided authentication credentials are invalid. This usually indicates your FirebaseApp instance was not initialized correctly. Make sure your google-services.json file has the correct firebase_url and api_key. You can re-download google-services.json from https://console.firebase.google.com/.");
            }
        }
    }
}
