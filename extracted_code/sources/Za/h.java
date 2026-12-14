package za;

import Fi.N;
import Hh.H;
import I2.C0484b;
import Na.C0626w;
import Na.D;
import Na.z;
import Rj.J;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.android.installreferrer.api.InstallReferrerClient;
import com.facebook.FacebookRequestError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import nc.C4413s;
import nc.C4415t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y2.C5290c;
import ya.A;
import ya.s;
import ya.v;
import ya.y;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: c, reason: collision with root package name */
    public static ScheduledFuture f59101c;

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0484b f59099a = new C0484b(2);

    /* renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f59100b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: d, reason: collision with root package name */
    public static final Aa.a f59102d = new Aa.a(11);

    public static final void a(l lVar) {
        o r02 = f.r0();
        C0484b c0484b = f59099a;
        synchronized (c0484b) {
            Set<Map.Entry> entrySet = r02.f59129a.entrySet();
            Intrinsics.c(entrySet, "events.entries");
            for (Map.Entry entry : entrySet) {
                p b7 = c0484b.b((C5410b) entry.getKey());
                if (b7 != null) {
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        b7.a((e) it.next());
                    }
                }
            }
        }
        try {
            H b8 = b(lVar, f59099a);
            if (b8 != null) {
                Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", b8.f6531b);
                intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", (m) b8.f6532c);
                C5290c.a(ya.o.a()).c(intent);
            }
        } catch (Exception e10) {
            Log.w("za.h", "Caught unexpected exception while flushing app events: ", e10);
        }
    }

    public static final H b(l lVar, C0484b c0484b) {
        v vVar;
        JSONObject jSONObject;
        int length;
        v vVar2;
        boolean areEqual;
        C0484b appEventCollection = c0484b;
        Intrinsics.d(appEventCollection, "appEventCollection");
        final H h6 = new H(6);
        h6.f6532c = m.f59124a;
        boolean f6 = ya.o.f(ya.o.a());
        ArrayList arrayList = new ArrayList();
        Iterator it = appEventCollection.c().iterator();
        while (true) {
            v vVar3 = null;
            if (!it.hasNext()) {
                if (arrayList.isEmpty()) {
                    return null;
                }
                io.sentry.util.g gVar = D.f10601c;
                io.sentry.util.g.m(A.f58366c, "za.h", "Flushing %d events due to %s.", Integer.valueOf(h6.f6531b), lVar.toString());
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((v) it2.next()).c();
                }
                return h6;
            }
            final C5410b c5410b = (C5410b) it.next();
            final p a2 = appEventCollection.a(c5410b);
            if (a2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            String str = c5410b.f59079a;
            C0626w f10 = z.f(str, false);
            String str2 = v.f58450j;
            final v l10 = C4415t.l(null, String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1)), null, null);
            l10.f58461i = true;
            Bundle bundle = l10.f58456d;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("access_token", c5410b.f59080b);
            synchronized (j.f59114d) {
            }
            tj.c cVar = new tj.c(23);
            if (!ya.o.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false)) {
                InstallReferrerClient build = InstallReferrerClient.newBuilder(ya.o.a()).build();
                try {
                    build.startConnection(new N(build, cVar));
                } catch (Exception unused) {
                }
            }
            String string = ya.o.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString(Constants.INSTALL_REFERRER, null);
            if (string != null) {
                bundle.putString(Constants.INSTALL_REFERRER, string);
            }
            l10.f58456d = bundle;
            boolean z5 = f10 != null ? f10.f10720a : false;
            Context a10 = ya.o.a();
            synchronized (a2) {
                try {
                    int i10 = a2.f59134e;
                    Ea.b bVar = Ea.b.f4155a;
                    Ea.b.a(a2.f59132c);
                    a2.f59133d.addAll(a2.f59132c);
                    a2.f59132c.clear();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it3 = a2.f59133d.iterator();
                    while (it3.hasNext()) {
                        e eVar = (e) it3.next();
                        v vVar4 = vVar3;
                        String str3 = eVar.f59093e;
                        if (str3 == null) {
                            areEqual = true;
                        } else {
                            String jSONObject2 = eVar.f59089a.toString();
                            Intrinsics.c(jSONObject2, "jsonObject.toString()");
                            areEqual = Intrinsics.areEqual(C4413s.a(jSONObject2), str3);
                        }
                        if (areEqual) {
                            if (!z5 && eVar.f59090b) {
                            }
                            jSONArray.put(eVar.f59089a);
                        } else {
                            Intrinsics.j(eVar, "Event with invalid checksum: ");
                            HashSet hashSet = ya.o.f58431a;
                        }
                        vVar3 = vVar4;
                    }
                    vVar = vVar3;
                    if (jSONArray.length() == 0) {
                        length = 0;
                    } else {
                        Unit unit = Unit.INSTANCE;
                        try {
                            HashMap hashMap = Ha.f.f6304a;
                            jSONObject = Ha.f.a(Ha.e.f6302b, a2.f59130a, a2.f59131b, f6, a10);
                            if (a2.f59134e > 0) {
                                jSONObject.put("num_skipped_events", i10);
                            }
                        } catch (JSONException unused2) {
                            jSONObject = new JSONObject();
                        }
                        l10.f58455c = jSONObject;
                        Bundle bundle2 = l10.f58456d;
                        String jSONArray2 = jSONArray.toString();
                        Intrinsics.c(jSONArray2, "events.toString()");
                        bundle2.putString("custom_events", jSONArray2);
                        l10.f58457e = jSONArray2;
                        l10.f58456d = bundle2;
                        length = jSONArray.length();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (length == 0) {
                vVar2 = vVar;
            } else {
                h6.f6531b += length;
                l10.j(new s(l10, a2, h6) { // from class: za.g

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ p f59097b;

                    /* renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ H f59098c;

                    {
                        this.f59097b = a2;
                        this.f59098c = h6;
                    }

                    @Override // ya.s
                    public final void a(y yVar) {
                        m mVar;
                        C5410b c5410b2 = C5410b.this;
                        p pVar = this.f59097b;
                        H h10 = this.f59098c;
                        FacebookRequestError facebookRequestError = yVar.f58472c;
                        m mVar2 = m.f59124a;
                        if (facebookRequestError == null) {
                            mVar = mVar2;
                        } else if (facebookRequestError.f26763b == -1) {
                            mVar = m.f59126c;
                        } else {
                            String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{yVar.toString(), facebookRequestError.toString()}, 2));
                            mVar = m.f59125b;
                        }
                        HashSet hashSet2 = ya.o.f58431a;
                        synchronized (ya.o.f58431a) {
                        }
                        boolean z6 = facebookRequestError != null;
                        synchronized (pVar) {
                            if (z6) {
                                try {
                                    pVar.f59132c.addAll(pVar.f59133d);
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                            pVar.f59133d.clear();
                            pVar.f59134e = 0;
                        }
                        m mVar3 = m.f59126c;
                        if (mVar == mVar3) {
                            ya.o.c().execute(new io.sentry.android.core.internal.util.n(9, c5410b2, pVar));
                        }
                        if (mVar == mVar2 || ((m) h10.f6532c) == mVar3) {
                            return;
                        }
                        h10.f6532c = mVar;
                    }
                });
                vVar2 = l10;
            }
            if (vVar2 != null) {
                arrayList.add(vVar2);
                if (J.f14574a) {
                    Ba.k.c(vVar2);
                }
            }
            appEventCollection = c0484b;
        }
    }
}
