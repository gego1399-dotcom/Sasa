package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;

/* renamed from: com.google.android.gms.internal.measurement.q7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2282q7 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f30386a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f30387b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f30388c;

    public C2282q7(ArrayList arrayList) {
        List list = Collections.EMPTY_LIST;
        this.f30386a = new HashMap();
        this.f30387b = new HashMap();
        this.f30388c = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            H7 h72 = (H7) it.next();
            if (TextUtils.isEmpty(h72.c())) {
                Log.w("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                H7 h73 = (H7) this.f30386a.put(h72.c(), h72);
                if (h73 != null) {
                    String canonicalName = h73.getClass().getCanonicalName();
                    String canonicalName2 = h72.getClass().getCanonicalName();
                    throw new IllegalArgumentException(A.B.r(new StringBuilder(String.valueOf(canonicalName).length() + 30 + String.valueOf(canonicalName2).length()), "Cannot override Backend ", canonicalName, " with ", canonicalName2));
                }
            }
        }
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            throw Rh.C.h(it2);
        }
        this.f30388c.addAll(list);
    }

    public final Object a(Uri uri, InterfaceC2272p7 interfaceC2272p7) {
        return interfaceC2272p7.a(b(uri));
    }

    public final i9 b(Uri uri) {
        List list;
        hd.E z5 = hd.J.z();
        hd.E z6 = hd.J.z();
        String encodedFragment = uri.getEncodedFragment();
        if (TextUtils.isEmpty(encodedFragment) || !encodedFragment.startsWith("transform=")) {
            list = hd.l0.f46302e;
        } else {
            String substring = encodedFragment.substring(10);
            gd.r b7 = gd.r.b("+");
            gd.r rVar = new gd.r(b7.f45307c, true, b7.f45305a, b7.f45308d);
            substring.getClass();
            list = hd.J.B(new Yd.a(2, rVar, substring));
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = (String) list.get(i10);
            Matcher matcher = E7.f29650a.matcher(str);
            if (!matcher.matches()) {
                throw new IllegalArgumentException("Invalid fragment spec: ".concat(String.valueOf(str)));
            }
            z6.b(matcher.group(1));
        }
        hd.l0 g8 = z6.g();
        if (g8.f46304d > 0) {
            String str2 = (String) g8.get(0);
            if (this.f30387b.get(str2) != null) {
                throw new ClassCastException();
            }
            String valueOf = String.valueOf(uri);
            throw new C2371z7(A.B.r(new StringBuilder(str2.length() + 40 + valueOf.length()), "Requested transform isn't registered: ", str2, ": ", valueOf));
        }
        hd.J K5 = z5.g().K();
        Gl.C c2 = new Gl.C(3);
        String scheme = uri.getScheme();
        H7 h72 = (H7) this.f30386a.get(scheme);
        if (h72 == null) {
            throw new C2371z7(Rh.C.p("Requested backend isn't registered: ", scheme));
        }
        c2.f5824b = h72;
        c2.f5826d = this.f30388c;
        c2.f5825c = K5;
        c2.f5827e = uri;
        if (!K5.isEmpty()) {
            ArrayList arrayList = new ArrayList(uri.getPathSegments());
            if (!arrayList.isEmpty() && !uri.getPath().endsWith("/")) {
                String str3 = (String) arrayList.get(arrayList.size() - 1);
                ListIterator listIterator = K5.listIterator(K5.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous() != null) {
                        throw new ClassCastException();
                    }
                }
                arrayList.set(arrayList.size() - 1, str3);
                uri = uri.buildUpon().path(TextUtils.join("/", arrayList)).encodedFragment(null).build();
            }
        }
        c2.f5828f = uri;
        return new i9(c2);
    }
}
