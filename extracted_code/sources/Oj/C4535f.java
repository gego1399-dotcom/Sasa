package oj;

import A2.k;
import Gl.A;
import Gl.C;
import Gl.F;
import Gl.I;
import Gl.InterfaceC0407d;
import Gl.s;
import Gl.t;
import Gl.w;
import com.google.android.gms.internal.measurement.M8;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;

/* renamed from: oj.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4535f extends M8 {

    /* renamed from: h, reason: collision with root package name */
    public static final w f53574h;

    /* renamed from: b, reason: collision with root package name */
    public String f53575b;

    /* renamed from: c, reason: collision with root package name */
    public String f53576c;

    /* renamed from: d, reason: collision with root package name */
    public String f53577d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC0407d f53578e;

    /* renamed from: f, reason: collision with root package name */
    public Map f53579f;

    /* renamed from: g, reason: collision with root package name */
    public I f53580g;

    static {
        Pattern pattern = w.f5991d;
        f53574h = androidx.room.I.s1("text/plain;charset=UTF-8");
    }

    public final void g() {
        String str = this.f53577d;
        String str2 = this.f53576c;
        String str3 = this.f53575b;
        boolean z5 = g.f53582r;
        if (z5) {
            g.f53581q.fine("xhr open " + str3 + ": " + str2);
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Map map = this.f53579f;
        if (map != null) {
            treeMap.putAll(map);
        }
        if ("POST".equals(str3)) {
            treeMap.put("Content-type", new LinkedList(Collections.singletonList("text/plain;charset=UTF-8")));
        }
        treeMap.put("Accept", new LinkedList(Collections.singletonList("*/*")));
        a("requestHeaders", treeMap);
        if (z5) {
            g.f53581q.fine("sending xhr with url " + str2 + " | data " + str);
        }
        C c2 = new C(0);
        for (Map.Entry entry : treeMap.entrySet()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                c2.a((String) entry.getKey(), (String) it.next());
            }
        }
        t url = null;
        F k10 = str != null ? k.k(str, f53574h) : null;
        Intrinsics.d(str2, "<this>");
        try {
            s sVar = new s();
            sVar.c(null, str2);
            url = sVar.a();
        } catch (IllegalArgumentException unused) {
        }
        Intrinsics.d(url, "url");
        c2.f5824b = url;
        c2.j(str3, k10);
        ((A) this.f53578e).b(c2.b()).d(new C4479d(3, this));
    }
}
