package ya;

import Na.C0626w;
import Na.InterfaceC0620p;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements InterfaceC0620p, Id.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58430a;

    public /* synthetic */ n(int i10) {
        this.f58430a = i10;
    }

    @Override // Na.InterfaceC0620p
    public void e(boolean z5) {
        String str;
        C0626w f6;
        HashSet hashSet;
        int i10 = 0;
        switch (this.f58430a) {
            case 0:
                if (z5) {
                    o.f58442l = true;
                    return;
                }
                return;
            case 1:
                if (z5) {
                    o.m = true;
                    return;
                }
                return;
            case 2:
                if (z5) {
                    try {
                        o.c().execute(new Aa.a(0));
                        return;
                    } catch (Exception unused) {
                        HashSet hashSet2 = o.f58431a;
                        return;
                    }
                }
                return;
            case 3:
                if (z5) {
                    Ka.b.f9120a = true;
                    CopyOnWriteArraySet copyOnWriteArraySet = Ka.b.f9122c;
                    ArrayList arrayList = Ka.b.f9121b;
                    try {
                        Na.z zVar = Na.z.f10739a;
                        C0626w f10 = Na.z.f(o.b(), false);
                        if (f10 != null && (str = f10.f10731l) != null && str.length() != 0) {
                            JSONObject jSONObject = new JSONObject(str);
                            arrayList.clear();
                            copyOnWriteArraySet.clear();
                            Iterator<String> keys = jSONObject.keys();
                            while (keys.hasNext()) {
                                String key = keys.next();
                                JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                                if (jSONObject2 != null) {
                                    JSONObject optJSONObject = jSONObject2.optJSONObject("restrictive_param");
                                    Intrinsics.c(key, "key");
                                    Ka.a aVar = new Ka.a(key, new HashMap());
                                    if (optJSONObject != null) {
                                        aVar.c(P4.y.H(optJSONObject));
                                        arrayList.add(aVar);
                                    }
                                    if (jSONObject2.has("process_event_name")) {
                                        copyOnWriteArraySet.add(aVar.a());
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                return;
            case 4:
                if (z5) {
                    ConcurrentHashMap concurrentHashMap = Ia.e.f7752a;
                    try {
                        o.c().execute(new Aa.a(2));
                        return;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                return;
            case 5:
                if (z5) {
                    Ea.b.f4156b = true;
                    synchronized (Ea.b.f4155a) {
                        try {
                            Na.z zVar2 = Na.z.f10739a;
                            f6 = Na.z.f(o.b(), false);
                        } catch (Exception unused4) {
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        if (f6 == null) {
                            return;
                        }
                        String str2 = f6.f10731l;
                        if (str2 != null && str2.length() > 0) {
                            JSONObject jSONObject3 = new JSONObject(str2);
                            Ea.b.f4157c.clear();
                            Iterator<String> keys2 = jSONObject3.keys();
                            while (keys2.hasNext()) {
                                String key2 = keys2.next();
                                JSONObject jSONObject4 = jSONObject3.getJSONObject(key2);
                                if (jSONObject4 != null) {
                                    if (jSONObject4.optBoolean("is_deprecated_event")) {
                                        HashSet hashSet3 = Ea.b.f4158d;
                                        Intrinsics.c(key2, "key");
                                        hashSet3.add(key2);
                                    } else {
                                        JSONArray optJSONArray = jSONObject4.optJSONArray("deprecated_param");
                                        Intrinsics.c(key2, "key");
                                        Ea.a aVar2 = new Ea.a(key2, new ArrayList());
                                        if (optJSONArray != null) {
                                            aVar2.c(P4.y.F(optJSONArray));
                                        }
                                        Ea.b.f4157c.add(aVar2);
                                    }
                                }
                            }
                        }
                        return;
                    }
                }
                return;
            case 6:
                if (z5) {
                    Fa.i.f5094a.set(true);
                    Fa.i.a();
                    return;
                }
                return;
            case 7:
                if (z5) {
                    Ga.c.f5716a = true;
                    Na.z zVar3 = Na.z.f10739a;
                    C0626w f11 = Na.z.f(o.b(), false);
                    if (f11 == null) {
                        return;
                    }
                    JSONArray jSONArray = f11.m;
                    if (jSONArray == null || jSONArray.length() == 0) {
                        hashSet = null;
                    } else {
                        hashSet = new HashSet();
                        int length = jSONArray.length();
                        if (length > 0) {
                            while (true) {
                                int i11 = i10 + 1;
                                String string = jSONArray.getString(i10);
                                Intrinsics.c(string, "jsonArray.getString(i)");
                                hashSet.add(string);
                                if (i11 < length) {
                                    i10 = i11;
                                }
                            }
                        }
                    }
                    if (hashSet == null) {
                        hashSet = (HashSet) Ga.c.f5717b.getValue();
                    }
                    Ga.c.f5718c = hashSet;
                    return;
                }
                return;
            case 8:
                if (z5) {
                    Na.z zVar4 = Na.z.f10739a;
                    C0626w f12 = Na.z.f(o.b(), false);
                    if (f12 != null) {
                        Ga.a.f5713b = f12.n;
                    }
                    if (Ga.a.f5713b != null) {
                        Ga.a.f5712a = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (z5) {
                    A a2 = A.f58366c;
                    try {
                        v vVar = new v(null, Intrinsics.j("/cloudbridge_settings", o.b()), null, z.f58474a, new Ba.c(i10));
                        io.sentry.util.g gVar = Na.D.f10601c;
                        io.sentry.util.g.m(a2, "Rj.J", " \n\nCreating Graph Request: \n=============\n%s\n\n ", vVar);
                        vVar.d();
                        return;
                    } catch (JSONException e10) {
                        io.sentry.util.g gVar2 = Na.D.f10601c;
                        io.sentry.util.g.m(a2, "Rj.J", " \n\nGraph Request Exception: \n=============\n%s\n\n ", kotlin.jvm.internal.k.X(e10));
                        return;
                    }
                }
                return;
        }
    }

    @Override // Id.e
    public Object g(Id.v vVar) {
        ze.d lambda$getComponents$0;
        lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(vVar);
        return lambda$getComponents$0;
    }
}
