package Wd;

import B9.g;
import B9.q;
import Bd.o;
import C2.G;
import Od.w;
import Rd.A0;
import Va.j;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.recaptcha.internal.I7;
import com.google.firebase.messaging.C2637g;
import dc.C2912h0;
import g0.AbstractC3328c;
import ib.C3734m;
import ib.C3738q;
import ib.EnumC3711A;
import ib.EnumC3718H;
import ib.EnumC3719I;
import ib.EnumC3721K;
import io.sentry.android.core.w0;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import jb.i;
import jb.l;
import kb.C4026a;
import kb.C4027b;
import kb.C4030e;
import kb.InterfaceC4031f;
import mi.C4321x0;
import org.json.JSONObject;
import rb.h;
import sb.InterfaceC4798b;
import tc.C4874j;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f17986a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17987b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f17988c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f17989d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f17990e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f17991f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f17992g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f17993h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f17994i;

    public d(Context context, f fVar, x5.f fVar2, C3.c cVar, a aVar, w wVar, Ih.d dVar) {
        AtomicReference atomicReference = new AtomicReference();
        this.f17993h = atomicReference;
        this.f17994i = new AtomicReference(new C4874j());
        this.f17986a = context;
        this.f17987b = fVar;
        this.f17989d = fVar2;
        this.f17988c = cVar;
        this.f17990e = aVar;
        this.f17991f = wVar;
        this.f17992g = dVar;
        atomicReference.set(W4.f.e(fVar2));
    }

    public c a(int i10) {
        c cVar = null;
        try {
            if (!AbstractC3328c.c(2, i10)) {
                JSONObject a2 = ((a) this.f17990e).a();
                if (a2 != null) {
                    c o3 = ((C3.c) this.f17988c).o(a2);
                    a2.toString();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    ((x5.f) this.f17989d).getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!AbstractC3328c.c(3, i10) && o3.f17982c < currentTimeMillis) {
                        Log.isLoggable("FirebaseCrashlytics", 2);
                        return null;
                    }
                    try {
                        Log.isLoggable("FirebaseCrashlytics", 2);
                        return o3;
                    } catch (Exception e10) {
                        e = e10;
                        cVar = o3;
                        Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                        return cVar;
                    }
                }
                Log.isLoggable("FirebaseCrashlytics", 3);
            }
            return null;
        } catch (Exception e11) {
            e = e11;
        }
    }

    public c b() {
        return (c) ((AtomicReference) this.f17993h).get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(i iVar, int i10) {
        int i11;
        byte[] bArr;
        long j10;
        sb.c cVar;
        InterfaceC4031f interfaceC4031f;
        C4027b a2;
        Iterator it;
        String str;
        sb.c cVar2;
        InterfaceC4031f interfaceC4031f2;
        g gVar;
        C4026a c4026a;
        final d dVar = this;
        final i iVar2 = iVar;
        byte[] bArr2 = iVar2.f49998b;
        sb.c cVar3 = (sb.c) dVar.f17991f;
        InterfaceC4031f a10 = ((C4030e) dVar.f17987b).a(iVar2.f49997a);
        C4027b.e(0L);
        sb.c cVar4 = cVar3;
        InterfaceC4031f interfaceC4031f3 = a10;
        long j11 = 0;
        while (true) {
            final int i12 = 0;
            h hVar = (h) cVar4;
            if (!((Boolean) hVar.f(new InterfaceC4798b(dVar) { // from class: qb.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Wd.d f54372b;

                {
                    this.f54372b = dVar;
                }

                @Override // sb.InterfaceC4798b
                public final Object A() {
                    Boolean bool;
                    switch (i12) {
                        case 0:
                            i iVar3 = iVar2;
                            h hVar2 = (h) ((rb.d) this.f54372b.f17988c);
                            SQLiteDatabase a11 = hVar2.a();
                            a11.beginTransaction();
                            try {
                                Long b7 = h.b(a11, iVar3);
                                if (b7 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = hVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b7.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th2) {
                                        rawQuery.close();
                                        throw th2;
                                    }
                                }
                                a11.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a11.endTransaction();
                            }
                        default:
                            h hVar3 = (h) ((rb.d) this.f54372b.f17988c);
                            hVar3.getClass();
                            return (Iterable) hVar3.c(new w0(10, hVar3, iVar2));
                    }
                }
            })).booleanValue()) {
                hVar.f(new qb.f(j11, dVar, iVar2));
                return;
            }
            final int i13 = 1;
            Iterable iterable = (Iterable) hVar.f(new InterfaceC4798b(dVar) { // from class: qb.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Wd.d f54372b;

                {
                    this.f54372b = dVar;
                }

                @Override // sb.InterfaceC4798b
                public final Object A() {
                    Boolean bool;
                    switch (i13) {
                        case 0:
                            i iVar3 = iVar2;
                            h hVar2 = (h) ((rb.d) this.f54372b.f17988c);
                            SQLiteDatabase a11 = hVar2.a();
                            a11.beginTransaction();
                            try {
                                Long b7 = h.b(a11, iVar3);
                                if (b7 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = hVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b7.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th2) {
                                        rawQuery.close();
                                        throw th2;
                                    }
                                }
                                a11.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a11.endTransaction();
                            }
                        default:
                            h hVar3 = (h) ((rb.d) this.f54372b.f17988c);
                            hVar3.getClass();
                            return (Iterable) hVar3.c(new w0(10, hVar3, iVar2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (interfaceC4031f3 == null) {
                A0.p("Uploader", "Unknown backend for %s, deleting event batch for it...", iVar2);
                a2 = C4027b.a();
                bArr = bArr2;
                j10 = j11;
                cVar = cVar4;
                interfaceC4031f = interfaceC4031f3;
                i11 = 1;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((rb.b) it2.next()).f54592c);
                }
                int i14 = 5;
                String str2 = "proto";
                if (bArr2 != null) {
                    rb.c cVar5 = (rb.c) dVar.f17994i;
                    Objects.requireNonNull(cVar5);
                    i11 = 1;
                    mb.a aVar = (mb.a) hVar.f(new C4321x0(i14, cVar5));
                    G g8 = new G();
                    g8.f2271f = new HashMap();
                    g8.f2269d = Long.valueOf(((tb.a) dVar.f17992g).a());
                    g8.f2270e = Long.valueOf(((tb.a) dVar.f17993h).a());
                    g8.f2266a = "GDT_CLIENT_METRICS";
                    g8.f2268c = new l(new gb.c("proto"), aVar.a());
                    arrayList.add(((hb.b) interfaceC4031f3).a(g8.b()));
                } else {
                    i11 = 1;
                }
                I7 a11 = C4026a.a();
                a11.I(arrayList);
                a11.J(bArr2);
                C4026a q5 = a11.q();
                hb.b bVar = (hb.b) interfaceC4031f3;
                HashMap hashMap = new HashMap();
                for (jb.h hVar2 : q5.b()) {
                    String str3 = hVar2.f49987a;
                    if (hashMap.containsKey(str3)) {
                        c4026a = q5;
                        ((List) hashMap.get(str3)).add(hVar2);
                    } else {
                        c4026a = q5;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(hVar2);
                        hashMap.put(str3, arrayList2);
                    }
                    q5 = c4026a;
                }
                C4026a c4026a2 = q5;
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    jb.h hVar3 = (jb.h) ((List) entry.getValue()).get(0);
                    q qVar = new q();
                    EnumC3721K enumC3721K = EnumC3721K.f47024a;
                    qVar.j();
                    byte[] bArr3 = bArr2;
                    qVar.k(bVar.f46209f.a());
                    qVar.l(bVar.f46208e.a());
                    I7 i72 = new I7((short) 0);
                    i72.G();
                    long j12 = j11;
                    Dl.c cVar6 = new Dl.c(2);
                    cVar6.n(Integer.valueOf(hVar3.b("sdk-version")));
                    cVar6.k(hVar3.a("model"));
                    cVar6.g(hVar3.a("hardware"));
                    cVar6.e(hVar3.a("device"));
                    cVar6.m(hVar3.a("product"));
                    cVar6.l(hVar3.a("os-uild"));
                    cVar6.i(hVar3.a("manufacturer"));
                    cVar6.f(hVar3.a("fingerprint"));
                    cVar6.d(hVar3.a("country"));
                    cVar6.h(hVar3.a("locale"));
                    cVar6.j(hVar3.a("mcc_mnc"));
                    cVar6.c(hVar3.a("application_build"));
                    i72.E(cVar6.b());
                    qVar.h(i72.m());
                    try {
                        qVar.m(Integer.parseInt((String) entry.getKey()));
                    } catch (NumberFormatException unused) {
                        qVar.n((String) entry.getKey());
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = ((List) entry.getValue()).iterator();
                    while (it3.hasNext()) {
                        jb.h hVar4 = (jb.h) it3.next();
                        l lVar = hVar4.f49989c;
                        gb.c cVar7 = lVar.f50006a;
                        byte[] bArr4 = lVar.f50007b;
                        if (cVar7.equals(new gb.c(str2))) {
                            gVar = new g();
                            gVar.n(bArr4);
                            it = it3;
                        } else {
                            it = it3;
                            if (cVar7.equals(new gb.c("json"))) {
                                String str4 = new String(bArr4, Charset.forName(Constants.ENCODING));
                                gVar = new g();
                                gVar.o(str4);
                            } else {
                                str = str2;
                                cVar2 = cVar4;
                                interfaceC4031f2 = interfaceC4031f3;
                                String concat = "TRuntime.".concat("CctTransportBackend");
                                if (Log.isLoggable(concat, 5)) {
                                    Log.w(concat, "Received event of unsupported encoding " + cVar7 + ". Skipping...");
                                }
                                str2 = str;
                                it3 = it;
                                cVar4 = cVar2;
                                interfaceC4031f3 = interfaceC4031f2;
                            }
                        }
                        byte[] bArr5 = hVar4.f49996j;
                        str = str2;
                        sb.c cVar8 = cVar4;
                        gVar.j(hVar4.f49990d);
                        gVar.k(hVar4.f49991e);
                        String str5 = (String) hVar4.f49992f.get("tz-offset");
                        gVar.p(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        cVar2 = cVar8;
                        C2912h0 c2912h0 = new C2912h0(11, false);
                        c2912h0.w(EnumC3719I.a(hVar4.b("net-type")));
                        c2912h0.v((EnumC3718H) EnumC3718H.f47018a.get(hVar4.b("mobile-subtype")));
                        gVar.m(c2912h0.s());
                        Integer num = hVar4.f49988b;
                        if (num != null) {
                            gVar.i(num);
                        }
                        Integer num2 = hVar4.f49993g;
                        if (num2 != null) {
                            interfaceC4031f2 = interfaceC4031f3;
                            C2912h0 c2912h02 = new C2912h0(10, false);
                            C2111q c2111q = new C2111q(28);
                            C3738q c3738q = new C3738q();
                            c3738q.b(num2);
                            c2111q.v(c3738q.a());
                            c2912h02.y(c2111q.e());
                            EnumC3711A enumC3711A = EnumC3711A.f47016a;
                            c2912h02.z();
                            gVar.h(c2912h02.r());
                        } else {
                            interfaceC4031f2 = interfaceC4031f3;
                        }
                        byte[] bArr6 = hVar4.f49995i;
                        if (bArr6 != null || bArr5 != null) {
                            I7 i73 = new I7((short) 0);
                            if (bArr6 != null) {
                                i73.F(bArr6);
                            }
                            if (bArr5 != null) {
                                i73.H(bArr5);
                            }
                            gVar.l(i73.n());
                        }
                        arrayList4.add(gVar.a());
                        str2 = str;
                        it3 = it;
                        cVar4 = cVar2;
                        interfaceC4031f3 = interfaceC4031f2;
                    }
                    qVar.i(arrayList4);
                    arrayList3.add(qVar.g());
                    bArr2 = bArr3;
                    j11 = j12;
                    interfaceC4031f3 = interfaceC4031f3;
                }
                bArr = bArr2;
                j10 = j11;
                cVar = cVar4;
                interfaceC4031f = interfaceC4031f3;
                C3734m c3734m = new C3734m(arrayList3);
                URL url = bVar.f46207d;
                if (c4026a2.c() != null) {
                    try {
                        hb.a a12 = hb.a.a(c4026a2.c());
                        String str6 = a12.f46203b;
                        r3 = str6 != null ? str6 : null;
                        String str7 = a12.f46202a;
                        if (str7 != null) {
                            url = hb.b.b(str7);
                        }
                    } catch (IllegalArgumentException unused2) {
                        a2 = C4027b.a();
                    }
                }
                try {
                    S2.f A9 = Qb.a.A(new C2637g(url, c3734m, r3, 6), new j(21, bVar), new Sd.a(29));
                    int i15 = A9.f14934a;
                    if (i15 == 200) {
                        a2 = C4027b.e(A9.f14935b);
                    } else {
                        if (i15 < 500 && i15 != 404) {
                            a2 = i15 == 400 ? C4027b.d() : C4027b.a();
                        }
                        a2 = C4027b.f();
                    }
                } catch (IOException e10) {
                    A0.s("CctTransportBackend", "Could not make request to the backend", e10);
                    a2 = C4027b.f();
                }
            }
            if (a2.c() == 2) {
                hVar.f(new Jd.b(this, iterable, iVar, j10));
                ((o) this.f17989d).R(iVar, i10 + 1, i11);
                return;
            }
            dVar = this;
            iVar2 = iVar;
            int i16 = i11;
            long j13 = j10;
            int i17 = 7;
            hVar.f(new w0(i17, dVar, iterable));
            if (a2.c() == i16) {
                j11 = Math.max(j13, a2.b());
                if (bArr != null) {
                    hVar.f(new C4321x0(i17, dVar));
                }
            } else {
                if (a2.c() == 4) {
                    HashMap hashMap2 = new HashMap();
                    Iterator it4 = iterable.iterator();
                    while (it4.hasNext()) {
                        String str8 = ((rb.b) it4.next()).f54592c.f49987a;
                        if (hashMap2.containsKey(str8)) {
                            hashMap2.put(str8, Integer.valueOf(((Integer) hashMap2.get(str8)).intValue() + 1));
                        } else {
                            hashMap2.put(str8, 1);
                        }
                    }
                    hVar.f(new w0(8, dVar, hashMap2));
                }
                j11 = j13;
            }
            bArr2 = bArr;
            cVar4 = cVar;
            interfaceC4031f3 = interfaceC4031f;
        }
    }

    public d(Context context, C4030e c4030e, rb.d dVar, o oVar, Executor executor, sb.c cVar, tb.a aVar, tb.a aVar2, rb.c cVar2) {
        this.f17986a = context;
        this.f17987b = c4030e;
        this.f17988c = dVar;
        this.f17989d = oVar;
        this.f17990e = executor;
        this.f17991f = cVar;
        this.f17992g = aVar;
        this.f17993h = aVar2;
        this.f17994i = cVar2;
    }
}
