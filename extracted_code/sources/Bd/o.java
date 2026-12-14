package Bd;

import Em.X;
import Gl.C;
import He.C0437s;
import He.K;
import He.j0;
import Hh.B;
import Hh.D;
import Hh.E;
import I2.C0489g;
import I2.C0490h;
import K2.U;
import P4.y;
import Rd.A0;
import Rh.C0838d;
import Rh.C0839e;
import Sh.u;
import a.AbstractC1046a;
import android.app.Activity;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.Editable;
import android.text.Selection;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import b2.InterfaceC1445h;
import ci.U0;
import com.adjust.sdk.Constants;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dl.J;
import g3.C3352a;
import gi.AbstractC3381D;
import gi.C3384G;
import gi.C3389e;
import gi.C3391g;
import gi.EnumC3382E;
import gi.InterfaceC3390f;
import h2.C3537c;
import h2.InterfaceC3540f;
import h2.v;
import h2.w;
import i2.C3654a;
import ii.C3766a;
import ii.C3767b;
import ii.InterfaceC3770e;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.urllauncher.WebViewActivity;
import j$.net.URLEncoder;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Adler32;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import nc.C4417u;
import nc.C4419v;
import nc.C4421w;
import od.C4505j;
import od.C4506k;
import qb.C4653a;
import ub.AbstractC4917a;
import wj.InterfaceC5121a;
import xe.C5200d;
import yd.C5340a;
import zd.InterfaceC5418a;

/* loaded from: classes.dex */
public final class o implements InterfaceC5418a, Je.b, g3.b, Md.b, Md.a, Sh.d, InterfaceC3390f, InterfaceC3770e, lb.b {

    /* renamed from: e, reason: collision with root package name */
    public static o f1971e;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1972a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1973b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1974c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1975d;

    public /* synthetic */ o(int i10, boolean z5) {
        this.f1972a = i10;
    }

    public static String A(String str, HashMap hashMap) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = hashMap.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb2.append((String) entry.getKey());
        sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb2.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), Constants.ENCODING) : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb2.append(ContainerUtils.FIELD_DELIMITER);
            sb2.append((String) entry2.getKey());
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb2.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), Constants.ENCODING) : "");
        }
        String sb3 = sb2.toString();
        if (sb3.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return j0.f.i(str, "?", sb3);
        }
        if (!str.endsWith(ContainerUtils.FIELD_DELIMITER)) {
            sb3 = ContainerUtils.FIELD_DELIMITER.concat(sb3);
        }
        return j0.f.h(str, sb3);
    }

    public static boolean B(Editable editable, KeyEvent keyEvent, boolean z5) {
        w[] wVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (wVarArr = (w[]) editable.getSpans(selectionStart, selectionEnd, w.class)) != null && wVarArr.length > 0) {
                for (w wVar : wVarArr) {
                    int spanStart = editable.getSpanStart(wVar);
                    int spanEnd = editable.getSpanEnd(wVar);
                    if ((z5 && spanStart == selectionStart) || ((!z5 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Bundle F(Map map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, (String) map.get(str));
        }
        return bundle;
    }

    public static o M() {
        if (f1971e == null) {
            C5200d c5200d = new C5200d(2);
            Gh.a aVar = new Gh.a(0);
            aVar.f5739b = 0;
            ExecutorService newCachedThreadPool = Executors.newCachedThreadPool(aVar);
            FlutterJNI flutterJNI = new FlutterJNI();
            Mh.d dVar = new Mh.d();
            dVar.f10314a = false;
            dVar.f10318e = flutterJNI;
            dVar.f10319f = newCachedThreadPool;
            o oVar = new o(1, false);
            oVar.f1973b = dVar;
            oVar.f1974c = c5200d;
            oVar.f1975d = newCachedThreadPool;
            f1971e = oVar;
        }
        return f1971e;
    }

    public void C(int i10, io.flutter.view.c cVar) {
        ((FlutterJNI) this.f1974c).dispatchSemanticsAction(i10, cVar);
    }

    public void D(int i10, io.flutter.view.c cVar, Serializable serializable) {
        ((FlutterJNI) this.f1974c).dispatchSemanticsAction(i10, cVar, serializable);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Hh.H E() {
        /*
            r8 = this;
            Pd.e.b()
            r0 = 0
            java.lang.Object r1 = r8.f1973b     // Catch: java.lang.Throwable -> La3
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> La3
            java.lang.Object r2 = r8.f1974c     // Catch: java.lang.Throwable -> La3
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> La3
            java.lang.String r1 = A(r1, r2)     // Catch: java.lang.Throwable -> La0
            java.lang.String r2 = "FirebaseCrashlytics"
            r3 = 2
            android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Throwable -> La3
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> La0
            r2.<init>(r1)     // Catch: java.lang.Throwable -> La0
            java.net.URLConnection r1 = r2.openConnection()     // Catch: java.lang.Throwable -> La0
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch: java.lang.Throwable -> La0
            r2 = 10000(0x2710, float:1.4013E-41)
            r1.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L56
            r1.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "GET"
            r1.setRequestMethod(r2)     // Catch: java.lang.Throwable -> L56
            java.lang.Object r2 = r8.f1975d     // Catch: java.lang.Throwable -> L56
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L56
            java.util.Set r2 = r2.entrySet()     // Catch: java.lang.Throwable -> L56
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L56
        L3a:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L58
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L56
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L56
            java.lang.Object r4 = r3.getKey()     // Catch: java.lang.Throwable -> L56
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L56
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L56
            r1.addRequestProperty(r4, r3)     // Catch: java.lang.Throwable -> L56
            goto L3a
        L56:
            r2 = move-exception
            goto La6
        L58:
            r1.connect()     // Catch: java.lang.Throwable -> L56
            int r2 = r1.getResponseCode()     // Catch: java.lang.Throwable -> L56
            java.io.InputStream r3 = r1.getInputStream()     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L91
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L8d
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L8d
            java.lang.String r5 = "UTF-8"
            r4.<init>(r3, r5)     // Catch: java.lang.Throwable -> L8d
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L8d
            r4 = 8192(0x2000, float:1.14794E-41)
            char[] r4 = new char[r4]     // Catch: java.lang.Throwable -> L8d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8d
            r5.<init>()     // Catch: java.lang.Throwable -> L8d
        L7a:
            int r6 = r0.read(r4)     // Catch: java.lang.Throwable -> L8d
            r7 = -1
            if (r6 == r7) goto L86
            r7 = 0
            r5.append(r4, r7, r6)     // Catch: java.lang.Throwable -> L8d
            goto L7a
        L86:
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L8d
            goto L91
        L8b:
            r2 = r0
            goto L8f
        L8d:
            r0 = move-exception
            goto L8b
        L8f:
            r0 = r3
            goto La6
        L91:
            if (r3 == 0) goto L96
            r3.close()
        L96:
            r1.disconnect()
            Hh.H r1 = new Hh.H
            r3 = 2
            r1.<init>(r2, r0, r3)
            return r1
        La0:
            r2 = move-exception
        La1:
            r1 = r0
            goto La6
        La3:
            r1 = move-exception
            r2 = r1
            goto La1
        La6:
            if (r0 == 0) goto Lab
            r0.close()
        Lab:
            if (r1 == 0) goto Lb0
            r1.disconnect()
        Lb0:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Bd.o.E():Hh.H");
    }

    public long G() {
        k3.k kVar = (k3.k) this.f1975d;
        if (kVar != null) {
            return kVar.f50472d;
        }
        return -1L;
    }

    public List H(byte[] bArr) {
        List list = (List) ((ConcurrentMap) this.f1973b).get(new C4506k(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public boolean I(KeyEvent keyEvent) {
        D[] dArr = (D[]) this.f1973b;
        if (((HashSet) this.f1974c).remove(keyEvent)) {
            return false;
        }
        if (dArr.length <= 0) {
            N(keyEvent);
            return true;
        }
        Dc.g gVar = new Dc.g(this, keyEvent);
        for (D d7 : dArr) {
            d7.d(keyEvent, gVar.j());
        }
        return true;
    }

    public boolean J(CharSequence charSequence, int i10, int i11, v vVar) {
        if ((vVar.f46123c & 3) == 0) {
            InterfaceC3540f interfaceC3540f = (InterfaceC3540f) this.f1975d;
            C3654a b7 = vVar.b();
            int a2 = b7.a(8);
            if (a2 != 0) {
                ((ByteBuffer) b7.f46662d).getShort(a2 + b7.f46659a);
            }
            C3537c c3537c = (C3537c) interfaceC3540f;
            c3537c.getClass();
            ThreadLocal threadLocal = C3537c.f46076b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = (StringBuilder) threadLocal.get();
            sb2.setLength(0);
            while (i10 < i11) {
                sb2.append(charSequence.charAt(i10));
                i10++;
            }
            boolean B10 = kc.d.B(c3537c.f46077a, sb2.toString());
            int i12 = vVar.f46123c & 4;
            vVar.f46123c = B10 ? i12 | 2 : i12 | 1;
        }
        return (vVar.f46123c & 3) == 2;
    }

    public void K(String str, String str2) {
        ((HashMap) this.f1975d).put(str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        if (r1.f50472d != r11) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r1.f50472d != r11) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void L(F2.InterfaceC0375h r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, c3.W r15) {
        /*
            r7 = this;
            k3.k r1 = new k3.k
            r2 = r8
            r3 = r11
            r5 = r13
            r1.<init>(r2, r3, r5)
            r7.f1975d = r1
            java.lang.Object r8 = r7.f1974c
            k3.n r8 = (k3.n) r8
            if (r8 == 0) goto L11
            return
        L11:
            java.lang.Object r8 = r7.f1973b
            k3.q r8 = (k3.q) r8
            k3.n[] r8 = r8.d(r9, r10)
            int r10 = r8.length
            hd.E r10 = hd.J.A(r10)
            int r11 = r8.length
            r12 = 1
            r13 = 0
            if (r11 != r12) goto L29
            r8 = r8[r13]
            r7.f1974c = r8
            goto L84
        L29:
            int r11 = r8.length
            r14 = r13
        L2b:
            if (r14 >= r11) goto L7e
            r0 = r8[r14]
            boolean r2 = r0.c(r1)     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            if (r2 == 0) goto L3d
            r7.f1974c = r0     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            r1.f50474f = r13
            goto L7e
        L3a:
            r0 = move-exception
            r8 = r0
            goto L5a
        L3d:
            java.util.List r0 = r0.e()     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            r10.d(r0)     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            java.lang.Object r0 = r7.f1974c
            k3.n r0 = (k3.n) r0
            if (r0 != 0) goto L53
            long r5 = r1.f50472d
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L51
            goto L53
        L51:
            r0 = r13
            goto L54
        L53:
            r0 = r12
        L54:
            P4.y.x(r0)
            r1.f50474f = r13
            goto L7b
        L5a:
            java.lang.Object r9 = r7.f1974c
            k3.n r9 = (k3.n) r9
            if (r9 != 0) goto L68
            long r9 = r1.f50472d
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 != 0) goto L67
            goto L68
        L67:
            r12 = r13
        L68:
            P4.y.x(r12)
            r1.f50474f = r13
            throw r8
        L6e:
            java.lang.Object r0 = r7.f1974c
            k3.n r0 = (k3.n) r0
            if (r0 != 0) goto L53
            long r5 = r1.f50472d
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L51
            goto L53
        L7b:
            int r14 = r14 + 1
            goto L2b
        L7e:
            java.lang.Object r11 = r7.f1974c
            k3.n r11 = (k3.n) r11
            if (r11 == 0) goto L8c
        L84:
            java.lang.Object r8 = r7.f1974c
            k3.n r8 = (k3.n) r8
            r8.b(r15)
            return
        L8c:
            c3.o0 r11 = new c3.o0
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "None of the available extractors ("
            r12.<init>(r13)
            java.lang.String r13 = ", "
            D2.a r13 = D2.a.r(r13)
            hd.l0 r8 = hd.J.E(r8)
            B2.c r14 = new B2.c
            r15 = 3
            r14.<init>(r15)
            java.util.AbstractList r8 = A2.k.b0(r8, r14)
            java.lang.String r8 = r13.p(r8)
            r12.append(r8)
            java.lang.String r8 = ") could read the stream."
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            r9.getClass()
            hd.l0 r9 = r10.g()
            r11.<init>(r8, r9)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Bd.o.L(F2.h, android.net.Uri, java.util.Map, long, long, c3.W):void");
    }

    public void N(KeyEvent keyEvent) {
        InputConnection inputConnection;
        HashSet hashSet = (HashSet) this.f1974c;
        E e10 = (E) this.f1975d;
        if (e10 != null) {
            Hh.w wVar = (Hh.w) e10;
            io.flutter.plugin.editing.k kVar = wVar.m;
            if ((!kVar.f47391b.isAcceptingText() || (inputConnection = kVar.f47399j) == null) ? false : inputConnection instanceof io.flutter.plugin.editing.c ? ((io.flutter.plugin.editing.c) inputConnection).e(keyEvent) : inputConnection.sendKeyEvent(keyEvent)) {
                return;
            }
            hashSet.add(keyEvent);
            wVar.getRootView().dispatchKeyEvent(keyEvent);
            if (hashSet.remove(keyEvent)) {
                Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
            }
        }
    }

    public boolean O(String str, boolean z5, ii.j jVar, C3766a c3766a) {
        if (((Activity) this.f1975d) == null) {
            throw new C3767b();
        }
        Bundle F5 = F(jVar.c());
        if (z5) {
            Iterator it = jVar.c().keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.US);
                    lowerCase.getClass();
                    switch (lowerCase) {
                    }
                } else {
                    Uri parse = Uri.parse(str);
                    Activity activity = (Activity) this.f1975d;
                    v.i iVar = new v.i();
                    iVar.v(c3766a.a());
                    v.j a2 = iVar.a();
                    a2.f56537a.putExtra("com.android.browser.headers", F5);
                    try {
                        a2.a(activity, parse);
                        return true;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
            }
        }
        try {
            ((Activity) this.f1975d).startActivity(WebViewActivity.a((Activity) this.f1975d, str, jVar.b(), jVar.a(), F5));
            return true;
        } catch (ActivityNotFoundException unused2) {
            return false;
        }
    }

    public Object P(CharSequence charSequence, int i10, int i11, int i12, boolean z5, h2.o oVar) {
        int i13;
        U0 u02 = new U0((h2.s) ((X) this.f1974c).f4420d);
        int codePointAt = Character.codePointAt(charSequence, i10);
        int i14 = 0;
        boolean z6 = true;
        loop0: while (true) {
            int i15 = codePointAt;
            while (true) {
                i13 = i10;
                while (i10 < i11 && i14 < i12 && z6) {
                    int a2 = u02.a(i15);
                    if (a2 == 1) {
                        i10 = Character.charCount(Character.codePointAt(charSequence, i13)) + i13;
                        if (i10 < i11) {
                            break;
                        }
                    } else if (a2 == 2) {
                        int charCount = Character.charCount(i15) + i10;
                        if (charCount < i11) {
                            i15 = Character.codePointAt(charSequence, charCount);
                        }
                        i10 = charCount;
                    } else if (a2 == 3) {
                        if (z5 || !J(charSequence, i13, i10, u02.c())) {
                            z6 = oVar.g(charSequence, i13, i10, u02.c());
                            i14++;
                        }
                    }
                }
            }
            codePointAt = Character.codePointAt(charSequence, i10);
        }
        if (u02.d() && i14 < i12 && z6 && (z5 || !J(charSequence, i13, i10, u02.b()))) {
            oVar.g(charSequence, i13, i10, u02.b());
        }
        return oVar.i();
    }

    public void Q(C3352a c3352a) {
        J2.i iVar = (J2.i) ((HashMap) this.f1973b).remove(c3352a);
        iVar.getClass();
        C0489g c0489g = (C0489g) ((C0490h) this.f1975d).f7236q.get(iVar);
        if (c0489g != null) {
            synchronized (c0489g) {
                c0489g.f7215d--;
            }
        }
    }

    public void R(jb.i iVar, int i10, boolean z5) {
        C4653a c4653a = (C4653a) this.f1975d;
        Context context = (Context) this.f1973b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName(Constants.ENCODING)));
        adler32.update(iVar.f49997a.getBytes(Charset.forName(Constants.ENCODING)));
        adler32.update(ByteBuffer.allocate(4).putInt(AbstractC4917a.a(iVar.f49999c)).array());
        byte[] bArr = iVar.f49998b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z5) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i11 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i11 >= i10) {
                        A0.p("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", iVar);
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((rb.h) ((rb.d) this.f1974c)).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{iVar.f49997a, String.valueOf(AbstractC4917a.a(iVar.f49999c))});
        try {
            Cursor cursor = rawQuery;
            Long valueOf = cursor.moveToNext() ? Long.valueOf(cursor.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            gb.d dVar = iVar.f49999c;
            builder.setMinimumLatency(c4653a.a(dVar, longValue, i10));
            Set set = ((qb.b) c4653a.f54360b.get(dVar)).f54363c;
            if (set.contains(qb.c.f54364a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(qb.c.f54366c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(qb.c.f54365b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i10);
            persistableBundle.putString("backendName", iVar.f49997a);
            persistableBundle.putInt(RemoteMessageConst.Notification.PRIORITY, AbstractC4917a.a(dVar));
            byte[] bArr2 = iVar.f49998b;
            if (bArr2 != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr2, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {iVar, Integer.valueOf(value), Long.valueOf(c4653a.a(dVar, longValue, i10)), valueOf, Integer.valueOf(i10)};
            if (Log.isLoggable("TRuntime.".concat("JobInfoScheduler"), 3)) {
                String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th2) {
            rawQuery.close();
            throw th2;
        }
    }

    public void S(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f1973b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void T(com.google.android.gms.internal.measurement.V r9, java.util.Set r10, java.lang.String r11) {
        /*
            r8 = this;
            boolean r0 = r10.isEmpty()
            r1 = 1
            if (r0 != 0) goto L1d
            java.lang.Object r0 = r8.f1973b
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
            boolean r0 = r0.getAndSet(r1)
            if (r0 != 0) goto L1d
            com.google.android.gms.internal.measurement.V2 r0 = com.google.android.gms.internal.measurement.V2.n()
            com.google.android.gms.internal.measurement.L7 r2 = new com.google.android.gms.internal.measurement.L7
            r2.<init>()
            r0.q(r2)
        L1d:
            byte[] r9 = r9.A()
            java.lang.Object r0 = r8.f1974c
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            com.google.android.gms.internal.measurement.v6 r2 = new com.google.android.gms.internal.measurement.v6
            r2.<init>()
            r0.compute(r11, r2)
            java.util.Iterator r10 = r10.iterator()
        L31:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lca
            java.lang.Object r0 = r10.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r8.f1975d
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
            com.google.android.gms.internal.measurement.w6 r4 = new com.google.android.gms.internal.measurement.w6
            r4.<init>(r11, r9)
            r3.<init>(r4)
            java.lang.Object r0 = r2.putIfAbsent(r0, r3)
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
            if (r0 == 0) goto L31
        L53:
            java.lang.Object r2 = r0.get()
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.C2340w6
            r4 = 0
            if (r3 == 0) goto L8b
            r3 = r2
            com.google.android.gms.internal.measurement.w6 r3 = (com.google.android.gms.internal.measurement.C2340w6) r3
            java.lang.String r5 = r3.a()
            boolean r5 = r11.equals(r5)
            if (r5 == 0) goto L6d
            r3.b(r9)
            goto L31
        L6d:
            com.google.android.gms.internal.measurement.w6 r5 = new com.google.android.gms.internal.measurement.w6
            r5.<init>(r11, r9)
            java.lang.String r6 = r3.a()
            int r6 = r11.compareTo(r6)
            r7 = 2
            if (r6 >= 0) goto L84
            com.google.android.gms.internal.measurement.w6[] r6 = new com.google.android.gms.internal.measurement.C2340w6[r7]
            r6[r4] = r5
            r6[r1] = r3
            goto Lbb
        L84:
            com.google.android.gms.internal.measurement.w6[] r6 = new com.google.android.gms.internal.measurement.C2340w6[r7]
            r6[r4] = r3
            r6[r1] = r5
            goto Lbb
        L8b:
            r3 = r2
            com.google.android.gms.internal.measurement.w6[] r3 = (com.google.android.gms.internal.measurement.C2340w6[]) r3
            int r5 = java.util.Arrays.binarySearch(r3, r11)
            if (r5 < 0) goto L9a
            r0 = r3[r5]
            r0.b(r9)
            goto L31
        L9a:
            int r5 = ~r5
            int r6 = r3.length
            int r7 = r6 + 1
            int r6 = r6 - r5
            if (r6 != 0) goto La9
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r7)
            com.google.android.gms.internal.measurement.w6[] r3 = (com.google.android.gms.internal.measurement.C2340w6[]) r3
            r6 = r3
            goto Lb4
        La9:
            com.google.android.gms.internal.measurement.w6[] r7 = new com.google.android.gms.internal.measurement.C2340w6[r7]
            java.lang.System.arraycopy(r3, r4, r7, r4, r5)
            int r4 = r5 + 1
            java.lang.System.arraycopy(r3, r5, r7, r4, r6)
            r6 = r7
        Lb4:
            com.google.android.gms.internal.measurement.w6 r3 = new com.google.android.gms.internal.measurement.w6
            r3.<init>(r11, r9)
            r6[r5] = r3
        Lbb:
            boolean r3 = r0.compareAndSet(r2, r6)
            if (r3 == 0) goto Lc3
            goto L31
        Lc3:
            java.lang.Object r3 = r0.get()
            if (r3 == r2) goto Lbb
            goto L53
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Bd.o.T(com.google.android.gms.internal.measurement.V, java.util.Set, java.lang.String):void");
    }

    @Override // gi.InterfaceC3390f
    public void a(String str, List list, C3391g c3391g) {
        z(c3391g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(((W4.f) this.f1975d).f(list))).apply();
    }

    @Override // gi.InterfaceC3390f
    public Double b(String str, C3391g c3391g) {
        SharedPreferences z5 = z(c3391g);
        if (!z5.contains(str)) {
            return null;
        }
        Object c2 = AbstractC3381D.c(z5.getString(str, ""), (W4.f) this.f1975d);
        Intrinsics.b(c2, "null cannot be cast to non-null type kotlin.Double");
        return (Double) c2;
    }

    @Override // zd.InterfaceC5418a
    public byte[] c(int i10, byte[] bArr) {
        byte[] Z10;
        if (i10 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!j0.f.a(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) l.f1968e.a("AES/ECB/NoPadding");
        cipher.init(1, (SecretKeySpec) this.f1973b);
        int max = Math.max(1, (int) Math.ceil(bArr.length / 16.0d));
        if (max * 16 == bArr.length) {
            Z10 = Vb.c.Y((max - 1) * 16, 0, 16, bArr, (byte[]) this.f1974c);
        } else {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, (max - 1) * 16, bArr.length);
            if (copyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] copyOf = Arrays.copyOf(copyOfRange, 16);
            copyOf[copyOfRange.length] = Byte.MIN_VALUE;
            Z10 = Vb.c.Z(copyOf, (byte[]) this.f1975d);
        }
        byte[] bArr2 = new byte[16];
        for (int i11 = 0; i11 < max - 1; i11++) {
            bArr2 = cipher.doFinal(Vb.c.Y(0, i11 * 16, 16, bArr2, bArr));
        }
        return Arrays.copyOf(cipher.doFinal(Vb.c.Z(Z10, bArr2)), i10);
    }

    @Override // gi.InterfaceC3390f
    public List d(List list, C3391g c3391g) {
        Map<String, ?> all = z(c3391g).getAll();
        Intrinsics.c(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Intrinsics.c(key, "<get-key>(...)");
            if (AbstractC3381D.b(key, entry.getValue(), list != null ? CollectionsKt.K0(list) : null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return CollectionsKt.G0(linkedHashMap.keySet());
    }

    @Override // g3.b
    public synchronized C3352a e() {
        C3352a e10;
        e10 = ((C0490h) this.f1975d).f7224c.e();
        ((HashMap) this.f1973b).put(e10, (J2.i) this.f1974c);
        C0489g c0489g = (C0489g) ((C0490h) this.f1975d).f7236q.get((J2.i) this.f1974c);
        if (c0489g != null) {
            synchronized (c0489g) {
                c0489g.f7215d++;
            }
        }
        return e10;
    }

    @Override // g3.b
    public synchronized void f(C3352a c3352a) {
        ((C0490h) this.f1975d).f7224c.f(c3352a);
        Q(c3352a);
    }

    @Override // gi.InterfaceC3390f
    public C3384G g(String str, C3391g c3391g) {
        SharedPreferences z5 = z(c3391g);
        if (!z5.contains(str)) {
            return null;
        }
        String string = z5.getString(str, "");
        Intrinsics.checkNotNull(string);
        return kotlin.text.p.m1(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false) ? new C3384G(string, EnumC3382E.f45380d) : kotlin.text.p.m1(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false) ? new C3384G(null, EnumC3382E.f45379c) : new C3384G(null, EnumC3382E.f45381e);
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f1972a) {
            case 2:
                Context appContext = (Context) ((Je.c) this.f1973b).f8487b;
                Aj.k blockingDispatcher = (Aj.k) ((Je.d) this.f1974c).get();
                K sessionDataSerializer = (K) ((Je.d) this.f1975d).get();
                Intrinsics.d(appContext, "appContext");
                Intrinsics.d(blockingDispatcher, "blockingDispatcher");
                Intrinsics.d(sessionDataSerializer, "sessionDataSerializer");
                int i10 = 3;
                return C0437s.b(sessionDataSerializer, new Zg.a(i10, new C5.i(i10, sessionDataSerializer)), J.b(blockingDispatcher), new He.r(appContext, 1));
            case 6:
                return new Ke.q((Aj.k) ((Je.d) this.f1973b).get(), (j0) ((Je.d) this.f1974c).get(), (InterfaceC1445h) ((Je.d) this.f1975d).get());
            case 21:
                int i11 = 9;
                return new jb.p(new C4419v(i11), new C4417u(i11), (pb.b) ((C) this.f1973b).get(), (Wd.d) ((Ud.c) this.f1974c).get(), (X) ((X) this.f1975d).get());
            default:
                return new o((Context) ((InterfaceC5121a) this.f1973b).get(), (rb.d) ((InterfaceC5121a) this.f1974c).get(), (C4653a) ((C4421w) this.f1975d).get(), 25);
        }
    }

    @Override // gi.InterfaceC3390f
    public String h(String str, C3391g c3391g) {
        SharedPreferences z5 = z(c3391g);
        if (z5.contains(str)) {
            return z5.getString(str, "");
        }
        return null;
    }

    @Override // gi.InterfaceC3390f
    public Long i(String str, C3391g c3391g) {
        long j10;
        SharedPreferences z5 = z(c3391g);
        if (!z5.contains(str)) {
            return null;
        }
        try {
            j10 = z5.getLong(str, 0L);
        } catch (ClassCastException unused) {
            j10 = z5.getInt(str, 0);
        }
        return Long.valueOf(j10);
    }

    @Override // gi.InterfaceC3390f
    public void j(String str, double d7, C3391g c3391g) {
        z(c3391g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).apply();
    }

    @Override // gi.InterfaceC3390f
    public ArrayList k(String str, C3391g c3391g) {
        List list;
        SharedPreferences z5 = z(c3391g);
        if (!z5.contains(str)) {
            return null;
        }
        String string = z5.getString(str, "");
        Intrinsics.checkNotNull(string);
        if (!kotlin.text.p.m1(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false) || kotlin.text.p.m1(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false) || (list = (List) AbstractC3381D.c(z5.getString(str, ""), (W4.f) this.f1975d)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // gi.InterfaceC3390f
    public Map l(List list, C3391g c3391g) {
        Object value;
        Map<String, ?> all = z(c3391g).getAll();
        Intrinsics.c(all, "getAll(...)");
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (AbstractC3381D.b(entry.getKey(), entry.getValue(), list != null ? CollectionsKt.K0(list) : null) && (value = entry.getValue()) != null) {
                String key = entry.getKey();
                Object c2 = AbstractC3381D.c(value, (W4.f) this.f1975d);
                Intrinsics.b(c2, "null cannot be cast to non-null type kotlin.Any");
                hashMap.put(key, c2);
            }
        }
        return hashMap;
    }

    @Override // g3.b
    public synchronized void m(E3.d dVar) {
        ((C0490h) this.f1975d).f7224c.m(dVar);
        while (dVar != null) {
            C3352a c3352a = (C3352a) dVar.f3794c;
            c3352a.getClass();
            Q(c3352a);
            dVar = (E3.d) dVar.f3795d;
            if (dVar == null || ((C3352a) dVar.f3794c) == null) {
                dVar = null;
            }
        }
    }

    @Override // gi.InterfaceC3390f
    public Boolean n(String str, C3391g c3391g) {
        SharedPreferences z5 = z(c3391g);
        if (z5.contains(str)) {
            return Boolean.valueOf(z5.getBoolean(str, true));
        }
        return null;
    }

    @Override // gi.InterfaceC3390f
    public void o(String str, String str2, C3391g c3391g) {
        z(c3391g).edit().putString(str, str2).apply();
    }

    @Override // Sh.d
    public void p(ByteBuffer byteBuffer, Jh.g gVar) {
        AtomicReference atomicReference = (AtomicReference) this.f1974c;
        Sh.i iVar = (Sh.i) this.f1973b;
        Sh.j jVar = (Sh.j) this.f1975d;
        String str = jVar.f15097b;
        Sh.o oVar = jVar.f15098c;
        MethodCall a2 = oVar.a(byteBuffer);
        String str2 = a2.f47337a;
        Object obj = a2.f47338b;
        if (!str2.equals("listen")) {
            if (!str2.equals("cancel")) {
                gVar.a(null);
                return;
            }
            if (((Sh.g) atomicReference.getAndSet(null)) == null) {
                gVar.a(oVar.f(UiComponentContainer.RESULT_ERROR, "No active stream to cancel", null));
                return;
            }
            try {
                iVar.onCancel(obj);
                gVar.a(oVar.b(null));
                return;
            } catch (RuntimeException e10) {
                Log.e("EventChannel#" + str, "Failed to close event stream", e10);
                gVar.a(oVar.f(UiComponentContainer.RESULT_ERROR, e10.getMessage(), null));
                return;
            }
        }
        Sh.h hVar = new Sh.h(this);
        if (((Sh.g) atomicReference.getAndSet(hVar)) != null) {
            try {
                iVar.onCancel(null);
            } catch (RuntimeException e11) {
                Log.e("EventChannel#" + str, "Failed to close existing event stream", e11);
            }
        }
        try {
            iVar.onListen(obj, hVar);
            gVar.a(oVar.b(null));
        } catch (RuntimeException e12) {
            atomicReference.set(null);
            Log.e("EventChannel#" + str, "Failed to open event stream", e12);
            gVar.a(oVar.f(UiComponentContainer.RESULT_ERROR, e12.getMessage(), null));
        }
    }

    @Override // g3.b
    public synchronized void q() {
        ((C0490h) this.f1975d).f7224c.q();
    }

    @Override // Md.b
    public void r(Bundle bundle, String str) {
        CountDownLatch countDownLatch = (CountDownLatch) this.f1975d;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    @Override // gi.InterfaceC3390f
    public void s(String str, boolean z5, C3391g c3391g) {
        z(c3391g).edit().putBoolean(str, z5).apply();
    }

    @Override // gi.InterfaceC3390f
    public void t(String str, long j10, C3391g c3391g) {
        z(c3391g).edit().putLong(str, j10).apply();
    }

    @Override // gi.InterfaceC3390f
    public void u(List list, C3391g c3391g) {
        SharedPreferences z5 = z(c3391g);
        SharedPreferences.Editor edit = z5.edit();
        Intrinsics.c(edit, "edit(...)");
        Map<String, ?> all = z5.getAll();
        Intrinsics.c(all, "getAll(...)");
        ArrayList arrayList = new ArrayList();
        for (String str : all.keySet()) {
            if (AbstractC3381D.b(str, all.get(str), list != null ? CollectionsKt.K0(list) : null)) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.c(next, "next(...)");
            edit.remove((String) next);
        }
        edit.apply();
    }

    @Override // Md.a
    public void v(Bundle bundle) {
        synchronized (this.f1974c) {
            Objects.toString(bundle);
            Log.isLoggable("FirebaseCrashlytics", 2);
            this.f1975d = new CountDownLatch(1);
            ((C3.c) this.f1973b).v(bundle);
            Log.isLoggable("FirebaseCrashlytics", 2);
            try {
                if (((CountDownLatch) this.f1975d).await(ServiceStarter.ERROR_UNKNOWN, TimeUnit.MILLISECONDS)) {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                } else {
                    Log.w("FirebaseCrashlytics", "Timeout exceeded while awaiting app exception callback from Analytics listener.", null);
                }
            } catch (InterruptedException unused) {
                Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
            }
            this.f1975d = null;
        }
    }

    @Override // gi.InterfaceC3390f
    public void w(String str, String str2, C3391g c3391g) {
        z(c3391g).edit().putString(str, str2).apply();
    }

    @Override // g3.b
    public synchronized int x() {
        return ((C0490h) this.f1975d).f7224c.f45140b;
    }

    public jb.i y() {
        String str = ((String) this.f1973b) == null ? " backendName" : "";
        if (((gb.d) this.f1975d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new jb.i((String) this.f1973b, (byte[]) this.f1974c, (gb.d) this.f1975d);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public SharedPreferences z(C3391g c3391g) {
        Context context = (Context) this.f1974c;
        String str = c3391g.f45398a;
        if (str == null) {
            SharedPreferences F5 = AbstractC1046a.F(context);
            Intrinsics.checkNotNull(F5);
            return F5;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        Intrinsics.checkNotNull(sharedPreferences);
        return sharedPreferences;
    }

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, int i10) {
        this.f1972a = i10;
        this.f1973b = obj;
        this.f1974c = obj2;
        this.f1975d = obj3;
    }

    public o(String str, HashMap hashMap) {
        this.f1972a = 12;
        this.f1973b = str;
        this.f1974c = hashMap;
        this.f1975d = new HashMap();
    }

    public o(C3.c cVar) {
        this.f1972a = 7;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f1974c = new Object();
        this.f1973b = cVar;
    }

    public o(Context context) {
        this.f1972a = 19;
        P4.q qVar = new P4.q(context);
        this.f1973b = context;
        this.f1974c = qVar;
    }

    public o(byte[] bArr) {
        this.f1972a = 0;
        t.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f1973b = secretKeySpec;
        if (j0.f.a(1)) {
            Cipher cipher = (Cipher) l.f1968e.a("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            byte[] L10 = y.L(cipher.doFinal(new byte[16]));
            this.f1974c = L10;
            this.f1975d = y.L(L10);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    public o(k3.q qVar) {
        this.f1972a = 14;
        this.f1973b = qVar;
    }

    public o(Jh.b bVar, FlutterJNI flutterJNI) {
        this.f1972a = 9;
        C3.c cVar = new C3.c(this);
        X x10 = new X(bVar, "flutter/accessibility", Sh.t.INSTANCE, null, 3);
        this.f1973b = x10;
        x10.q(cVar);
        this.f1974c = flutterJNI;
    }

    public o(E e10) {
        this.f1972a = 3;
        this.f1974c = new HashSet();
        this.f1975d = e10;
        Hh.w wVar = (Hh.w) e10;
        B b7 = new B(wVar.getBinaryMessenger());
        C0838d c0838d = new C0838d(wVar.getBinaryMessenger());
        Ae.d dVar = new Ae.d();
        dVar.f804b = new Hh.C();
        dVar.f803a = c0838d;
        this.f1973b = new D[]{b7, dVar};
        Sh.f binaryMessenger = wVar.getBinaryMessenger();
        C3.c cVar = new C3.c();
        new MethodChannel(binaryMessenger, "flutter/keyboard", u.f15103b, null).b(new C0839e(cVar));
        cVar.f2418a = this;
    }

    public o(X x10, io.sentry.util.g gVar, C3537c c3537c, Set set) {
        this.f1972a = 18;
        this.f1973b = gVar;
        this.f1974c = x10;
        this.f1975d = c3537c;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            P(str, 0, str.length(), 1, true, new D2.a(str, 11, false));
        }
    }

    public o(A2.p[] pVarArr) {
        this.f1972a = 5;
        U u = new U();
        A2.v vVar = new A2.v();
        vVar.f613c = 1.0f;
        vVar.f614d = 1.0f;
        A2.m mVar = A2.m.f566e;
        vVar.f615e = mVar;
        vVar.f616f = mVar;
        vVar.f617g = mVar;
        vVar.f618h = mVar;
        ByteBuffer byteBuffer = A2.p.f573a;
        vVar.f621k = byteBuffer;
        vVar.f622l = byteBuffer;
        vVar.f612b = -1;
        A2.p[] pVarArr2 = new A2.p[pVarArr.length + 2];
        this.f1973b = pVarArr2;
        System.arraycopy(pVarArr, 0, pVarArr2, 0, pVarArr.length);
        this.f1974c = u;
        this.f1975d = vVar;
        pVarArr2[pVarArr.length] = u;
        pVarArr2[pVarArr.length + 1] = vVar;
    }

    public o(Sh.j jVar, Sh.i iVar) {
        this.f1972a = 11;
        this.f1975d = jVar;
        this.f1974c = new AtomicReference(null);
        this.f1973b = iVar;
    }

    public o(ConcurrentMap concurrentMap, C4505j c4505j, C5340a c5340a, Class cls) {
        this.f1972a = 23;
        this.f1973b = concurrentMap;
        this.f1974c = c4505j;
        this.f1975d = c5340a;
    }

    public o(int i10) {
        this.f1972a = i10;
        switch (i10) {
            case 10:
                this.f1973b = new ConcurrentLinkedQueue();
                break;
            case 15:
                this.f1973b = new AtomicBoolean(false);
                new ConcurrentHashMap();
                this.f1974c = new ConcurrentHashMap();
                new ConcurrentHashMap();
                this.f1975d = new ConcurrentHashMap();
                break;
            default:
                List list = Collections.EMPTY_LIST;
                this.f1973b = list;
                this.f1974c = list;
                break;
        }
    }

    public o(Sh.f messenger, Context context, W4.f fVar) {
        this.f1972a = 17;
        Intrinsics.d(messenger, "messenger");
        Intrinsics.d(context, "context");
        this.f1973b = messenger;
        this.f1974c = context;
        this.f1975d = fVar;
        try {
            InterfaceC3390f.f45397A0.getClass();
            C3389e.b(messenger, this, "shared_preferences");
        } catch (Exception e10) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesBackend", e10);
        }
    }

    public o(C0490h c0490h, J2.i iVar) {
        this.f1972a = 4;
        this.f1975d = c0490h;
        this.f1973b = new HashMap();
        this.f1974c = iVar;
    }
}
