package V3;

import a.AbstractC1046a;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import vi.C5066c;

/* loaded from: classes3.dex */
public abstract class E {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f16573i = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f16574a;

    /* renamed from: b, reason: collision with root package name */
    public H f16575b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f16576c;

    /* renamed from: d, reason: collision with root package name */
    public final y.V f16577d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f16578e;

    /* renamed from: f, reason: collision with root package name */
    public int f16579f;

    /* renamed from: g, reason: collision with root package name */
    public String f16580g;

    /* renamed from: h, reason: collision with root package name */
    public Lazy f16581h;

    static {
        new LinkedHashMap();
    }

    public E(Y navigator) {
        Intrinsics.d(navigator, "navigator");
        LinkedHashMap linkedHashMap = Z.f16641b;
        String navigatorName = com.bumptech.glide.d.A(navigator.getClass());
        Intrinsics.d(navigatorName, "navigatorName");
        this.f16574a = navigatorName;
        this.f16576c = new ArrayList();
        this.f16577d = new y.V(0);
        this.f16578e = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r10) {
        /*
            r9 = this;
            r0 = 1
            if (r9 != r10) goto L5
            goto Lb9
        L5:
            r1 = 0
            if (r10 == 0) goto Lba
            boolean r2 = r10 instanceof V3.E
            if (r2 != 0) goto Le
            goto Lba
        Le:
            V3.E r10 = (V3.E) r10
            y.V r2 = r10.f16577d
            java.util.LinkedHashMap r3 = r10.f16578e
            java.util.ArrayList r4 = r10.f16576c
            java.util.ArrayList r5 = r9.f16576c
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            y.V r5 = r9.f16577d
            int r6 = r5.f()
            int r7 = r2.f()
            if (r6 != r7) goto L58
            y.W r6 = new y.W
            r6.<init>(r5)
            al.k r6 = al.m.a2(r6)
            al.a r6 = (al.C1208a) r6
            java.util.Iterator r6 = r6.iterator()
        L37:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L56
            java.lang.Object r7 = r6.next()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.lang.Object r8 = r5.c(r7)
            java.lang.Object r7 = r2.c(r7)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r7)
            if (r7 != 0) goto L37
            goto L58
        L56:
            r2 = r0
            goto L59
        L58:
            r2 = r1
        L59:
            java.util.LinkedHashMap r5 = r9.f16578e
            int r6 = r5.size()
            int r7 = r3.size()
            if (r6 != r7) goto La2
            java.util.Set r5 = r5.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            al.r r5 = kotlin.collections.CollectionsKt.A(r5)
            java.lang.Object r5 = r5.f20093b
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L77:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto La0
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            boolean r7 = r3.containsKey(r7)
            if (r7 == 0) goto La2
            java.lang.Object r7 = r6.getKey()
            java.lang.Object r7 = r3.get(r7)
            java.lang.Object r6 = r6.getValue()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r6 == 0) goto La2
            goto L77
        La0:
            r3 = r0
            goto La3
        La2:
            r3 = r1
        La3:
            int r5 = r9.f16579f
            int r6 = r10.f16579f
            if (r5 != r6) goto Lba
            java.lang.String r5 = r9.f16580g
            java.lang.String r10 = r10.f16580g
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r10)
            if (r10 == 0) goto Lba
            if (r4 == 0) goto Lba
            if (r2 == 0) goto Lba
            if (r3 == 0) goto Lba
        Lb9:
            return r0
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: V3.E.equals(java.lang.Object):boolean");
    }

    public final Bundle f(Bundle bundle) {
        LinkedHashMap linkedHashMap = this.f16578e;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String name = (String) entry.getKey();
            ((C0978h) entry.getValue()).getClass();
            Intrinsics.d(name, "name");
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String name2 = (String) entry2.getKey();
                C0978h c0978h = (C0978h) entry2.getValue();
                boolean z5 = c0978h.f16662d;
                W w6 = c0978h.f16659a;
                if (!z5) {
                    Intrinsics.d(name2, "name");
                    if (c0978h.f16660b || !bundle2.containsKey(name2) || bundle2.get(name2) != null) {
                        try {
                            w6.a(bundle2, name2);
                        } catch (ClassCastException unused) {
                        }
                    }
                    StringBuilder v10 = Rh.C.v("Wrong argument type for '", name2, "' in argument bundle. ");
                    v10.append(w6.b());
                    v10.append(" expected.");
                    throw new IllegalArgumentException(v10.toString().toString());
                }
            }
        }
        return bundle2;
    }

    public int hashCode() {
        int i10 = this.f16579f * 31;
        String str = this.f16580g;
        int hashCode = i10 + (str != null ? str.hashCode() : 0);
        Iterator it = this.f16576c.iterator();
        while (it.hasNext()) {
            hashCode = (((A) it.next()).f16554a.hashCode() + (hashCode * 31)) * 961;
        }
        y.V v10 = this.f16577d;
        Intrinsics.d(v10, "<this>");
        if (v10.f() > 0) {
            v10.g(0).getClass();
            throw new ClassCastException();
        }
        LinkedHashMap linkedHashMap = this.f16578e;
        for (String str2 : linkedHashMap.keySet()) {
            int e10 = Rh.C.e(hashCode * 31, 31, str2);
            Object obj = linkedHashMap.get(str2);
            hashCode = e10 + (obj != null ? obj.hashCode() : 0);
        }
        return hashCode;
    }

    public C n(C5066c c5066c) {
        boolean matches;
        Uri uri = (Uri) c5066c.f56856b;
        ArrayList arrayList = this.f16576c;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it = arrayList.iterator();
        C c2 = null;
        while (it.hasNext()) {
            A a2 = (A) it.next();
            a2.getClass();
            Lazy lazy = a2.f16557d;
            boolean z5 = false;
            if (((Pattern) lazy.getValue()) == null) {
                matches = true;
            } else if (uri == null) {
                matches = false;
            } else {
                Pattern pattern = (Pattern) lazy.getValue();
                Intrinsics.checkNotNull(pattern);
                matches = pattern.matcher(uri.toString()).matches();
            }
            if (matches) {
                LinkedHashMap arguments = this.f16578e;
                Bundle d7 = uri != null ? a2.d(uri, arguments) : null;
                int b7 = a2.b(uri);
                String str = (String) c5066c.f56857c;
                if (str != null && Intrinsics.areEqual(str, null)) {
                    z5 = true;
                }
                if (d7 == null) {
                    if (z5) {
                        Intrinsics.d(arguments, "arguments");
                        Bundle bundle = new Bundle();
                        if (uri != null) {
                            Pattern pattern2 = (Pattern) lazy.getValue();
                            Matcher matcher = pattern2 != null ? pattern2.matcher(uri.toString()) : null;
                            if (matcher != null && matcher.matches()) {
                                a2.e(matcher, bundle, arguments);
                                if (((Boolean) a2.f16558e.getValue()).booleanValue()) {
                                    a2.f(uri, bundle, arguments);
                                }
                            }
                        }
                        if (AbstractC1046a.L(arguments, new C0995z(bundle, 1)).isEmpty()) {
                        }
                    }
                }
                C c4 = new C(this, d7, a2.m, b7, z5);
                if (c2 == null || c4.compareTo(c2) > 0) {
                    c2 = c4;
                }
            }
        }
        return c2;
    }

    public final C r(String route) {
        A a2;
        Intrinsics.d(route, "route");
        Lazy lazy = this.f16581h;
        if (lazy == null || (a2 = (A) lazy.getValue()) == null) {
            return null;
        }
        Uri parse = Uri.parse("android-app://androidx.navigation/".concat(route));
        Intrinsics.a(parse, "Uri.parse(this)");
        Bundle d7 = a2.d(parse, this.f16578e);
        if (d7 == null) {
            return null;
        }
        return new C(this, d7, a2.m, a2.b(parse), false);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(0x");
        sb2.append(Integer.toHexString(this.f16579f));
        sb2.append(")");
        String str = this.f16580g;
        if (str != null && !StringsKt.G1(str)) {
            sb2.append(" route=");
            sb2.append(this.f16580g);
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "sb.toString()");
        return sb3;
    }
}
