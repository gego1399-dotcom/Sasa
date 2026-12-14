package Gl;

import He.C0421b;
import He.C0431l;
import He.V;
import He.j0;
import P4.RunnableC0690i;
import Rd.A0;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.huawei.hms.flutter.map.constants.Param;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import gb.C3365a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kb.C4030e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FileAlreadyExistsException;
import kotlin.io.FileSystemException;
import kotlin.io.NoSuchFileException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mi.C4279c;
import mi.C4283e;
import mi.C4287g;
import mi.C4316v;
import pb.C4578a;
import t6.C4860c;
import wj.InterfaceC5121a;
import zh.C5426c;

/* loaded from: classes.dex */
public final class C implements Je.b, lb.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5823a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5824b;

    /* renamed from: c, reason: collision with root package name */
    public Object f5825c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5826d;

    /* renamed from: e, reason: collision with root package name */
    public Object f5827e;

    /* renamed from: f, reason: collision with root package name */
    public Object f5828f;

    public /* synthetic */ C(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10) {
        this.f5823a = i10;
        this.f5824b = obj;
        this.f5825c = obj2;
        this.f5826d = obj3;
        this.f5827e = obj4;
        this.f5828f = obj5;
    }

    public static C d(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        C c2 = new C(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) c2.f5827e)) {
            try {
                ((ArrayDeque) c2.f5827e).clear();
                String string = ((SharedPreferences) c2.f5824b).getString((String) c2.f5825c, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) c2.f5826d)) {
                    String[] split = string.split((String) c2.f5826d, -1);
                    if (split.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : split) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) c2.f5827e).add(str);
                        }
                    }
                    return c2;
                }
                return c2;
            } finally {
            }
        }
    }

    public static String f(String str) {
        if (str == null || !StringsKt.w1(str, "/", false)) {
            return "*";
        }
        String substring = str.substring(0, StringsKt.E1(str, "/", 0, false, 6));
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static void i(Throwable th2) {
        Log.e("WebChromeClientImpl", th2.getClass().getSimpleName() + ", Message: " + th2.getMessage() + ", Stacktrace: " + Log.getStackTraceString(th2));
    }

    public void a(String name, String value) {
        Intrinsics.d(name, "name");
        Intrinsics.d(value, "value");
        ((q) this.f5826d).a(name, value);
    }

    public D b() {
        Map unmodifiableMap;
        t tVar = (t) this.f5824b;
        if (tVar == null) {
            throw new IllegalStateException("url == null");
        }
        String str = (String) this.f5825c;
        r d7 = ((q) this.f5826d).d();
        G g8 = (G) this.f5827e;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f5828f;
        byte[] bArr = Hl.b.f6703a;
        Intrinsics.d(linkedHashMap, "<this>");
        if (linkedHashMap.isEmpty()) {
            unmodifiableMap = kotlin.collections.t.f50853a;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            Intrinsics.c(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return new D(tVar, str, d7, g8, unmodifiableMap);
    }

    public void c(C0406c cacheControl) {
        Intrinsics.d(cacheControl, "cacheControl");
        String c0406c = cacheControl.toString();
        if (c0406c.length() == 0) {
            ((q) this.f5826d).i("Cache-Control");
        } else {
            h("Cache-Control", c0406c);
        }
    }

    public Sh.n e() {
        if (((C4287g) this.f5826d) == null) {
            this.f5826d = new C4287g(this);
        }
        C4287g c4287g = (C4287g) this.f5826d;
        Intrinsics.checkNotNull(c4287g);
        return c4287g;
    }

    public File g() {
        Context context = (Activity) this.f5825c;
        if (context != null) {
            Intrinsics.checkNotNull(context);
        } else {
            context = (Context) this.f5824b;
        }
        return new File(context.getCacheDir(), "share_plus");
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f5823a) {
            case 1:
                return new V((FirebaseApp) ((Je.c) this.f5824b).f8487b, (ze.d) ((Je.d) this.f5825c).get(), (Ke.l) ((Je.d) this.f5826d).get(), (C0431l) ((Je.d) this.f5827e).get(), (Aj.k) ((Je.d) this.f5828f).get());
            case 2:
                return new Ke.d((j0) ((Je.d) this.f5824b).get(), (ze.d) ((Je.d) this.f5825c).get(), (C0421b) ((Je.d) this.f5826d).get(), (Ke.f) ((Je.d) this.f5827e).get(), (Ke.q) ((Je.d) this.f5828f).get());
            default:
                return new C4578a((Executor) ((InterfaceC5121a) this.f5824b).get(), (C4030e) ((InterfaceC5121a) this.f5825c).get(), (Bd.o) ((Bd.o) this.f5826d).get(), (rb.d) ((InterfaceC5121a) this.f5827e).get(), (sb.c) ((InterfaceC5121a) this.f5828f).get());
        }
    }

    public void h(String str, String value) {
        Intrinsics.d(value, "value");
        q qVar = (q) this.f5826d;
        qVar.getClass();
        Vb.c.h(str);
        Vb.c.j(value, str);
        qVar.i(str);
        qVar.b(str, value);
    }

    public void j(String method, G g8) {
        Intrinsics.d(method, "method");
        if (method.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (g8 == null) {
            if (Intrinsics.areEqual(method, "POST") || Intrinsics.areEqual(method, "PUT") || Intrinsics.areEqual(method, "PATCH") || Intrinsics.areEqual(method, "PROPPATCH") || Intrinsics.areEqual(method, "REPORT")) {
                throw new IllegalArgumentException(A.B.m("method ", method, " must have a request body.").toString());
            }
        } else if (!A0.K(method)) {
            throw new IllegalArgumentException(A.B.m("method ", method, " must not have a request body.").toString());
        }
        this.f5825c = method;
        this.f5827e = g8;
    }

    public void k(Runnable runnable) {
        Context context = (Context) this.f5827e;
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(runnable);
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public void l(C3365a c3365a, gb.h hVar) {
        jb.p pVar = (jb.p) this.f5828f;
        jb.i iVar = (jb.i) this.f5824b;
        String str = (String) this.f5825c;
        gb.f fVar = (gb.f) this.f5827e;
        if (fVar == null) {
            throw new NullPointerException("Null transformer");
        }
        gb.c cVar = (gb.c) this.f5826d;
        pb.b bVar = pVar.f50016c;
        jb.i b7 = iVar.b(c3365a.f45279b);
        C2.G g8 = new C2.G();
        g8.f2271f = new HashMap();
        g8.f2269d = Long.valueOf(pVar.f50014a.a());
        g8.f2270e = Long.valueOf(pVar.f50015b.a());
        g8.f2266a = str;
        g8.f2268c = new jb.l(cVar, (byte[]) fVar.apply(c3365a.f45278a));
        g8.f2267b = null;
        gb.e eVar = c3365a.f45280c;
        if (eVar != null && eVar.a() != null) {
            g8.f2272g = eVar.a();
        }
        C4578a c4578a = (C4578a) bVar;
        c4578a.f53950b.execute(new RunnableC0690i(c4578a, b7, hVar, g8.b(), 3));
    }

    public void m(Map arguments) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList<? extends Parcelable> arrayList3;
        String str;
        String str2;
        io.flutter.plugin.common.a aVar;
        boolean z5;
        Context context = (Context) this.f5824b;
        Intrinsics.d(arguments, "arguments");
        File g8 = g();
        File[] listFiles = g8.listFiles();
        if (g8.exists() && listFiles != null && listFiles.length != 0) {
            for (File file : listFiles) {
                file.delete();
            }
            g8.delete();
        }
        String str3 = (String) arguments.get("text");
        String str4 = (String) arguments.get(Param.URI);
        String str5 = (String) arguments.get("subject");
        String str6 = (String) arguments.get("title");
        List list = (List) arguments.get("paths");
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        List list2 = (List) arguments.get("mimeTypes");
        if (list2 != null) {
            arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof String) {
                    arrayList2.add(obj2);
                }
            }
        } else {
            arrayList2 = null;
        }
        if (arrayList != null) {
            arrayList3 = new ArrayList<>(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File file2 = new File((String) it.next());
                try {
                    String canonicalPath = file2.getCanonicalPath();
                    Intrinsics.checkNotNull(canonicalPath);
                    String canonicalPath2 = g().getCanonicalPath();
                    Intrinsics.c(canonicalPath2, "getCanonicalPath(...)");
                    z5 = kotlin.text.p.m1(canonicalPath, canonicalPath2, false);
                } catch (IOException unused) {
                    z5 = false;
                }
                if (z5) {
                    throw new IOException(A.B.m("Shared file can not be located in '", g().getCanonicalPath(), "'"));
                }
                File g9 = g();
                if (!g9.exists()) {
                    g9.mkdirs();
                }
                File file3 = new File(g9, file2.getName());
                if (!file2.exists()) {
                    throw new NoSuchFileException(file2);
                }
                if (file3.exists() && !file3.delete()) {
                    throw new FileAlreadyExistsException(file2, file3, "Tried to overwrite the destination, but failed to delete it.");
                }
                if (!file2.isDirectory()) {
                    File parentFile = file3.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        try {
                            A2.k.j(fileInputStream, fileOutputStream);
                            Unit unit = Unit.INSTANCE;
                            fileOutputStream.close();
                            fileInputStream.close();
                        } finally {
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            P4.y.A(fileInputStream, th2);
                            throw th3;
                        }
                    }
                } else if (!file3.mkdirs()) {
                    throw new FileSystemException(Cm.l.j(file2, file3, "Failed to create target directory."));
                }
                Context context2 = (Activity) this.f5825c;
                if (context2 != null) {
                    Intrinsics.checkNotNull(context2);
                } else {
                    context2 = context;
                }
                arrayList3.add(F1.e.getUriForFile(context2, (String) ((Lazy) this.f5827e).getValue(), file3));
            }
        } else {
            arrayList3 = null;
        }
        Intent intent = new Intent();
        if (arrayList3 == null) {
            intent.setAction("android.intent.action.SEND");
            intent.setType("text/plain");
            if (str4 != null) {
                str3 = str4;
            }
            intent.putExtra("android.intent.extra.TEXT", str3);
            if (!(str5 == null || StringsKt.G1(str5))) {
                intent.putExtra(ActionBroadcastReceiver.KEY_URL_TITLE, str5);
            }
            if (!(str6 == null || StringsKt.G1(str6))) {
                intent.putExtra("android.intent.extra.TITLE", str6);
            }
        } else {
            if (arrayList3.isEmpty()) {
                throw new IOException("Error sharing files: No files found");
            }
            str = "*/*";
            if (arrayList3.size() == 1) {
                str = arrayList2 == null || arrayList2.isEmpty() ? "*/*" : (String) CollectionsKt.J(arrayList2);
                intent.setAction("android.intent.action.SEND");
                intent.setType(str);
                intent.putExtra("android.intent.extra.STREAM", (Parcelable) CollectionsKt.J(arrayList3));
            } else {
                intent.setAction("android.intent.action.SEND_MULTIPLE");
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    if (arrayList2.size() == 1) {
                        str = (String) CollectionsKt.J(arrayList2);
                    } else {
                        str2 = (String) CollectionsKt.J(arrayList2);
                        int O6 = CollectionsKt.O(arrayList2);
                        if (1 <= O6) {
                            int i10 = 1;
                            while (true) {
                                if (!Intrinsics.areEqual(str2, arrayList2.get(i10))) {
                                    if (!Intrinsics.areEqual(f(str2), f((String) arrayList2.get(i10)))) {
                                        break;
                                    } else {
                                        str2 = f((String) arrayList2.get(i10)).concat("/*");
                                    }
                                }
                                if (i10 == O6) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                        }
                        intent.setType(str2);
                        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList3);
                    }
                }
                str2 = str;
                intent.setType(str2);
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList3);
            }
            if (!(str3 == null || StringsKt.G1(str3))) {
                intent.putExtra("android.intent.extra.TEXT", str3);
            }
            if (!(str5 == null || StringsKt.G1(str5))) {
                intent.putExtra(ActionBroadcastReceiver.KEY_URL_TITLE, str5);
            }
            if (!(str6 == null || StringsKt.G1(str6))) {
                intent.putExtra("android.intent.extra.TITLE", str6);
            }
            intent.addFlags(1);
        }
        Intent createChooser = Intent.createChooser(intent, str6, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) ((Lazy) this.f5828f).getValue()).intValue() | 134217728).getIntentSender());
        if (arrayList3 != null) {
            Context context3 = (Activity) this.f5825c;
            if (context3 != null) {
                Intrinsics.checkNotNull(context3);
            } else {
                context3 = context;
            }
            List<ResolveInfo> queryIntentActivities = context3.getPackageManager().queryIntentActivities(createChooser, 65536);
            Intrinsics.c(queryIntentActivities, "queryIntentActivities(...)");
            Iterator<T> it2 = queryIntentActivities.iterator();
            while (it2.hasNext()) {
                String str7 = ((ResolveInfo) it2.next()).activityInfo.packageName;
                Iterator<T> it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Uri uri = (Uri) it3.next();
                    Context context4 = (Activity) this.f5825c;
                    if (context4 != null) {
                        Intrinsics.checkNotNull(context4);
                    } else {
                        context4 = context;
                    }
                    context4.grantUriPermission(str7, uri, 3);
                }
            }
        }
        Intrinsics.checkNotNull(createChooser);
        Activity activity = (Activity) this.f5825c;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            activity.startActivityForResult(createChooser, 22643);
            return;
        }
        createChooser.addFlags(268435456);
        C5426c c5426c = (C5426c) this.f5826d;
        if (c5426c.f59196b.compareAndSet(false, true) && (aVar = c5426c.f59195a) != null) {
            Intrinsics.checkNotNull(aVar);
            aVar.success("dev.fluttercommunity.plus/share/unavailable");
            c5426c.f59195a = null;
        }
        context.startActivity(createChooser);
    }

    public void n(Class type, Object obj) {
        Intrinsics.d(type, "type");
        if (obj == null) {
            ((LinkedHashMap) this.f5828f).remove(type);
            return;
        }
        if (((LinkedHashMap) this.f5828f).isEmpty()) {
            this.f5828f = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f5828f;
        Object cast = type.cast(obj);
        Intrinsics.checkNotNull(cast);
        linkedHashMap.put(type, cast);
    }

    public void o(String url) {
        Intrinsics.d(url, "url");
        if (kotlin.text.p.m1(url, "ws:", true)) {
            String substring = url.substring(3);
            Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
            url = "http:".concat(substring);
        } else if (kotlin.text.p.m1(url, "wss:", true)) {
            String substring2 = url.substring(4);
            Intrinsics.c(substring2, "this as java.lang.String).substring(startIndex)");
            url = "https:".concat(substring2);
        }
        Intrinsics.d(url, "<this>");
        s sVar = new s();
        sVar.c(null, url);
        this.f5824b = sVar.a();
    }

    public /* synthetic */ C(boolean z5) {
        this.f5823a = 0;
    }

    public C(Context context, C5426c manager) {
        this.f5823a = 10;
        Intrinsics.d(context, "context");
        Intrinsics.d(manager, "manager");
        this.f5824b = context;
        this.f5825c = null;
        this.f5826d = manager;
        this.f5827e = LazyKt.lazy(new i4.q(4, this));
        this.f5828f = LazyKt.lazy(new C4860c(17));
    }

    public C(Sh.f binaryMessenger, Context context, C4316v c4316v) {
        this.f5823a = 8;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        this.f5824b = binaryMessenger;
        this.f5825c = new C4279c(new Zg.a(28, new C4283e(binaryMessenger)));
        this.f5827e = context;
        this.f5828f = c4316v;
    }

    public C(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f5823a = 4;
        this.f5827e = new ArrayDeque();
        this.f5824b = sharedPreferences;
        this.f5825c = "topic_operation_queue";
        this.f5826d = ",";
        this.f5828f = scheduledThreadPoolExecutor;
    }

    public C(int i10) {
        this.f5823a = i10;
        switch (i10) {
            case 3:
                break;
            default:
                this.f5828f = new LinkedHashMap();
                this.f5825c = "GET";
                this.f5826d = new q(0);
                break;
        }
    }
}
