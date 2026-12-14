package com.shakebugs.shake.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class r4 {

    /* renamed from: a, reason: collision with root package name */
    public static final r4 f41023a = new r4();

    private r4() {
    }

    public static final int b(Context context) {
        Intrinsics.d(context, "context");
        int a2 = f41023a.a(context);
        if (a2 == 0) {
            return 0;
        }
        int i10 = 1;
        if (a2 != 1) {
            i10 = 2;
            if (a2 != 2) {
                return 3;
            }
        }
        return i10;
    }

    public static final boolean c(Context context) {
        if (context == null) {
            return false;
        }
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        return activeNetworkInfo != null && (activeNetworkInfo.getType() == 1 || activeNetworkInfo.getType() == 0);
    }

    public static final void d(Context context) {
        Intrinsics.d(context, "context");
        context.registerReceiver(new m4(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public final int a(Context context) {
        Intrinsics.d(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return 0;
        }
        if (activeNetworkInfo.getType() == 1) {
            return 1;
        }
        return activeNetworkInfo.getType() == 0 ? 2 : 0;
    }

    public static final Map a(Map headers) {
        Intrinsics.d(headers, "headers");
        HashMap hashMap = new HashMap();
        for (String str : headers.keySet()) {
            hashMap.put(str, f41023a.a((List) headers.get(str)));
        }
        return hashMap;
    }

    private final String a(List list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
                sb2.append(',');
            }
            sb2.deleteCharAt(sb2.length() - 1);
            String sb3 = sb2.toString();
            Intrinsics.c(sb3, "sb.toString()");
            return sb3;
        }
        return "";
    }

    public final Gl.x a(File file) {
        Intrinsics.d(file, "file");
        String b7 = C2723b2.b(file);
        if (b7 == null) {
            b7 = "application/octet-stream";
        }
        String name = file.getName();
        Pattern pattern = Gl.w.f5991d;
        Gl.E e10 = new Gl.E(androidx.room.I.s1(b7), file);
        StringBuilder m = j0.f.m("form-data; name=");
        Gl.w wVar = Gl.y.f5998e;
        Qb.a.d(m, "file");
        if (name != null) {
            m.append("; filename=");
            Qb.a.d(m, name);
        }
        String sb2 = m.toString();
        Intrinsics.c(sb2, "StringBuilder().apply(builderAction).toString()");
        Gl.q qVar = new Gl.q(0);
        qVar.c("Content-Disposition", sb2);
        Gl.r d7 = qVar.d();
        if (d7.f("Content-Type") == null) {
            if (d7.f("Content-Length") == null) {
                return new Gl.x(d7, e10);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        throw new IllegalArgumentException("Unexpected header: Content-Type");
    }
}
