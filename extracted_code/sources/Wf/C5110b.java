package wf;

import R6.p;
import android.content.Context;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import o2.C4479d;
import org.json.JSONObject;
import r0.j;
import rk.C4745q;
import uf.d;
import vf.InterfaceC5062c;

/* renamed from: wf.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5110b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final String f57033a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f57034b;

    /* renamed from: c, reason: collision with root package name */
    public final uf.b f57035c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC5062c f57036d;

    /* renamed from: e, reason: collision with root package name */
    public final p f57037e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f57038f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f57039g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f57040h = new HashMap();

    public C5110b(Context context, InputStream inputStream, HashMap hashMap, ArrayList arrayList) {
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f57034b = context;
        String packageName = context.getPackageName();
        if (inputStream != null) {
            this.f57036d = new C4479d(inputStream, packageName);
            j.b(inputStream);
        } else {
            this.f57036d = new C4745q(context, packageName);
        }
        InterfaceC5062c interfaceC5062c = this.f57036d;
        this.f57037e = new p(interfaceC5062c);
        uf.b i10 = j.i(interfaceC5062c.getString("/region", null), this.f57036d.getString("/agcgw/url", null));
        this.f57035c = i10;
        HashMap e10 = j.e(hashMap);
        this.f57038f = e10;
        this.f57039g = arrayList;
        this.f57033a = String.valueOf(("{packageName='" + packageName + "', routePolicy=" + i10 + ", reader=" + this.f57036d.toString().hashCode() + ", customConfigMap=" + new JSONObject(e10).toString().hashCode() + '}').hashCode());
    }

    @Override // uf.d
    public final String a() {
        return this.f57033a;
    }

    @Override // uf.d
    public final uf.b b() {
        uf.b bVar = this.f57035c;
        return bVar == null ? uf.b.f55494b : bVar;
    }

    @Override // uf.d
    public final Context getContext() {
        return this.f57034b;
    }

    @Override // uf.d
    public final String getString(String str) {
        return getString(str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    @Override // uf.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getString(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return r5
        L3:
            java.lang.String r4 = r0.j.f(r4)
            java.util.HashMap r0 = r3.f57038f
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L12
            return r0
        L12:
            java.util.HashMap r0 = uf.e.f55500a
            boolean r1 = r0.containsKey(r4)
            if (r1 != 0) goto L1b
            goto L32
        L1b:
            java.util.HashMap r1 = r3.f57040h
            boolean r2 = r1.containsKey(r4)
            if (r2 == 0) goto L2a
            java.lang.Object r0 = r1.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            goto L3b
        L2a:
            java.lang.Object r0 = r0.get(r4)
            yf.b r0 = (yf.C5346b) r0
            if (r0 != 0) goto L34
        L32:
            r0 = 0
            goto L3b
        L34:
            java.lang.String r0 = r0.a(r3)
            r1.put(r4, r0)
        L3b:
            if (r0 == 0) goto L3e
            return r0
        L3e:
            vf.c r0 = r3.f57036d
            java.lang.String r4 = r0.getString(r4, r5)
            boolean r0 = R6.p.c(r4)
            if (r0 == 0) goto L50
            R6.p r0 = r3.f57037e
            java.lang.String r4 = r0.n(r4, r5)
        L50:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: wf.C5110b.getString(java.lang.String, java.lang.String):java.lang.String");
    }
}
