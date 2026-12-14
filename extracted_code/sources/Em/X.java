package Em;

import Ad.f0;
import Ad.r0;
import He.C0435p;
import K2.C0537b;
import Rd.A0;
import Rj.InterfaceC0848d;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.i0;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import b2.C1428A;
import b2.C1432E;
import c3.n0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.C2117a2;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.firebase.FirebaseApp;
import dl.C3059o0;
import dl.InterfaceC3061p0;
import eh.C3215c;
import eh.C3216d;
import eh.InterfaceC3213a;
import i2.C3654a;
import i2.C3655b;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nc.AbstractC4427z;
import nc.C4390i0;
import nc.C4413s;
import nl.AbstractC4453d;
import od.AbstractC4497b;
import od.C4505j;
import od.C4506k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t2.AbstractC4845c;
import t2.C4847e;
import vd.C5053a;
import vd.C5054b;
import wd.C5100a;
import wd.C5102c;
import wj.InterfaceC5121a;
import yd.C5340a;

/* loaded from: classes.dex */
public final class X implements Je.b, bh.k, oh.d, lb.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4417a;

    /* renamed from: b, reason: collision with root package name */
    public Object f4418b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4419c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4420d;

    /* renamed from: e, reason: collision with root package name */
    public Object f4421e;

    public /* synthetic */ X(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f4417a = i10;
        this.f4418b = obj;
        this.f4419c = obj2;
        this.f4420d = obj3;
        this.f4421e = obj4;
    }

    public void a(AbstractC0309n abstractC0309n) {
        ArrayList arrayList = (ArrayList) this.f4420d;
        Objects.requireNonNull(abstractC0309n, "factory == null");
        arrayList.add(abstractC0309n);
    }

    @Override // oh.d
    public void b(Object obj, String str) {
        this.f4419c = "sqlite_error";
        this.f4420d = str;
        this.f4421e = obj;
    }

    public void c(Object obj, f0 f0Var, boolean z5) {
        AbstractC4497b eVar;
        byte[] array;
        if (((ConcurrentHashMap) this.f4419c) == null) {
            throw new IllegalStateException("addPrimitive cannot be called after build");
        }
        if (f0Var.t() != Ad.Z.ENABLED) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f4419c;
        Integer valueOf = Integer.valueOf(f0Var.r());
        r0 s6 = f0Var.s();
        r0 r0Var = r0.RAW;
        if (s6 == r0Var) {
            valueOf = null;
        }
        vd.h hVar = vd.h.f56802b;
        String r5 = f0Var.q().r();
        AbstractC2615j s10 = f0Var.q().s();
        Ad.X q5 = f0Var.q().q();
        r0 s11 = f0Var.s();
        if (s11 == r0Var) {
            if (valueOf != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (valueOf == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        vd.l lVar = new vd.l();
        lVar.f56806a = r5;
        lVar.f56807b = vd.m.c(r5);
        lVar.f56808c = s10;
        lVar.f56809d = q5;
        lVar.f56810e = s11;
        lVar.f56811f = valueOf;
        hVar.getClass();
        try {
            try {
                eVar = hVar.a(lVar);
            } catch (GeneralSecurityException unused) {
                eVar = new vd.e(lVar);
            }
            AbstractC4497b abstractC4497b = eVar;
            int ordinal = f0Var.s().ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        array = AbstractC4497b.f53454a;
                    } else if (ordinal != 4) {
                        throw new GeneralSecurityException("unknown output prefix type");
                    }
                }
                array = ByteBuffer.allocate(5).put((byte) 0).putInt(f0Var.r()).array();
            } else {
                array = ByteBuffer.allocate(5).put((byte) 1).putInt(f0Var.r()).array();
            }
            C4505j c4505j = new C4505j(obj, array, f0Var.t(), f0Var.s(), f0Var.r(), abstractC4497b);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c4505j);
            byte[] bArr = c4505j.f53465b;
            C4506k c4506k = new C4506k(bArr != null ? Arrays.copyOf(bArr, bArr.length) : null);
            List list = (List) concurrentHashMap.put(c4506k, Collections.unmodifiableList(arrayList));
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(list);
                arrayList2.add(c4505j);
                concurrentHashMap.put(c4506k, Collections.unmodifiableList(arrayList2));
            }
            if (z5) {
                if (((C4505j) this.f4420d) != null) {
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
                this.f4420d = c4505j;
            }
        } catch (GeneralSecurityException e10) {
            throw new vd.q(e10);
        }
    }

    public void d(Gl.t tVar) {
        Objects.requireNonNull(tVar, "baseUrl == null");
        if ("".equals(tVar.f5986f.get(r0.size() - 1))) {
            this.f4419c = tVar;
        } else {
            throw new IllegalArgumentException("baseUrl must end in /: " + tVar);
        }
    }

    public void e(String str) {
        Objects.requireNonNull(str, "baseUrl == null");
        Gl.s sVar = new Gl.s();
        sVar.c(null, str);
        d(sVar.a());
    }

    public Y f() {
        ArrayList arrayList = (ArrayList) this.f4420d;
        if (((Gl.t) this.f4419c) == null) {
            throw new IllegalStateException("Base URL required.");
        }
        Gl.A a2 = (Gl.A) this.f4418b;
        if (a2 == null) {
            a2 = new Gl.A();
        }
        Gl.A a10 = a2;
        ExecutorC0296a executorC0296a = N.f4358a;
        C0298c c0298c = N.f4360c;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.f4421e);
        List a11 = c0298c.a(executorC0296a);
        arrayList2.addAll(a11);
        List b7 = c0298c.b();
        ArrayList arrayList3 = new ArrayList(arrayList.size() + 1 + b7.size());
        arrayList3.add(new C0299d(0));
        arrayList3.addAll(arrayList);
        arrayList3.addAll(b7);
        Gl.t tVar = (Gl.t) this.f4419c;
        List unmodifiableList = Collections.unmodifiableList(arrayList3);
        List unmodifiableList2 = Collections.unmodifiableList(arrayList2);
        a11.size();
        return new Y(a10, tVar, unmodifiableList, unmodifiableList2, executorC0296a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(Cj.c r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f4421e
            b2.E r0 = (b2.C1432E) r0
            boolean r1 = r7 instanceof b2.C1446i
            if (r1 == 0) goto L17
            r1 = r7
            b2.i r1 = (b2.C1446i) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.m = r2
            goto L1c
        L17:
            b2.i r1 = new b2.i
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.f22746k
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.m
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L40
            if (r3 == r5) goto L3a
            if (r3 != r4) goto L32
            Em.X r0 = r1.f22745j
            kotlin.ResultKt.a(r7)
            goto L69
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3a:
            Em.X r0 = r1.f22745j
            kotlin.ResultKt.a(r7)
            goto L79
        L40:
            kotlin.ResultKt.a(r7)
            java.lang.Object r7 = r6.f4420d
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L6c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L53
            goto L6c
        L53:
            b2.Q r7 = r0.g()
            b2.l r3 = new b2.l
            r5 = 0
            r3.<init>(r0, r6, r5)
            r1.f22745j = r6
            r1.m = r4
            java.lang.Object r7 = r7.a(r3, r1)
            if (r7 != r2) goto L68
            goto L77
        L68:
            r0 = r6
        L69:
            b2.d r7 = (b2.C1441d) r7
            goto L7b
        L6c:
            r1.f22745j = r6
            r1.m = r5
            r7 = 0
            java.lang.Object r7 = b2.C1432E.f(r0, r7, r1)
            if (r7 != r2) goto L78
        L77:
            return r2
        L78:
            r0 = r6
        L79:
            b2.d r7 = (b2.C1441d) r7
        L7b:
            java.lang.Object r0 = r0.f4421e
            b2.E r0 = (b2.C1432E) r0
            androidx.room.u r0 = r0.f22650h
            r0.d(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Em.X.g(Cj.c):java.lang.Object");
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f4417a) {
            case 1:
                return new C0435p((FirebaseApp) ((Je.c) this.f4418b).f8487b, (Ke.l) ((Je.d) this.f4419c).get(), (Aj.k) ((Je.d) this.f4420d).get(), (He.Z) ((Je.d) this.f4421e).get());
            default:
                return new X((Executor) ((InterfaceC5121a) this.f4418b).get(), (rb.d) ((InterfaceC5121a) this.f4419c).get(), (Bd.o) ((Bd.o) this.f4420d).get(), (sb.c) ((InterfaceC5121a) this.f4421e).get(), 13);
        }
    }

    public androidx.lifecycle.f0 h(InterfaceC0848d modelClass, String key) {
        androidx.lifecycle.f0 viewModel;
        androidx.lifecycle.f0 create;
        Intrinsics.d(modelClass, "modelClass");
        Intrinsics.d(key, "key");
        synchronized (((C4413s) this.f4421e)) {
            try {
                m0 m0Var = (m0) this.f4418b;
                m0Var.getClass();
                viewModel = (androidx.lifecycle.f0) m0Var.f21738a.get(key);
                if (modelClass.t(viewModel)) {
                    Object obj = (i0) this.f4419c;
                    if (obj instanceof k0) {
                        Intrinsics.checkNotNull(viewModel);
                        ((k0) obj).a(viewModel);
                    }
                    Intrinsics.b(viewModel, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    C4847e c4847e = new C4847e((AbstractC4845c) this.f4420d);
                    c4847e.f55089a.put(l0.f21733b, key);
                    i0 factory = (i0) this.f4419c;
                    Intrinsics.d(factory, "factory");
                    try {
                        try {
                            create = factory.create(modelClass, c4847e);
                        } catch (AbstractMethodError unused) {
                            create = factory.create(A2.k.A(modelClass), c4847e);
                        }
                    } catch (AbstractMethodError unused2) {
                        create = factory.create(A2.k.A(modelClass));
                    }
                    viewModel = create;
                    m0 m0Var2 = (m0) this.f4418b;
                    m0Var2.getClass();
                    Intrinsics.d(viewModel, "viewModel");
                    androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) m0Var2.f21738a.put(key, viewModel);
                    if (f0Var != null) {
                        f0Var.clear$lifecycle_viewmodel_release();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return viewModel;
    }

    public File i(Context context) {
        ((io.sentry.hints.j) this.f4419c).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    public void j(String str, Object... objArr) {
        String format = String.format(Locale.US, str, objArr);
        if (((D3.d) this.f4421e) != null) {
            FlutterJNI.lambda$loadLibrary$0(format);
        }
    }

    public void k(C5053a c5053a) {
        c5053a.getClass();
        vd.n nVar = new vd.n(vd.l.class, c5053a.f56792a);
        HashMap hashMap = (HashMap) this.f4419c;
        if (!hashMap.containsKey(nVar)) {
            hashMap.put(nVar, c5053a);
            return;
        }
        C5053a c5053a2 = (C5053a) hashMap.get(nVar);
        if (c5053a2.equals(c5053a) && c5053a.equals(c5053a2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + nVar);
    }

    public void l(C5054b c5054b) {
        c5054b.getClass();
        vd.o oVar = new vd.o(C5100a.class, vd.l.class);
        HashMap hashMap = (HashMap) this.f4418b;
        if (!hashMap.containsKey(oVar)) {
            hashMap.put(oVar, c5054b);
            return;
        }
        C5054b c5054b2 = (C5054b) hashMap.get(oVar);
        if (c5054b2.equals(c5054b) && c5054b.equals(c5054b2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + oVar);
    }

    public void m(vd.i iVar) {
        iVar.getClass();
        vd.n nVar = new vd.n(vd.m.class, iVar.f56804a);
        HashMap hashMap = (HashMap) this.f4421e;
        if (!hashMap.containsKey(nVar)) {
            hashMap.put(nVar, iVar);
            return;
        }
        vd.i iVar2 = (vd.i) hashMap.get(nVar);
        if (iVar2.equals(iVar) && iVar.equals(iVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + nVar);
    }

    public void n(vd.j jVar) {
        jVar.getClass();
        vd.o oVar = new vd.o(C5102c.class, vd.m.class);
        HashMap hashMap = (HashMap) this.f4420d;
        if (!hashMap.containsKey(oVar)) {
            hashMap.put(oVar, jVar);
            return;
        }
        vd.j jVar2 = (vd.j) hashMap.get(oVar);
        if (jVar2.equals(jVar) && jVar.equals(jVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:25:0x0066, B:27:0x0070, B:30:0x007a), top: B:24:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a A[Catch: all -> 0x0076, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:25:0x0066, B:27:0x0070, B:30:0x007a), top: B:24:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v5, types: [nl.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object o(Cj.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof b2.c0
            if (r0 == 0) goto L13
            r0 = r7
            b2.c0 r0 = (b2.c0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            b2.c0 r0 = new b2.c0
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f22723l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            nl.a r1 = r0.f22722k
            Em.X r0 = r0.f22721j
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L31
            goto L89
        L31:
            r7 = move-exception
            goto L96
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3b:
            nl.a r2 = r0.f22722k
            Em.X r4 = r0.f22721j
            kotlin.ResultKt.a(r7)
            r7 = r2
            goto L66
        L44:
            kotlin.ResultKt.a(r7)
            java.lang.Object r7 = r6.f4419c
            dl.t r7 = (dl.C3067t) r7
            boolean r7 = r7.S()
            if (r7 == 0) goto L54
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L54:
            java.lang.Object r7 = r6.f4418b
            nl.c r7 = (nl.C4452c) r7
            r0.f22721j = r6
            r0.f22722k = r7
            r0.n = r4
            java.lang.Object r2 = r7.a(r0)
            if (r2 != r1) goto L65
            goto L86
        L65:
            r4 = r6
        L66:
            java.lang.Object r2 = r4.f4419c     // Catch: java.lang.Throwable -> L76
            dl.t r2 = (dl.C3067t) r2     // Catch: java.lang.Throwable -> L76
            boolean r2 = r2.S()     // Catch: java.lang.Throwable -> L76
            if (r2 == 0) goto L7a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L76
            r7.c(r5)
            return r0
        L76:
            r0 = move-exception
            r1 = r7
            r7 = r0
            goto L96
        L7a:
            r0.f22721j = r4     // Catch: java.lang.Throwable -> L76
            r0.f22722k = r7     // Catch: java.lang.Throwable -> L76
            r0.n = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r0 = r4.g(r0)     // Catch: java.lang.Throwable -> L76
            if (r0 != r1) goto L87
        L86:
            return r1
        L87:
            r1 = r7
            r0 = r4
        L89:
            java.lang.Object r7 = r0.f4419c     // Catch: java.lang.Throwable -> L31
            dl.t r7 = (dl.C3067t) r7     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L31
            r7.U(r0)     // Catch: java.lang.Throwable -> L31
            r1.c(r5)
            return r0
        L96:
            r1.c(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Em.X.o(Cj.c):java.lang.Object");
    }

    public void p(Object obj, Sh.c cVar) {
        ((Sh.f) this.f4418b).f((String) this.f4419c, ((Sh.n) this.f4420d).encodeMessage(obj), cVar == null ? null : new Sh.a(this, cVar));
    }

    public void q(Sh.b bVar) {
        String str = (String) this.f4419c;
        Sh.f fVar = (Sh.f) this.f4418b;
        io.sentry.hints.j jVar = (io.sentry.hints.j) this.f4421e;
        if (jVar != null) {
            fVar.c(str, bVar != null ? new Rh.J(2, this, bVar) : null, jVar);
        } else {
            fVar.a(str, bVar != null ? new Rh.J(2, this, bVar) : null);
        }
    }

    public void r(long j10) {
        if (j10 <= 0) {
            return;
        }
        InterfaceC3213a interfaceC3213a = (InterfaceC3213a) this.f4421e;
        if (interfaceC3213a != null) {
            interfaceC3213a.stop();
        }
        this.f4421e = null;
        Context context = (Context) this.f4418b;
        eh.h hVar = new eh.h(0, this);
        Intrinsics.d(context, "context");
        InterfaceC3213a c3216d = Build.VERSION.SDK_INT >= 30 ? new C3216d(new He.r(context, 3), new C3215c(context), hVar) : new eh.f(j10, new He.r(context, 4), hVar);
        this.f4421e = c3216d;
        c3216d.start();
    }

    public Bundle s() {
        JSONObject jSONObject;
        String string;
        String string2;
        int hashCode;
        nc.Z z5 = (nc.Z) this.f4421e;
        if (((Bundle) this.f4420d) == null) {
            String str = (String) this.f4418b;
            SharedPreferences F5 = z5.F();
            C4390i0 c4390i0 = (C4390i0) z5.f50144b;
            String string3 = F5.getString(str, null);
            if (string3 != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string3);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        try {
                            jSONObject = jSONArray.getJSONObject(i10);
                            string = jSONObject.getString("n");
                            string2 = jSONObject.getString("t");
                            hashCode = string2.hashCode();
                        } catch (NumberFormatException | JSONException unused) {
                            nc.S s6 = c4390i0.f52673g;
                            C4390i0.m(s6);
                            s6.f52428g.b("Error reading value from SharedPreferences. Value dropped");
                        }
                        if (hashCode != 100) {
                            if (hashCode != 108) {
                                if (hashCode != 115) {
                                    if (hashCode != 3352) {
                                        if (hashCode == 3445 && string2.equals("la")) {
                                            C2117a2.a();
                                            if (c4390i0.f52671e.M(null, AbstractC4427z.f52924P0)) {
                                                JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                                int length = jSONArray2.length();
                                                long[] jArr = new long[length];
                                                for (int i11 = 0; i11 < length; i11++) {
                                                    jArr[i11] = jSONArray2.optLong(i11);
                                                }
                                                bundle.putLongArray(string, jArr);
                                            }
                                        }
                                    } else if (string2.equals("ia")) {
                                        C2117a2.a();
                                        if (c4390i0.f52671e.M(null, AbstractC4427z.f52924P0)) {
                                            JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                            int length2 = jSONArray3.length();
                                            int[] iArr = new int[length2];
                                            for (int i12 = 0; i12 < length2; i12++) {
                                                iArr[i12] = jSONArray3.optInt(i12);
                                            }
                                            bundle.putIntArray(string, iArr);
                                        }
                                    }
                                } else if (string2.equals("s")) {
                                    bundle.putString(string, jSONObject.getString("v"));
                                }
                            } else if (string2.equals("l")) {
                                bundle.putLong(string, Long.parseLong(jSONObject.getString("v")));
                            }
                        } else if (string2.equals("d")) {
                            bundle.putDouble(string, Double.parseDouble(jSONObject.getString("v")));
                        }
                        nc.S s10 = c4390i0.f52673g;
                        C4390i0.m(s10);
                        s10.f52428g.c(string2, "Unrecognized persisted bundle type. Type");
                    }
                    this.f4420d = bundle;
                } catch (JSONException unused2) {
                    nc.S s11 = c4390i0.f52673g;
                    C4390i0.m(s11);
                    s11.f52428g.b("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.f4420d) == null) {
                this.f4420d = (Bundle) this.f4419c;
            }
        }
        return new Bundle((Bundle) Preconditions.checkNotNull((Bundle) this.f4420d));
    }

    @Override // oh.d
    public void success(Object obj) {
        this.f4418b = obj;
    }

    public void t(Bundle bundle) {
        String str = (String) this.f4418b;
        nc.Z z5 = (nc.Z) this.f4421e;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        SharedPreferences F5 = z5.F();
        C4390i0 c4390i0 = (C4390i0) z5.f50144b;
        SharedPreferences.Editor edit = F5.edit();
        if (bundle2.size() == 0) {
            edit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle2.keySet()) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        C2117a2.a();
                        if (!c4390i0.f52671e.M(null, AbstractC4427z.f52924P0)) {
                            jSONObject.put("v", obj.toString());
                            if (obj instanceof String) {
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", "l");
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                            } else {
                                nc.S s6 = c4390i0.f52673g;
                                C4390i0.m(s6);
                                s6.f52428g.c(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                        } else if (obj instanceof String) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "l");
                        } else if (obj instanceof int[]) {
                            jSONObject.put("v", Arrays.toString((int[]) obj));
                            jSONObject.put("t", "ia");
                        } else if (obj instanceof long[]) {
                            jSONObject.put("v", Arrays.toString((long[]) obj));
                            jSONObject.put("t", "la");
                        } else if (obj instanceof Double) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "d");
                        } else {
                            nc.S s10 = c4390i0.f52673g;
                            C4390i0.m(s10);
                            s10.f52428g.c(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e10) {
                        nc.S s11 = c4390i0.f52673g;
                        C4390i0.m(s11);
                        s11.f52428g.c(e10, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            edit.putString(str, jSONArray.toString());
        }
        edit.apply();
        this.f4420d = bundle2;
    }

    public X(nc.Z z5, String str) {
        this.f4417a = 10;
        this.f4421e = z5;
        Preconditions.checkNotEmpty(str);
        this.f4418b = str;
        this.f4419c = new Bundle();
    }

    public X(Context context, bh.m mVar) {
        this.f4417a = 8;
        Intrinsics.d(context, "context");
        this.f4418b = context;
        this.f4419c = mVar;
        this.f4420d = new Handler(Looper.getMainLooper());
    }

    public X(dl.G g8, C1428A c1428a, Function2 onUndeliveredElement, G4.b bVar) {
        this.f4417a = 6;
        Intrinsics.d(onUndeliveredElement, "onUndeliveredElement");
        this.f4418b = g8;
        this.f4419c = bVar;
        this.f4420d = A0.a(Integer.MAX_VALUE, null, null, 6);
        this.f4421e = new Zg.a(1);
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) g8.getCoroutineContext().get(C3059o0.f43021a);
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.l(new b2.f0(c1428a, this, onUndeliveredElement));
        }
    }

    public X(m0 store, i0 factory, AbstractC4845c defaultExtras) {
        this.f4417a = 15;
        Intrinsics.d(store, "store");
        Intrinsics.d(factory, "factory");
        Intrinsics.d(defaultExtras, "defaultExtras");
        this.f4418b = store;
        this.f4419c = factory;
        this.f4420d = defaultExtras;
        this.f4421e = new C4413s(10);
    }

    public X(vd.p pVar) {
        this.f4417a = 16;
        this.f4418b = new HashMap(pVar.f56817a);
        this.f4419c = new HashMap(pVar.f56818b);
        this.f4420d = new HashMap(pVar.f56819c);
        this.f4421e = new HashMap(pVar.f56820d);
    }

    public X(Typeface typeface, C3655b c3655b) {
        int i10;
        int i11;
        int i12;
        int i13;
        this.f4417a = 9;
        this.f4421e = typeface;
        this.f4418b = c3655b;
        this.f4420d = new h2.s(1024);
        int a2 = c3655b.a(6);
        if (a2 != 0) {
            int i14 = a2 + c3655b.f46659a;
            i10 = ((ByteBuffer) c3655b.f46662d).getInt(((ByteBuffer) c3655b.f46662d).getInt(i14) + i14);
        } else {
            i10 = 0;
        }
        this.f4419c = new char[i10 * 2];
        int a10 = c3655b.a(6);
        if (a10 != 0) {
            int i15 = a10 + c3655b.f46659a;
            i11 = ((ByteBuffer) c3655b.f46662d).getInt(((ByteBuffer) c3655b.f46662d).getInt(i15) + i15);
        } else {
            i11 = 0;
        }
        for (int i16 = 0; i16 < i11; i16++) {
            h2.v vVar = new h2.v(this, i16);
            C3654a b7 = vVar.b();
            int a11 = b7.a(4);
            Character.toChars(a11 != 0 ? ((ByteBuffer) b7.f46662d).getInt(a11 + b7.f46659a) : 0, (char[]) this.f4419c, i16 * 2);
            C3654a b8 = vVar.b();
            int a12 = b8.a(16);
            if (a12 != 0) {
                int i17 = a12 + b8.f46659a;
                i12 = ((ByteBuffer) b8.f46662d).getInt(((ByteBuffer) b8.f46662d).getInt(i17) + i17);
            } else {
                i12 = 0;
            }
            A0.g("invalid metadata codepoint length", i12 > 0);
            h2.s sVar = (h2.s) this.f4420d;
            C3654a b10 = vVar.b();
            int a13 = b10.a(16);
            if (a13 != 0) {
                int i18 = a13 + b10.f46659a;
                i13 = ((ByteBuffer) b10.f46662d).getInt(((ByteBuffer) b10.f46662d).getInt(i18) + i18);
            } else {
                i13 = 0;
            }
            sVar.a(vVar, 0, i13 - 1);
        }
    }

    public X(Context context) {
        this.f4417a = 2;
        this.f4418b = context != null ? context.getApplicationContext() : null;
        this.f4420d = K2.N.c0;
        if (context == null) {
            this.f4421e = C0537b.f8968c;
        }
    }

    public X(Class cls) {
        this.f4417a = 11;
        this.f4419c = new ConcurrentHashMap();
        this.f4418b = cls;
        this.f4421e = C5340a.f58517b;
    }

    public X(C1432E c1432e, List list) {
        this.f4417a = 5;
        this.f4421e = c1432e;
        this.f4418b = AbstractC4453d.a();
        this.f4419c = dl.J.a();
        this.f4420d = CollectionsKt.G0(list);
    }

    public X(int i10) {
        this.f4417a = i10;
        switch (i10) {
            case 4:
                io.sentry.hints.j jVar = new io.sentry.hints.j(8);
                W4.f fVar = new W4.f(8);
                this.f4418b = new HashSet();
                this.f4419c = jVar;
                this.f4420d = fVar;
                break;
            case 12:
                break;
            case 16:
                this.f4418b = new HashMap();
                this.f4419c = new HashMap();
                this.f4420d = new HashMap();
                this.f4421e = new HashMap();
                break;
            default:
                this.f4420d = new ArrayList();
                this.f4421e = new ArrayList();
                break;
        }
    }

    public X(n0 n0Var, boolean[] zArr) {
        this.f4417a = 7;
        this.f4418b = n0Var;
        this.f4419c = zArr;
        int i10 = n0Var.f23489a;
        this.f4420d = new boolean[i10];
        this.f4421e = new boolean[i10];
    }
}
