package Vf;

import Kf.d;
import Kf.k;
import Kf.l;
import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class c extends a {

    /* renamed from: g, reason: collision with root package name */
    public Long f17043g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f17044h;

    /* renamed from: i, reason: collision with root package name */
    public final String f17045i;

    public c(String str, Map map, String str2) {
        super(str);
        this.f17043g = null;
        this.f17044h = map;
        this.f17045i = str2;
    }

    @Override // Vf.a
    public final void b(l lVar, d dVar) {
        JSONObject jSONObject = new JSONObject();
        Map unmodifiableMap = Collections.unmodifiableMap(dVar.f9187c);
        for (String str : unmodifiableMap.keySet()) {
            k kVar = (k) unmodifiableMap.get(str);
            kVar.getClass();
            JSONObject jSONObject2 = new JSONObject();
            Wf.c.b("vendorKey", kVar.f9217a, jSONObject2);
            Wf.c.b("resourceUrl", kVar.f9218b.toString(), jSONObject2);
            Wf.c.b("verificationParameters", kVar.f9219c, jSONObject2);
            Wf.c.b(str, jSONObject2, jSONObject);
        }
        c(lVar, dVar, jSONObject);
    }

    @Override // Vf.a
    public final void f() {
        long max = Math.max(4000 - (this.f17043g == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f17043g.longValue(), TimeUnit.NANOSECONDS)), 2000L);
        Handler handler = new Handler(Looper.getMainLooper());
        Pf.a aVar = this.f17040d;
        this.f17040d = null;
        if (aVar != null) {
            handler.postDelayed(new A2.b(23, aVar), max);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c9, code lost:
    
        if (((java.util.ArrayList) r2.b()).size() > 0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Vf.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Vf.c.g():void");
    }
}
