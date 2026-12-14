package be;

import A.B;
import dc.C2914i0;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class i implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f23012a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f23013b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f23014c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f23015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f23016e;

    public i(s sVar, String str, long j10, q qVar, u uVar) {
        this.f23016e = sVar;
        this.f23012a = str;
        this.f23013b = j10;
        this.f23014c = qVar;
        this.f23015d = uVar;
    }

    @Override // be.l
    public final void a(Map map) {
        s sVar = this.f23016e;
        HashMap hashMap = sVar.n;
        C2914i0 c2914i0 = sVar.f23074y;
        if (c2914i0.p()) {
            c2914i0.i(this.f23012a + " response: " + map, null, new Object[0]);
        }
        long j10 = this.f23013b;
        if (((q) hashMap.get(Long.valueOf(j10))) == this.f23014c) {
            hashMap.remove(Long.valueOf(j10));
            String str = (String) map.get("s");
            boolean equals = str.equals("ok");
            u uVar = this.f23015d;
            if (equals) {
                uVar.p(null, null);
            } else {
                uVar.p(str, (String) map.get("d"));
            }
        } else if (c2914i0.p()) {
            c2914i0.i(B.l("Ignoring on complete for put ", j10, " because it was removed already."), null, new Object[0]);
        }
        sVar.b();
    }
}
