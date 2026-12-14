package de;

import com.google.android.gms.internal.identity.C2111q;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class s extends le.e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ io.sentry.config.a f42446e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f42447f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2111q f42448g;

    public s(io.sentry.config.a aVar, HashMap hashMap, C2111q c2111q) {
        this.f42446e = aVar;
        this.f42447f = hashMap;
        this.f42448g = c2111q;
    }

    @Override // le.e
    public final void S(le.c cVar, le.r rVar) {
        le.r L10 = im.c.L(rVar, this.f42446e.I(cVar), this.f42447f);
        if (L10 != rVar) {
            C2957h c2957h = new C2957h(cVar.f51393a);
            C2111q c2111q = this.f42448g;
            c2111q.f29522b = ((le.r) c2111q.f29522b).o(c2957h, L10);
        }
    }
}
