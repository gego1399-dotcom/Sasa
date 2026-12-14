package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.HasApiKey;
import java.util.ArrayList;
import java.util.Iterator;
import tc.C4874j;
import tc.C4881q;
import y.C5259b;
import y.C5263f;

/* loaded from: classes3.dex */
public final class I {

    /* renamed from: d, reason: collision with root package name */
    public int f28819d;

    /* renamed from: b, reason: collision with root package name */
    public final C5263f f28817b = new C5263f(0);

    /* renamed from: c, reason: collision with root package name */
    public final C4874j f28818c = new C4874j();

    /* renamed from: e, reason: collision with root package name */
    public boolean f28820e = false;

    /* renamed from: a, reason: collision with root package name */
    public final C5263f f28816a = new C5263f(0);

    public I(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f28816a.put(((HasApiKey) it.next()).getApiKey(), null);
        }
        this.f28819d = this.f28816a.f57902c;
    }

    public final C5259b a() {
        return (C5259b) this.f28816a.keySet();
    }

    public final C4881q b() {
        return this.f28818c.f55147a;
    }

    public final void c(ApiKey apiKey, ConnectionResult connectionResult, String str) {
        C5263f c5263f = this.f28816a;
        c5263f.put(apiKey, connectionResult);
        C5263f c5263f2 = this.f28817b;
        c5263f2.put(apiKey, str);
        this.f28819d--;
        if (!connectionResult.f()) {
            this.f28820e = true;
        }
        if (this.f28819d == 0) {
            boolean z5 = this.f28820e;
            C4874j c4874j = this.f28818c;
            if (z5) {
                c4874j.a(new Fb.d(c5263f));
            } else {
                c4874j.b(c5263f2);
            }
        }
    }
}
