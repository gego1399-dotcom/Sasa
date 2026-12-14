package Qf;

import B9.q;
import Rh.C;
import Y.i;
import io.sentry.protocol.User;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import o2.v;
import org.json.JSONObject;
import vi.C5066c;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements Q1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12908a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12909b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f12908a = i10;
        this.f12909b = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Q1.a
    public final void accept(Object obj) {
        final int optInt;
        long optLong;
        Runnable runnable;
        boolean z5;
        switch (this.f12908a) {
            case 0:
                q qVar = (q) this.f12909b;
                com.bumptech.glide.c.i("JsEngineExecutor: Executor failure: " + ((v) obj) + "; releasing executor");
                qVar.a();
                break;
            case 1:
                final q qVar2 = (q) this.f12909b;
                String str = (String) obj;
                C5066c c5066c = (C5066c) qVar2.f1756e;
                i iVar = (i) qVar2.f1755d;
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString("method");
                    switch (optString.hashCode()) {
                        case -1735228601:
                            if (optString.equals("setInterval")) {
                                optInt = jSONObject.optInt(User.JsonKeys.ID);
                                optLong = jSONObject.optLong("delay");
                                final int i10 = 0;
                                runnable = new Runnable() { // from class: Qf.e
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i10) {
                                            case 0:
                                                qVar2.f(q.a("__fireTimer", Integer.valueOf(optInt)));
                                                break;
                                            default:
                                                qVar2.f(q.a("__fireTimer", Integer.valueOf(optInt)));
                                                break;
                                        }
                                    }
                                };
                                z5 = true;
                                iVar.C0(optInt, optLong, z5, runnable);
                                break;
                            }
                            com.bumptech.glide.c.h("JsEngineExecutor: unsupported method: ".concat(optString));
                            break;
                        case -1582111509:
                            if (optString.equals("cancelTimer")) {
                                iVar.B0(jSONObject.optInt(User.JsonKeys.ID));
                                break;
                            }
                            com.bumptech.glide.c.h("JsEngineExecutor: unsupported method: ".concat(optString));
                            break;
                        case -1407254715:
                            if (optString.equals("attest")) {
                                android.support.v4.media.session.a.h(jSONObject.getJSONObject("data"));
                                break;
                            }
                            com.bumptech.glide.c.h("JsEngineExecutor: unsupported method: ".concat(optString));
                            break;
                        case 1659754143:
                            if (optString.equals("setTimeout")) {
                                optInt = jSONObject.optInt(User.JsonKeys.ID);
                                optLong = jSONObject.optLong("delay");
                                final int i11 = 1;
                                runnable = new Runnable() { // from class: Qf.e
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (i11) {
                                            case 0:
                                                qVar2.f(q.a("__fireTimer", Integer.valueOf(optInt)));
                                                break;
                                            default:
                                                qVar2.f(q.a("__fireTimer", Integer.valueOf(optInt)));
                                                break;
                                        }
                                    }
                                };
                                z5 = false;
                                iVar.C0(optInt, optLong, z5, runnable);
                                break;
                            }
                            com.bumptech.glide.c.h("JsEngineExecutor: unsupported method: ".concat(optString));
                            break;
                        case 1979904199:
                            if (optString.equals("sendUrl")) {
                                int optInt2 = jSONObject.optInt(User.JsonKeys.ID);
                                String optString2 = jSONObject.optString("url");
                                d dVar = new d(qVar2, optInt2, 2);
                                d dVar2 = new d(qVar2, optInt2, 3);
                                c5066c.getClass();
                                La.e eVar = new La.e(c5066c, optString2, dVar, dVar2, 4);
                                if (!((AtomicBoolean) c5066c.f56858d).get()) {
                                    try {
                                        ((ExecutorService) c5066c.f56857c).execute(eVar);
                                        break;
                                    } catch (RejectedExecutionException e10) {
                                        dVar2.accept(e10);
                                        break;
                                    }
                                }
                            }
                            com.bumptech.glide.c.h("JsEngineExecutor: unsupported method: ".concat(optString));
                            break;
                        case 2039140305:
                            if (optString.equals("downloadJS")) {
                                int optInt3 = jSONObject.optInt(User.JsonKeys.ID);
                                String optString3 = jSONObject.optString("url");
                                d dVar3 = new d(qVar2, optInt3, 0);
                                d dVar4 = new d(qVar2, optInt3, 1);
                                c5066c.getClass();
                                La.e eVar2 = new La.e((Object) c5066c, (Object) dVar3, optString3, (Object) dVar4, 3);
                                if (!((AtomicBoolean) c5066c.f56858d).get()) {
                                    try {
                                        ((ExecutorService) c5066c.f56857c).execute(eVar2);
                                        break;
                                    } catch (RejectedExecutionException e11) {
                                        dVar4.accept(e11);
                                        break;
                                    }
                                }
                            }
                            com.bumptech.glide.c.h("JsEngineExecutor: unsupported method: ".concat(optString));
                            break;
                        default:
                            com.bumptech.glide.c.h("JsEngineExecutor: unsupported method: ".concat(optString));
                            break;
                    }
                } catch (Exception e12) {
                    com.bumptech.glide.c.f(4, e12, "JsEngineExecutor: handleMessage error: " + e12.getMessage());
                }
                qVar2.c();
                break;
            case 2:
                ((q) this.f12909b).c();
                break;
            default:
                StringBuilder v10 = C.v("JsEngineExecutor: failed to inject JS resource from: ", (String) this.f12909b, ", error: ");
                v10.append(((Exception) obj).getMessage());
                com.bumptech.glide.c.f(2, null, v10.toString());
                break;
        }
    }
}
