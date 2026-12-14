package be;

import Rh.C;
import dc.C2912h0;
import dc.C2914i0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class k implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f23020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f23021b;

    public k(s sVar, p pVar) {
        this.f23021b = sVar;
        this.f23020a = pVar;
    }

    @Override // be.l
    public final void a(Map map) {
        String str = (String) map.get("s");
        boolean equals = str.equals("ok");
        s sVar = this.f23021b;
        p pVar = this.f23020a;
        if (equals) {
            Map map2 = (Map) map.get("d");
            if (map2.containsKey("w")) {
                List list = (List) map2.get("w");
                r rVar = pVar.f23036b;
                if (list.contains("no_index")) {
                    String str2 = "\".indexOn\": \"" + rVar.f23044b.get("i") + '\"';
                    C2914i0 c2914i0 = sVar.f23074y;
                    StringBuilder v10 = C.v("Using an unspecified index. Your data will be downloaded and filtered on the client. Consider adding '", str2, "' at ");
                    v10.append(kotlin.jvm.internal.j.b0(rVar.f23043a));
                    v10.append(" to your security and Firebase Database rules for better performance");
                    c2914i0.x(v10.toString());
                }
            }
        }
        HashMap hashMap = sVar.f23066p;
        r rVar2 = pVar.f23036b;
        C2912h0 c2912h0 = pVar.f23035a;
        if (((p) hashMap.get(rVar2)) == pVar) {
            if (str.equals("ok")) {
                c2912h0.p(null, null);
            } else {
                sVar.f(pVar.f23036b);
                c2912h0.p(str, (String) map.get("d"));
            }
        }
    }
}
