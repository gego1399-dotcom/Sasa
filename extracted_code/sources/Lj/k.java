package lj;

import java.util.logging.Level;
import java.util.logging.Logger;
import mj.InterfaceC4326a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class k implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51509a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f51510b;

    public /* synthetic */ k(l lVar, int i10) {
        this.f51509a = i10;
        this.f51510b = lVar;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        switch (this.f51509a) {
            case 0:
                o oVar = this.f51510b.f51511a;
                Logger logger = o.f51517i;
                oVar.getClass();
                o.f51517i.fine("transport is open - connecting");
                tj.e eVar = new tj.e(0);
                eVar.f55244c = oVar.f51519c;
                oVar.f51520d.h(eVar);
                break;
            case 1:
                o oVar2 = this.f51510b.f51511a;
                tj.e eVar2 = (tj.e) objArr[0];
                String str = oVar2.f51519c;
                if (str.equals(eVar2.f55244c)) {
                    switch (eVar2.f55242a) {
                        case 0:
                            Object obj = eVar2.f55245d;
                            if (!(obj instanceof JSONObject) || !((JSONObject) obj).has("sid")) {
                                oVar2.a("connect_error", new p("It seems you are trying to reach a Socket.IO server in v2.x with a v3.x client, which is not possible"));
                                break;
                            } else {
                                try {
                                    ((JSONObject) eVar2.f55245d).getString("sid");
                                    oVar2.j();
                                    break;
                                } catch (JSONException unused) {
                                    return;
                                }
                            }
                            break;
                        case 1:
                            Logger logger2 = o.f51517i;
                            if (logger2.isLoggable(Level.FINE)) {
                                logger2.fine("server disconnect (" + str + ")");
                            }
                            oVar2.g();
                            oVar2.i("io server disconnect");
                            break;
                        case 2:
                            oVar2.k(eVar2);
                            break;
                        case 3:
                            oVar2.h(eVar2);
                            break;
                        case 4:
                            oVar2.a("connect_error", eVar2.f55245d);
                            break;
                        case 5:
                            oVar2.k(eVar2);
                            break;
                        case 6:
                            oVar2.h(eVar2);
                            break;
                    }
                }
                break;
            case 2:
                if (!this.f51510b.f51511a.f51518b) {
                    this.f51510b.f51511a.a("connect_error", objArr[0]);
                    break;
                }
                break;
            default:
                o oVar3 = this.f51510b.f51511a;
                String str2 = objArr.length > 0 ? (String) objArr[0] : null;
                Logger logger3 = o.f51517i;
                oVar3.i(str2);
                break;
        }
    }
}
