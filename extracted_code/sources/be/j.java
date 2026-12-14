package be;

import dc.C2914i0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class j implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Long f23017a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f23018b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f23019c;

    public j(s sVar, Long l10, o oVar) {
        this.f23019c = sVar;
        this.f23017a = l10;
        this.f23018b = oVar;
    }

    @Override // be.l
    public final void a(Map map) {
        s sVar = this.f23019c;
        C2914i0 c2914i0 = sVar.f23074y;
        ConcurrentHashMap concurrentHashMap = sVar.f23065o;
        Long l10 = this.f23017a;
        o oVar = (o) concurrentHashMap.get(l10);
        o oVar2 = this.f23018b;
        if (oVar == oVar2) {
            concurrentHashMap.remove(l10);
            oVar2.f23033b.a(map);
        } else if (c2914i0.p()) {
            c2914i0.i("Ignoring on complete for get " + l10 + " because it was removed already.", null, new Object[0]);
        }
    }
}
