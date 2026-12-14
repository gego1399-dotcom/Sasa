package Ld;

import Rd.C0800f0;
import Rd.C0802g0;
import Rd.J0;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f9828a = new d();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> emptyList;
        int collectionSizeOrDefault;
        Intrinsics.d(context, "context");
        int i10 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (emptyList = activityManager.getRunningAppProcesses()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        ArrayList H4 = CollectionsKt.H(emptyList);
        ArrayList arrayList = new ArrayList();
        Iterator it = H4.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((ActivityManager.RunningAppProcessInfo) next).uid == i10) {
                arrayList.add(next);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) it2.next();
            C0800f0 c0800f0 = new C0800f0();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                throw new NullPointerException("Null processName");
            }
            c0800f0.f14147a = str2;
            c0800f0.f14148b = runningAppProcessInfo.pid;
            byte b7 = (byte) (c0800f0.f14151e | 1);
            c0800f0.f14149c = runningAppProcessInfo.importance;
            c0800f0.f14151e = (byte) (b7 | 2);
            c0800f0.f14150d = Intrinsics.areEqual(str2, str);
            c0800f0.f14151e = (byte) (c0800f0.f14151e | 4);
            arrayList2.add(c0800f0.a());
        }
        return arrayList2;
    }

    public final J0 b(Context context) {
        Object obj;
        String processName;
        Intrinsics.d(context, "context");
        int myPid = Process.myPid();
        Iterator it = a(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C0802g0) ((J0) obj)).f14161b == myPid) {
                break;
            }
        }
        J0 j02 = (J0) obj;
        if (j02 != null) {
            return j02;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 33) {
            processName = Process.myProcessName();
            Intrinsics.checkNotNull(processName);
        } else if (i10 < 28 || (processName = Application.getProcessName()) == null) {
            processName = "";
        }
        int i11 = (12 & 4) != 0 ? 0 : 0;
        Intrinsics.d(processName, "processName");
        C0800f0 c0800f0 = new C0800f0();
        c0800f0.f14147a = processName;
        c0800f0.f14148b = myPid;
        byte b7 = (byte) (c0800f0.f14151e | 1);
        c0800f0.f14149c = i11;
        c0800f0.f14150d = false;
        c0800f0.f14151e = (byte) (((byte) (b7 | 2)) | 4);
        return c0800f0.a();
    }
}
