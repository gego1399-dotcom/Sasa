package A2;

import C2.AbstractC0209b;
import C2.C0213f;
import Em.C0318x;
import Em.X;
import Gl.C;
import He.C0442x;
import P4.y;
import Rd.A0;
import Rj.InterfaceC0848d;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcelable;
import android.os.Trace;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.webkit.WebSettings;
import androidx.room.H;
import androidx.room.I;
import androidx.room.O;
import b2.InterfaceC1445h;
import com.adjust.sdk.Constants;
import com.google.crypto.tink.shaded.protobuf.F;
import com.talabat.R;
import dl.C3056n;
import f2.C3253c;
import hd.C3569b0;
import hd.J;
import hd.Z;
import hd.d0;
import hd.e0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l4.C4135d;
import mi.C4318w;
import mi.T0;
import nc.C4415t;
import ol.ExecutorC4542a;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tc.C4881q;
import ug.U;
import x4.AbstractC5184a;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static AudioManager f556a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f557b;

    /* renamed from: c, reason: collision with root package name */
    public static long f558c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f559d;

    /* renamed from: e, reason: collision with root package name */
    public static Method f560e;

    /* renamed from: f, reason: collision with root package name */
    public static Method f561f;

    public static final Class A(InterfaceC0848d interfaceC0848d) {
        Intrinsics.d(interfaceC0848d, "<this>");
        Class d7 = ((kotlin.jvm.internal.d) interfaceC0848d).d();
        Intrinsics.b(d7, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return d7;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class B(InterfaceC0848d interfaceC0848d) {
        Intrinsics.d(interfaceC0848d, "<this>");
        Class d7 = ((kotlin.jvm.internal.d) interfaceC0848d).d();
        if (!d7.isPrimitive()) {
            return d7;
        }
        String name = d7.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals(Constants.LONG)) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return d7;
    }

    public static final Class C(InterfaceC0848d interfaceC0848d) {
        Intrinsics.d(interfaceC0848d, "<this>");
        Class d7 = ((kotlin.jvm.internal.d) interfaceC0848d).d();
        if (d7.isPrimitive()) {
            return d7;
        }
        String name = d7.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final InterfaceC0848d D(Class cls) {
        Intrinsics.d(cls, "<this>");
        return kotlin.jvm.internal.w.f50902a.b(cls);
    }

    public static void F(Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static boolean H() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC5184a.c();
        }
        try {
            if (f559d == null) {
                f558c = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f559d = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f559d.invoke(null, Long.valueOf(f558c))).booleanValue();
        } catch (Exception e10) {
            F(e10);
            return false;
        }
    }

    public static final boolean I(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        Intrinsics.c(className, "element.className");
        if (kotlin.text.p.m1(className, "com.facebook", false)) {
            return true;
        }
        String className2 = stackTraceElement.getClassName();
        Intrinsics.c(className2, "element.className");
        return kotlin.text.p.m1(className2, "com.meta", false);
    }

    public static boolean J(byte b7) {
        return b7 > -65;
    }

    public static boolean K(byte b7) {
        return b7 > -65;
    }

    public static ArrayList M(Object... objArr) {
        int length = objArr.length;
        Vb.c.i(length, "arraySize");
        ArrayList arrayList = new ArrayList(I.G1(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Gl.C0406c N(Gl.r r26) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A2.k.N(Gl.r):Gl.c");
    }

    public static final Object O(H db2, boolean z5, boolean z6, Function1 function1) {
        Intrinsics.d(db2, "db");
        db2.assertNotMainThread();
        db2.assertNotSuspendingTransaction();
        Aj.k kVar = db2.getSuspendingTransactionContext().get();
        if (kVar == null) {
            kVar = Aj.l.f841a;
        }
        return A0.Q(new C4135d(kVar, db2, z6, z5, function1, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object P(androidx.room.H r15, boolean r16, boolean r17, kotlin.jvm.functions.Function1 r18, kotlin.coroutines.Continuation r19) {
        /*
            r0 = r19
            boolean r1 = r0 instanceof l4.C4136e
            if (r1 == 0) goto L16
            r1 = r0
            l4.e r1 = (l4.C4136e) r1
            int r2 = r1.f51256o
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f51256o = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            l4.e r1 = new l4.e
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.n
            java.lang.Object r8 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r7.f51256o
            r2 = 3
            r3 = 2
            r9 = 1
            if (r1 == 0) goto L51
            if (r1 == r9) goto L4d
            if (r1 == r3) goto L3b
            if (r1 != r2) goto L33
            kotlin.ResultKt.a(r0)
            return r0
        L33:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L3b:
            boolean r15 = r7.m
            boolean r1 = r7.f51255l
            kotlin.jvm.functions.Function1 r3 = r7.f51254k
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.room.H r4 = r7.f51253j
            kotlin.ResultKt.a(r0)
            r13 = r15
            r14 = r3
            r11 = r4
        L4b:
            r12 = r1
            goto L9f
        L4d:
            kotlin.ResultKt.a(r0)
            return r0
        L51:
            kotlin.ResultKt.a(r0)
            boolean r0 = r15.inCompatibilityMode()
            if (r0 == 0) goto L80
            boolean r0 = r15.isOpenInternal$room_runtime()
            if (r0 == 0) goto L80
            boolean r0 = r15.inTransaction()
            if (r0 == 0) goto L80
            l4.b r0 = new l4.b
            r4 = 0
            r6 = 1
            r3 = r15
            r2 = r16
            r1 = r17
            r5 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = r2
            r2 = r0
            r7.f51256o = r9
            java.lang.Object r15 = r15.useConnection(r1, r2, r7)
            if (r15 != r8) goto L7f
            goto Lb4
        L7f:
            return r15
        L80:
            r1 = r16
            r4 = r17
            r7.f51253j = r15
            r5 = r18
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r7.f51254k = r5
            r7.f51255l = r1
            r7.m = r4
            r7.f51256o = r3
            Aj.k r3 = v(r15, r4, r7)
            if (r3 != r8) goto L99
            goto Lb4
        L99:
            r11 = r15
            r14 = r18
            r0 = r3
            r13 = r4
            goto L4b
        L9f:
            Aj.k r0 = (Aj.k) r0
            l4.c r9 = new l4.c
            r10 = 0
            r9.<init>(r10, r11, r12, r13, r14)
            r15 = 0
            r7.f51253j = r15
            r7.f51254k = r15
            r7.f51256o = r2
            java.lang.Object r15 = dl.J.C(r0, r9, r7)
            if (r15 != r8) goto Lb5
        Lb4:
            return r8
        Lb5:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: A2.k.P(androidx.room.H, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void Q(Continuation frame) {
        Intrinsics.d(frame, "frame");
    }

    public static final byte[] R(InputStream inputStream) {
        Intrinsics.d(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, inputStream.available()));
        j(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.c(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final JSONObject S(String str) {
        File z5 = z();
        if (z5 != null) {
            try {
                return new JSONObject(y.C0(new FileInputStream(new File(z5, str))));
            } catch (Exception unused) {
                m(str);
            }
        }
        return null;
    }

    public static List T(List list) {
        return list instanceof J ? ((J) list).K() : list instanceof C3569b0 ? ((C3569b0) list).f() : list instanceof RandomAccess ? new Z(list) : new C3569b0(list);
    }

    public static final void U(String str, JSONArray jSONArray, ya.s sVar) {
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, jSONArray.toString());
            JSONObject a02 = y.a0();
            if (a02 != null) {
                Iterator<String> keys = a02.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, a02.get(next));
                }
            }
            String str2 = ya.v.f58450j;
            C4415t.l(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{ya.o.b()}, 1)), jSONObject, sVar).d();
        } catch (JSONException unused) {
        }
    }

    public static final void V(View view, m4.f fVar) {
        Intrinsics.d(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, fVar);
    }

    public static void Y(Sh.f binaryMessenger, final C4318w c4318w) {
        Sh.n gVar;
        C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (c4318w == null || (c2 = c4318w.f51963a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        X x10 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.instance", nVar, obj, 3);
        if (c4318w != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.P
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    switch (i10) {
                        case 0:
                            AbstractC4274Q abstractC4274Q = c4318w;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((C4318w) abstractC4274Q).f51963a.f5825c).a(((Long) obj3).longValue(), (C4316v) ((C4318w) abstractC4274Q).f51963a.f5828f);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4274Q abstractC4274Q2 = c4318w;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C4316v c4316v = (C4316v) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            try {
                                ((C4318w) abstractC4274Q2).getClass();
                                try {
                                    String[] list2 = c4316v.f52069a.list(str);
                                    J11 = kotlin.collections.o.h(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e10) {
                                    throw new RuntimeException(e10.getMessage());
                                }
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        default:
                            AbstractC4274Q abstractC4274Q3 = c4318w;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj6 = list3.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C4316v c4316v2 = (C4316v) obj6;
                            Object obj7 = list3.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            try {
                                ((C4318w) abstractC4274Q3).getClass();
                                J12 = kotlin.collections.o.h(((Mh.d) c4316v2.f52070b.f2418a).b(str2));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.list", nVar, obj, 3);
        if (c4318w != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: mi.P
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    switch (i11) {
                        case 0:
                            AbstractC4274Q abstractC4274Q = c4318w;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((C4318w) abstractC4274Q).f51963a.f5825c).a(((Long) obj3).longValue(), (C4316v) ((C4318w) abstractC4274Q).f51963a.f5828f);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4274Q abstractC4274Q2 = c4318w;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C4316v c4316v = (C4316v) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            try {
                                ((C4318w) abstractC4274Q2).getClass();
                                try {
                                    String[] list2 = c4316v.f52069a.list(str);
                                    J11 = kotlin.collections.o.h(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e10) {
                                    throw new RuntimeException(e10.getMessage());
                                }
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        default:
                            AbstractC4274Q abstractC4274Q3 = c4318w;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj6 = list3.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C4316v c4316v2 = (C4316v) obj6;
                            Object obj7 = list3.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            try {
                                ((C4318w) abstractC4274Q3).getClass();
                                J12 = kotlin.collections.o.h(((Mh.d) c4316v2.f52070b.f2418a).b(str2));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.getAssetFilePathByName", nVar, obj, 3);
        if (c4318w == null) {
            x12.q(null);
        } else {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: mi.P
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    switch (i12) {
                        case 0:
                            AbstractC4274Q abstractC4274Q = c4318w;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((C4318w) abstractC4274Q).f51963a.f5825c).a(((Long) obj3).longValue(), (C4316v) ((C4318w) abstractC4274Q).f51963a.f5828f);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4274Q abstractC4274Q2 = c4318w;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C4316v c4316v = (C4316v) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            try {
                                ((C4318w) abstractC4274Q2).getClass();
                                try {
                                    String[] list2 = c4316v.f52069a.list(str);
                                    J11 = kotlin.collections.o.h(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e10) {
                                    throw new RuntimeException(e10.getMessage());
                                }
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        default:
                            AbstractC4274Q abstractC4274Q3 = c4318w;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj6 = list3.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C4316v c4316v2 = (C4316v) obj6;
                            Object obj7 = list3.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            try {
                                ((C4318w) abstractC4274Q3).getClass();
                                J12 = kotlin.collections.o.h(((Mh.d) c4316v2.f52070b.f2418a).b(str2));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                    }
                }
            });
        }
    }

    public static void Z(Sh.f binaryMessenger, final T0 t02) {
        Sh.n gVar;
        C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (t02 == null || (c2 = t02.f52055a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        X x10 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDomStorageEnabled", nVar, obj, 3);
        if (t02 != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i10) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptCanOpenWindowsAutomatically", nVar, obj, 3);
        if (t02 != null) {
            final int i11 = 15;
            x11.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i11) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportMultipleWindows", nVar, obj, 3);
        if (t02 != null) {
            final int i12 = 16;
            x12.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i12) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptEnabled", nVar, obj, 3);
        if (t02 != null) {
            final int i13 = 1;
            x13.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i13) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUserAgentString", nVar, obj, 3);
        if (t02 != null) {
            final int i14 = 2;
            x14.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i14) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMediaPlaybackRequiresUserGesture", nVar, obj, 3);
        if (t02 != null) {
            final int i15 = 3;
            x15.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i15) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportZoom", nVar, obj, 3);
        if (t02 != null) {
            final int i16 = 4;
            x16.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i16) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        X x17 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setLoadWithOverviewMode", nVar, obj, 3);
        if (t02 != null) {
            final int i17 = 5;
            x17.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i17) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        X x18 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUseWideViewPort", nVar, obj, 3);
        if (t02 != null) {
            final int i18 = 6;
            x18.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i18) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x18.q(null);
        }
        X x19 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDisplayZoomControls", nVar, obj, 3);
        if (t02 != null) {
            final int i19 = 7;
            x19.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i19) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x19.q(null);
        }
        X x20 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setBuiltInZoomControls", nVar, obj, 3);
        if (t02 != null) {
            final int i20 = 8;
            x20.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i20) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x20.q(null);
        }
        X x21 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowFileAccess", nVar, obj, 3);
        if (t02 != null) {
            final int i21 = 9;
            x21.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i21) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x21.q(null);
        }
        X x22 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowContentAccess", nVar, obj, 3);
        if (t02 != null) {
            final int i22 = 10;
            x22.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i22) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x22.q(null);
        }
        X x23 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setGeolocationEnabled", nVar, obj, 3);
        if (t02 != null) {
            final int i23 = 11;
            x23.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i23) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x23.q(null);
        }
        X x24 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setTextZoom", nVar, obj, 3);
        if (t02 != null) {
            final int i24 = 12;
            x24.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i24) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x24.q(null);
        }
        X x25 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.getUserAgentString", nVar, obj, 3);
        if (t02 != null) {
            final int i25 = 13;
            x25.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i25) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        } else {
            x25.q(null);
        }
        X x26 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMixedContentMode", nVar, obj, 3);
        if (t02 == null) {
            x26.q(null);
        } else {
            final int i26 = 14;
            x26.q(new Sh.b() { // from class: mi.o0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    switch (i26) {
                        case 0:
                            AbstractC4306p0 abstractC4306p0 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                ((T0) abstractC4306p0).getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4306p0 abstractC4306p02 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                ((T0) abstractC4306p02).getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4306p0 abstractC4306p03 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                ((T0) abstractC4306p03).getClass();
                                webSettings3.setUserAgentString(str);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4306p0 abstractC4306p04 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((T0) abstractC4306p04).getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4306p0 abstractC4306p05 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((T0) abstractC4306p05).getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4306p0 abstractC4306p06 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((T0) abstractC4306p06).getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4306p0 abstractC4306p07 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                ((T0) abstractC4306p07).getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4306p0 abstractC4306p08 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                ((T0) abstractC4306p08).getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4306p0 abstractC4306p09 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                ((T0) abstractC4306p09).getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4306p0 abstractC4306p010 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                ((T0) abstractC4306p010).getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4306p0 abstractC4306p011 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                ((T0) abstractC4306p011).getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                J20 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4306p0 abstractC4306p012 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                ((T0) abstractC4306p012).getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4306p0 abstractC4306p013 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                ((T0) abstractC4306p013).getClass();
                                webSettings13.setTextZoom((int) longValue);
                                J22 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4306p0 abstractC4306p014 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                ((T0) abstractC4306p014).getClass();
                                J23 = kotlin.collections.o.h(webSettings14.getUserAgentString());
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4306p0 abstractC4306p015 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC4260C enumC4260C = (EnumC4260C) obj30;
                            try {
                                ((T0) abstractC4306p015).getClass();
                                int ordinal = enumC4260C.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4306p0 abstractC4306p016 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                ((T0) abstractC4306p016).getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        default:
                            AbstractC4306p0 abstractC4306p017 = t02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                ((T0) abstractC4306p017).getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                    }
                }
            });
        }
    }

    public static void a(byte b7, byte b8, byte b10, byte b11, char[] cArr, int i10) {
        if (!K(b8)) {
            if ((((b8 + 112) + (b7 << 28)) >> 30) == 0 && !K(b10) && !K(b11)) {
                int i11 = ((b7 & 7) << 18) | ((b8 & 63) << 12) | ((b10 & 63) << 6) | (b11 & 63);
                cArr[i10] = (char) ((i11 >>> 10) + 55232);
                cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
                return;
            }
        }
        throw F.a();
    }

    public static boolean a0(String str) {
        return str == null || str.isEmpty();
    }

    public static void b(byte b7, byte b8, char[] cArr, int i10) {
        if (b7 < -62 || K(b8)) {
            throw F.a();
        }
        cArr[i10] = (char) (((b7 & 31) << 6) | (b8 & 63));
    }

    public static AbstractList b0(List list, gd.e eVar) {
        return list instanceof RandomAccess ? new d0(list, eVar) : new e0(list, eVar);
    }

    public static void c(byte b7, byte b8, byte b10, char[] cArr, int i10) {
        if (K(b8) || ((b7 == -32 && b8 < -96) || ((b7 == -19 && b8 >= -96) || K(b10)))) {
            throw F.a();
        }
        cArr[i10] = (char) (((b7 & 15) << 12) | ((b8 & 63) << 6) | (b10 & 63));
    }

    public static String c0(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static final Object d(C4881q c4881q, C0442x c0442x) {
        if (!c4881q.l()) {
            C3056n c3056n = new C3056n(1, Bj.g.intercepted(c0442x));
            c3056n.s();
            c4881q.b(ExecutorC4542a.f53609a, new C0318x(c3056n, 2));
            Object r5 = c3056n.r();
            Bj.h.getCOROUTINE_SUSPENDED();
            return r5;
        }
        Exception i10 = c4881q.i();
        if (i10 != null) {
            throw i10;
        }
        if (!c4881q.f55170d) {
            return c4881q.j();
        }
        throw new CancellationException("Task " + c4881q + " was cancelled normally.");
    }

    public static List d0(Throwable th2) {
        if (th2 instanceof Xh.g) {
            Xh.g gVar = (Xh.g) th2;
            return CollectionsKt.listOf(gVar.getF18370a(), gVar.getF18371b(), null);
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    public static void e(int i10, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC5184a.a(i10, c0(str));
            return;
        }
        String c0 = c0(str);
        try {
            if (f560e == null) {
                f560e = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f560e.invoke(null, Long.valueOf(f558c), c0, Integer.valueOf(i10));
        } catch (Exception e10) {
            F(e10);
        }
    }

    public static final void e0(String str, String str2) {
        File z5 = z();
        if (z5 == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(z5, str));
            byte[] bytes = str2.getBytes(kotlin.text.a.f50919a);
            Intrinsics.c(bytes, "(this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    public static final Bundle f(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.f50799a;
            Object obj = pair.f50800b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final long g(long j10, bl.c sourceUnit, bl.c targetUnit) {
        Intrinsics.d(sourceUnit, "sourceUnit");
        Intrinsics.d(targetUnit, "targetUnit");
        return targetUnit.f23227a.convert(j10, sourceUnit.f23227a);
    }

    public static final long h(long j10, bl.c sourceUnit, bl.c targetUnit) {
        Intrinsics.d(sourceUnit, "sourceUnit");
        Intrinsics.d(targetUnit, "targetUnit");
        return targetUnit.f23227a.convert(j10, sourceUnit.f23227a);
    }

    public static final long i(long j10, bl.c unit) {
        long j11;
        Intrinsics.d(unit, "unit");
        int ordinal = unit.ordinal();
        if (ordinal == 2) {
            j11 = 1;
        } else if (ordinal == 3) {
            j11 = 1000;
        } else if (ordinal == 4) {
            j11 = 60000;
        } else if (ordinal == 5) {
            j11 = 3600000;
        } else {
            if (ordinal != 6) {
                throw new IllegalStateException(("Wrong unit for millisMultiplier: " + unit).toString());
            }
            j11 = 86400000;
        }
        if (j10 == 0) {
            return 0L;
        }
        if (j10 == 1) {
            if (j11 <= 4611686018427387903L) {
                return j11;
            }
        } else if (j11 != 1) {
            int numberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j10)) - Long.numberOfLeadingZeros(j11);
            if (numberOfLeadingZeros < 63) {
                return j10 * j11;
            }
            if (numberOfLeadingZeros <= 63) {
                long j12 = j10 * j11;
                if (j12 <= 4611686018427387903L) {
                    return j12;
                }
            }
        } else if (j10 <= 4611686018427387903L) {
            return j10;
        }
        return 4611686018427387903L;
    }

    public static final long j(InputStream inputStream, OutputStream outputStream) {
        Intrinsics.d(inputStream, "<this>");
        byte[] bArr = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
        int read = inputStream.read(bArr);
        long j10 = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j10 += read;
            read = inputStream.read(bArr);
        }
        return j10;
    }

    public static Gl.F k(String str, Gl.w wVar) {
        Intrinsics.d(str, "<this>");
        Charset charset = kotlin.text.a.f50919a;
        if (wVar != null) {
            Pattern pattern = Gl.w.f5991d;
            Charset a2 = wVar.a(null);
            if (a2 == null) {
                wVar = I.s1(wVar + "; charset=utf-8");
            } else {
                charset = a2;
            }
        }
        byte[] bytes = str.getBytes(charset);
        Intrinsics.c(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        Hl.b.c(bytes.length, 0, length);
        return new Gl.F(wVar, length, bytes);
    }

    public static boolean l(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length != objArr2.length) {
                return false;
            }
            Iterable K5 = ArraysKt.K(objArr);
            if ((K5 instanceof Collection) && ((Collection) K5).isEmpty()) {
                return true;
            }
            Iterator it = K5.iterator();
            while (((Qj.f) it).f12962c) {
                int nextInt = ((x) it).nextInt();
                if (!l(objArr[nextInt], objArr2[nextInt])) {
                    return false;
                }
            }
            return true;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() != list2.size()) {
                return false;
            }
            Iterable N4 = CollectionsKt.N((Collection) obj);
            if ((N4 instanceof Collection) && ((Collection) N4).isEmpty()) {
                return true;
            }
            Iterator it2 = N4.iterator();
            while (((Qj.f) it2).f12962c) {
                int nextInt2 = ((x) it2).nextInt();
                if (!l(list.get(nextInt2), list2.get(nextInt2))) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return Intrinsics.areEqual(obj, obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() != map2.size()) {
            return false;
        }
        if (map.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !l(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static final void m(String str) {
        File z5 = z();
        if (z5 == null || str == null) {
            return;
        }
        new File(z5, str).delete();
    }

    public static void n(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i10 = 0;
            if (!it.hasNext()) {
                Iterator it2 = hashMap.values().iterator();
                while (it2.hasNext()) {
                    for (Id.h hVar : (Set) it2.next()) {
                        for (Id.j jVar : hVar.f7894a.f7878c) {
                            if (jVar.f7901c == 0) {
                                Set<Id.h> set = (Set) hashMap.get(new Id.i(jVar.f7899a, jVar.f7900b == 2));
                                if (set != null) {
                                    for (Id.h hVar2 : set) {
                                        hVar.f7895b.add(hVar2);
                                        hVar2.f7896c.add(hVar);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = hashMap.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    Id.h hVar3 = (Id.h) it4.next();
                    if (hVar3.f7896c.isEmpty()) {
                        hashSet2.add(hVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    Id.h hVar4 = (Id.h) hashSet2.iterator().next();
                    hashSet2.remove(hVar4);
                    i10++;
                    Iterator it5 = hVar4.f7895b.iterator();
                    while (it5.hasNext()) {
                        Id.h hVar5 = (Id.h) it5.next();
                        hVar5.f7896c.remove(hVar4);
                        if (hVar5.f7896c.isEmpty()) {
                            hashSet2.add(hVar5);
                        }
                    }
                }
                if (i10 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it6 = hashSet.iterator();
                while (it6.hasNext()) {
                    Id.h hVar6 = (Id.h) it6.next();
                    if (!hVar6.f7896c.isEmpty() && !hVar6.f7895b.isEmpty()) {
                        arrayList2.add(hVar6.f7894a);
                    }
                }
                throw new Id.k(arrayList2);
            }
            Id.b bVar = (Id.b) it.next();
            Id.h hVar7 = new Id.h(bVar);
            for (Id.t tVar : bVar.f7877b) {
                boolean z5 = bVar.f7880e == 0;
                Id.i iVar = new Id.i(tVar, !z5);
                if (!hashMap.containsKey(iVar)) {
                    hashMap.put(iVar, new HashSet());
                }
                Set set2 = (Set) hashMap.get(iVar);
                if (!set2.isEmpty() && z5) {
                    throw new IllegalArgumentException("Multiple components provide " + tVar + ".");
                }
                set2.add(hVar7);
            }
        }
    }

    public static final Object o(InterfaceC1445h interfaceC1445h, Function2 function2, Continuation continuation) {
        return interfaceC1445h.a(new C3253c(function2, null, 1), continuation);
    }

    public static void p(int i10, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC5184a.b(i10, c0(str));
            return;
        }
        String c0 = c0(str);
        try {
            if (f561f == null) {
                f561f = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f561f.invoke(null, Long.valueOf(f558c), c0, Integer.valueOf(i10));
        } catch (Exception e10) {
            F(e10);
        }
    }

    public static final m4.f q(View view) {
        Intrinsics.d(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            m4.f fVar = tag instanceof m4.f ? (m4.f) tag : null;
            if (fVar != null) {
                return fVar;
            }
            Object y6 = Zl.b.y(view);
            view = y6 instanceof View ? (View) y6 : null;
        }
        return null;
    }

    public static final InterfaceC0848d r(Annotation annotation) {
        Intrinsics.d(annotation, "<this>");
        Class<? extends Annotation> annotationType = annotation.annotationType();
        Intrinsics.c(annotationType, "annotationType(...)");
        return D(annotationType);
    }

    public static String s(Context context) {
        if (za.j.f59115e == null) {
            synchronized (za.j.f59114d) {
                try {
                    if (za.j.f59115e == null) {
                        String string = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null);
                        za.j.f59115e = string;
                        if (string == null) {
                            UUID randomUUID = UUID.randomUUID();
                            Intrinsics.c(randomUUID, "randomUUID()");
                            za.j.f59115e = Intrinsics.j(randomUUID, "XZ");
                            context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", za.j.f59115e).apply();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        String str = za.j.f59115e;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public static synchronized AudioManager t(Context context) {
        synchronized (k.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    f556a = null;
                }
                AudioManager audioManager = f556a;
                if (audioManager != null) {
                    return audioManager;
                }
                Looper myLooper = Looper.myLooper();
                if (myLooper != null && myLooper != Looper.getMainLooper()) {
                    C0213f c0213f = new C0213f();
                    AbstractC0209b.e().execute(new j(0, applicationContext, c0213f));
                    c0213f.b();
                    AudioManager audioManager2 = f556a;
                    audioManager2.getClass();
                    return audioManager2;
                }
                AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
                f556a = audioManager3;
                audioManager3.getClass();
                return audioManager3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Sh.n u() {
        return (Sh.n) U.f55598c.getValue();
    }

    public static final Aj.k v(H h6, boolean z5, Cj.c cVar) {
        O o3 = (O) cVar.getContext().get(O.f22386b);
        Aj.k kVar = o3 != null ? o3.f22387a : null;
        if (h6.inCompatibilityMode()) {
            return kVar != null ? h6.getQueryContext().plus(kVar) : z5 ? h6.getTransactionContext$room_runtime() : h6.getQueryContext();
        }
        Aj.k queryContext = h6.getQueryContext();
        if (kVar == null) {
            kVar = Aj.l.f841a;
        }
        return queryContext.plus(kVar);
    }

    public static final String w() {
        HashSet hashSet = ya.o.f58431a;
        return String.format("m.%s", Arrays.copyOf(new Object[]{ya.o.f58444p}, 1));
    }

    public static Set x() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final String y() {
        HashSet hashSet = ya.o.f58431a;
        return String.format("m.%s", Arrays.copyOf(new Object[]{ya.o.f58443o}, 1));
    }

    public static final File z() {
        File file = new File(ya.o.a().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public abstract int E();

    public abstract boolean G();

    public abstract boolean L();

    public abstract void W(boolean z5);

    public abstract void X(boolean z5);
}
