package be;

import A.B;
import java.util.Map;

/* loaded from: classes3.dex */
public final class g implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23008a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23009b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f23008a = i10;
        this.f23009b = obj;
    }

    @Override // be.l
    public final void a(Map map) {
        String str;
        switch (this.f23008a) {
            case 0:
                String str2 = (String) map.get("s");
                if (str2.equals("ok")) {
                    str2 = null;
                    str = null;
                } else {
                    str = (String) map.get("d");
                }
                u uVar = (u) this.f23009b;
                if (uVar != null) {
                    uVar.p(str2, str);
                    break;
                }
                break;
            default:
                s sVar = (s) this.f23009b;
                String str3 = (String) map.get("s");
                if (!str3.equals("ok")) {
                    String str4 = (String) map.get("d");
                    if (sVar.f23074y.p()) {
                        sVar.f23074y.i(B.o("Failed to send stats: ", str3, " (message: ", str4, ")"), null, new Object[0]);
                        break;
                    }
                }
                break;
        }
    }
}
