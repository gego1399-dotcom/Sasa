package Eg;

import A.B;
import Bd.o;
import C2.AbstractC0209b;
import C2.N;
import C2.P;
import Em.X;
import Gl.C;
import I2.a0;
import Je.c;
import L6.E;
import R6.p;
import Rh.J;
import T2.k;
import T2.l;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import bh.f;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.agconnect.core.ServiceDiscovery;
import com.shakebugs.shake.ShakeScreen;
import com.shakebugs.shake.report.ShakeFile;
import h2.InterfaceC3543i;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import jb.j;
import jb.m;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import lb.C4149a;
import nc.C4421w;
import rb.e;
import wj.InterfaceC5121a;
import xf.InterfaceC5202a;
import yf.d;

/* loaded from: classes.dex */
public final class b implements k, f, InterfaceC3543i {

    /* renamed from: a, reason: collision with root package name */
    public Context f4282a;

    public /* synthetic */ b(Context context, short s6) {
        this.f4282a = context;
    }

    public static ArrayList f(List list) {
        int collectionSizeOrDefault;
        if (list == null) {
            return null;
        }
        List<HashMap> list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (HashMap hashMap : list2) {
            Object obj = hashMap.get("path");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = hashMap.get("name");
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(new ShakeFile(AbstractC2083t.H((String) obj2), (String) obj));
        }
        return arrayList;
    }

    public static ShakeScreen g(String str) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -577681204) {
                if (hashCode != 3052376) {
                    if (hashCode == 3208415 && str.equals("home")) {
                        return ShakeScreen.HOME;
                    }
                } else if (str.equals("chat")) {
                    return ShakeScreen.CHAT;
                }
            } else if (str.equals("newTicket")) {
                return ShakeScreen.NEW;
            }
        }
        return ShakeScreen.NEW;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int k(androidx.media3.common.b r5) {
        /*
            java.lang.String r0 = r5.n
            r1 = 0
            if (r0 == 0) goto L7f
            boolean r0 = z2.E.m(r0)
            if (r0 != 0) goto Ld
            goto L7f
        Ld:
            java.lang.String r5 = r5.n
            java.lang.String r0 = C2.P.f2293a
            r5.getClass()
            int r0 = r5.hashCode()
            r2 = 4
            r3 = 1
            r4 = -1
            switch(r0) {
                case -1487656890: goto L61;
                case -1487464693: goto L56;
                case -1487464690: goto L4b;
                case -1487394660: goto L40;
                case -1487018032: goto L35;
                case -879272239: goto L2a;
                case -879258763: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L6b
        L1f:
            java.lang.String r0 = "image/png"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L28
            goto L6b
        L28:
            r4 = 6
            goto L6b
        L2a:
            java.lang.String r0 = "image/bmp"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L33
            goto L6b
        L33:
            r4 = 5
            goto L6b
        L35:
            java.lang.String r0 = "image/webp"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L3e
            goto L6b
        L3e:
            r4 = r2
            goto L6b
        L40:
            java.lang.String r0 = "image/jpeg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L49
            goto L6b
        L49:
            r4 = 3
            goto L6b
        L4b:
            java.lang.String r0 = "image/heif"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L54
            goto L6b
        L54:
            r4 = 2
            goto L6b
        L56:
            java.lang.String r0 = "image/heic"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L5f
            goto L6b
        L5f:
            r4 = r3
            goto L6b
        L61:
            java.lang.String r0 = "image/avif"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L6a
            goto L6b
        L6a:
            r4 = r1
        L6b:
            switch(r4) {
                case 0: goto L6f;
                case 1: goto L75;
                case 2: goto L75;
                case 3: goto L75;
                case 4: goto L75;
                case 5: goto L75;
                case 6: goto L75;
                default: goto L6e;
            }
        L6e:
            goto L7a
        L6f:
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r5 < r0) goto L7a
        L75:
            int r5 = I2.AbstractC0483a.f(r2, r1, r1, r1)
            return r5
        L7a:
            int r5 = I2.AbstractC0483a.f(r3, r1, r1, r1)
            return r5
        L7f:
            int r5 = I2.AbstractC0483a.f(r1, r1, r1, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Eg.b.k(androidx.media3.common.b):int");
    }

    @Override // T2.k
    public l a(A8.a aVar) {
        Context context;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 31 && ((context = this.f4282a) == null || i10 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new E(26).a(aVar);
        }
        int i11 = z2.E.i(((androidx.media3.common.b) aVar.f693e).n);
        AbstractC0209b.f("Creating an asynchronous MediaCodec adapter for track type " + P.H(i11));
        p pVar = new p(i11);
        pVar.p();
        return pVar.a(aVar);
    }

    @Override // h2.InterfaceC3543i
    public void b(za.f fVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new N("EmojiCompatInitializer", 1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new a0(this, fVar, threadPoolExecutor, 9));
    }

    public ArrayList c() {
        StringBuilder sb2;
        String sb3;
        String concat;
        ArrayList arrayList = new ArrayList();
        Context context = this.f4282a;
        PackageManager packageManager = context.getPackageManager();
        Bundle bundle = null;
        if (packageManager != null) {
            try {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ServiceDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.e("AGC_Registrar", "Can not found ServiceDiscovery service.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.e("AGC_Registrar", "get ServiceDiscovery exception." + e10.getLocalizedMessage());
            }
        }
        if (bundle != null) {
            HashMap hashMap = new HashMap(10);
            for (String str : bundle.keySet()) {
                if ("com.huawei.agconnect.core.ServiceRegistrar".equals(bundle.getString(str))) {
                    String[] split = str.split(":");
                    if (split.length == 2) {
                        try {
                            hashMap.put(split[0], Integer.valueOf(split[1]));
                        } catch (NumberFormatException e11) {
                            concat = "registrar configuration format error:" + e11.getMessage();
                        }
                    } else if (split.length == 1) {
                        hashMap.put(split[0], 1000);
                    } else {
                        concat = "registrar configuration error, ".concat(str);
                        Log.e("AGC_Registrar", concat);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList2, new d());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getKey());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            try {
                Class<?> cls = Class.forName(str2);
                if (InterfaceC5202a.class.isAssignableFrom(cls)) {
                    B.u(Class.forName(str2).newInstance());
                } else {
                    Log.e("AGC_Registrar", cls + " must extends from ServiceRegistrar.");
                }
            } catch (ClassNotFoundException e12) {
                sb3 = "Can not found service class, " + e12.getMessage();
                Log.e("AGC_Registrar", sb3);
            } catch (IllegalAccessException e13) {
                e = e13;
                sb2 = new StringBuilder("instantiate service class exception ");
                sb2.append(e.getLocalizedMessage());
                sb3 = sb2.toString();
                Log.e("AGC_Registrar", sb3);
            } catch (InstantiationException e14) {
                e = e14;
                sb2 = new StringBuilder("instantiate service class exception ");
                sb2.append(e.getLocalizedMessage());
                sb3 = sb2.toString();
                Log.e("AGC_Registrar", sb3);
            }
        }
        arrayList3.size();
        return arrayList3;
    }

    public j d() {
        Context context = this.f4282a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        j jVar = new j();
        jVar.f50000a = C4149a.a(m.f50008a);
        c cVar = new c(2, context);
        jVar.f50001b = cVar;
        boolean z5 = false;
        jVar.f50002c = C4149a.a(new J(24, cVar, new Zg.a(27, cVar), z5));
        c cVar2 = jVar.f50001b;
        jVar.f50003d = new e(cVar2, 1);
        InterfaceC5121a a2 = C4149a.a(new J(29, jVar.f50003d, C4149a.a(new e(cVar2, 0)), z5));
        jVar.f50004e = a2;
        C4421w c4421w = new C4421w(8);
        c cVar3 = jVar.f50001b;
        o oVar = new o(cVar3, a2, c4421w, 24);
        InterfaceC5121a interfaceC5121a = jVar.f50000a;
        InterfaceC5121a interfaceC5121a2 = jVar.f50002c;
        jVar.f50005f = C4149a.a(new o(new C(interfaceC5121a, interfaceC5121a2, oVar, a2, a2, 9), new Ud.c(cVar3, interfaceC5121a2, a2, oVar, interfaceC5121a, a2, a2, 7), new X(interfaceC5121a, a2, oVar, a2, 14), 21));
        return jVar;
    }

    public void e() {
        this.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().clear().apply();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v2 int, still in use, count: 2, list:
          (r8v2 int) from 0x0034: IF  (r8v2 int) < (100 int)  -> B:9:0x0039 A[HIDDEN]
          (r8v2 int) from 0x0039: PHI (r8v1 int) = (r8v2 int) binds: [B:8:0x0034] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00eb A[Catch: IOException -> 0x012e, TRY_LEAVE, TryCatch #1 {IOException -> 0x012e, blocks: (B:10:0x0039, B:16:0x005b, B:18:0x006c, B:20:0x007d, B:24:0x008a, B:29:0x00ae, B:34:0x00e2, B:38:0x00eb, B:41:0x0129, B:46:0x0116, B:47:0x00cf, B:48:0x00d5, B:50:0x00d9, B:52:0x00dd, B:56:0x009b, B:58:0x00a3, B:59:0x00a9, B:40:0x0107), top: B:9:0x0039, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String h(java.lang.String r20, java.lang.Double r21, java.lang.Double r22, int r23) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Eg.b.h(java.lang.String, java.lang.Double, java.lang.Double, int):java.lang.String");
    }

    public File i(Bitmap bitmap, Double d7, Double d8, int i10, String str) {
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, d7.intValue(), d8.intValue(), false);
        String p10 = Rh.C.p("/scaled_", str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createScaledBitmap.compress(createScaledBitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream);
        File file = new File(this.f4282a.getCacheDir(), p10);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.close();
        return file;
    }

    public void j(String str, String str2, ArrayList arrayList) {
        SharedPreferences.Editor edit = this.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit();
        if (arrayList != null) {
            edit.putStringSet("flutter_image_picker_image_path", new HashSet(arrayList));
        }
        if (str != null) {
            edit.putString("flutter_image_picker_error_code", str);
        }
        if (str2 != null) {
            edit.putString("flutter_image_picker_error_message", str2);
        }
        edit.apply();
    }

    public b(Context context, int i10) {
        switch (i10) {
            case 1:
                context.getClass();
                this.f4282a = context;
                break;
            case 3:
                Intrinsics.d(context, "context");
                this.f4282a = context;
                break;
            case 6:
                this.f4282a = context.getApplicationContext();
                break;
            default:
                Intrinsics.d(context, "context");
                this.f4282a = context;
                break;
        }
    }
}
