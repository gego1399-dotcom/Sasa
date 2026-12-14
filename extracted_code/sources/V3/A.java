package V3;

import a.AbstractC1046a;
import android.net.Uri;
import android.os.Bundle;
import io.sentry.SentryOptions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class A {
    public static final Pattern n = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f16549o = Pattern.compile("\\{(.+?)\\}");

    /* renamed from: p, reason: collision with root package name */
    public static final String f16550p = "http[s]?://";

    /* renamed from: q, reason: collision with root package name */
    public static final String f16551q = SentryOptions.DEFAULT_PROPAGATION_TARGETS;

    /* renamed from: r, reason: collision with root package name */
    public static final String f16552r = A.B.m("\\E", SentryOptions.DEFAULT_PROPAGATION_TARGETS, "\\Q");

    /* renamed from: s, reason: collision with root package name */
    public static final String f16553s = "([^/]*?|)";

    /* renamed from: a, reason: collision with root package name */
    public final String f16554a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f16555b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16556c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f16557d;

    /* renamed from: e, reason: collision with root package name */
    public final Lazy f16558e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f16559f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16560g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f16561h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f16562i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f16563j;

    /* renamed from: k, reason: collision with root package name */
    public final Lazy f16564k;

    /* renamed from: l, reason: collision with root package name */
    public final Lazy f16565l;
    public final boolean m;

    public A(String str) {
        this.f16554a = str;
        ArrayList arrayList = new ArrayList();
        this.f16555b = arrayList;
        this.f16557d = LazyKt.lazy(new C0994y(this, 6));
        this.f16558e = LazyKt.lazy(new C0994y(this, 4));
        kotlin.j jVar = kotlin.j.f50884b;
        this.f16559f = LazyKt.a(jVar, new C0994y(this, 7));
        this.f16561h = LazyKt.a(jVar, new C0994y(this, 1));
        this.f16562i = LazyKt.a(jVar, new C0994y(this, 0));
        this.f16563j = LazyKt.a(jVar, new C0994y(this, 3));
        this.f16564k = LazyKt.lazy(new C0994y(this, 2));
        this.f16565l = LazyKt.lazy(new C0994y(this, 5));
        StringBuilder sb2 = new StringBuilder("^");
        if (!n.matcher(str).find()) {
            sb2.append(f16550p);
        }
        Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(str);
        matcher.find();
        boolean z5 = false;
        String substring = str.substring(0, matcher.start());
        Intrinsics.c(substring, "substring(...)");
        a(substring, arrayList, sb2);
        String str2 = f16551q;
        if (!StringsKt.w1(sb2, str2, false) && !StringsKt.w1(sb2, f16553s, false)) {
            z5 = true;
        }
        this.m = z5;
        sb2.append("($|(\\?(.)*)|(\\#(.)*))");
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "uriRegex.toString()");
        this.f16556c = kotlin.text.p.k1(sb3, str2, f16552r);
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb2) {
        Matcher matcher = f16549o.matcher(str);
        int i10 = 0;
        while (matcher.find()) {
            String group = matcher.group(1);
            Intrinsics.b(group, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(group);
            if (matcher.start() > i10) {
                String substring = str.substring(i10, matcher.start());
                Intrinsics.c(substring, "substring(...)");
                sb2.append(Pattern.quote(substring));
            }
            sb2.append(f16553s);
            i10 = matcher.end();
        }
        if (i10 < str.length()) {
            String substring2 = str.substring(i10);
            Intrinsics.c(substring2, "substring(...)");
            sb2.append(Pattern.quote(substring2));
        }
    }

    public static void g(Bundle bundle, String key, String str, C0978h c0978h) {
        if (c0978h == null) {
            bundle.putString(key, str);
            return;
        }
        W w6 = c0978h.f16659a;
        Intrinsics.d(key, "key");
        w6.e(key, bundle, w6.d(str));
    }

    public final int b(Uri uri) {
        if (uri == null) {
            return 0;
        }
        List<String> requestedPathSegments = uri.getPathSegments();
        List<String> uriPathSegments = Uri.parse(this.f16554a).getPathSegments();
        Intrinsics.c(requestedPathSegments, "requestedPathSegments");
        Intrinsics.c(uriPathSegments, "uriPathSegments");
        return CollectionsKt.R(requestedPathSegments, uriPathSegments).size();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.Lazy] */
    public final ArrayList c() {
        Collection values = ((Map) this.f16559f.getValue()).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((C0993x) it.next()).f16739b);
        }
        return CollectionsKt.h0(CollectionsKt.h0(this.f16555b, arrayList), (List) this.f16562i.getValue());
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, kotlin.Lazy] */
    public final Bundle d(Uri deepLink, LinkedHashMap arguments) {
        int collectionSizeOrDefault;
        Intrinsics.d(deepLink, "deepLink");
        Intrinsics.d(arguments, "arguments");
        Pattern pattern = (Pattern) this.f16557d.getValue();
        Matcher matcher = pattern != null ? pattern.matcher(deepLink.toString()) : null;
        if (matcher != null && matcher.matches()) {
            Bundle bundle = new Bundle();
            if (e(matcher, bundle, arguments) && (!((Boolean) this.f16558e.getValue()).booleanValue() || f(deepLink, bundle, arguments))) {
                String fragment = deepLink.getFragment();
                Pattern pattern2 = (Pattern) this.f16564k.getValue();
                Matcher matcher2 = pattern2 != null ? pattern2.matcher(String.valueOf(fragment)) : null;
                if (matcher2 != null && matcher2.matches()) {
                    List list = (List) this.f16562i.getValue();
                    collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                    ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                    int i10 = 0;
                    for (Object obj : list) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str = (String) obj;
                        String value = Uri.decode(matcher2.group(i11));
                        C0978h c0978h = (C0978h) arguments.get(str);
                        try {
                            Intrinsics.c(value, "value");
                            g(bundle, str, value, c0978h);
                            arrayList.add(Unit.INSTANCE);
                            i10 = i11;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                if (AbstractC1046a.L(arguments, new C0995z(bundle, 0)).isEmpty()) {
                    return bundle;
                }
            }
        }
        return null;
    }

    public final boolean e(Matcher matcher, Bundle bundle, Map map) {
        int collectionSizeOrDefault;
        ArrayList arrayList = this.f16555b;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) next;
            String value = Uri.decode(matcher.group(i11));
            C0978h c0978h = (C0978h) map.get(str);
            try {
                Intrinsics.c(value, "value");
                g(bundle, str, value, c0978h);
                arrayList2.add(Unit.INSTANCE);
                i10 = i11;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof A)) {
            return false;
        }
        return Intrinsics.areEqual(this.f16554a, ((A) obj).f16554a) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    public final boolean f(Uri uri, Bundle bundle, Map map) {
        int collectionSizeOrDefault;
        int i10;
        Object obj;
        boolean z5;
        String query;
        for (Map.Entry entry : ((Map) this.f16559f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            C0993x c0993x = (C0993x) entry.getValue();
            List<String> inputParams = uri.getQueryParameters(str);
            if (this.f16560g && (query = uri.getQuery()) != null && !Intrinsics.areEqual(query, uri.toString())) {
                inputParams = kotlin.collections.o.h(query);
            }
            Intrinsics.c(inputParams, "inputParams");
            int i11 = 0;
            Bundle f6 = A2.k.f(new Pair[0]);
            Iterator it = c0993x.f16739b.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                C0978h c0978h = (C0978h) map.get(str2);
                W w6 = c0978h != null ? c0978h.f16659a : null;
                if ((w6 instanceof AbstractC0975e) && !c0978h.f16661c) {
                    w6.e(str2, f6, ((AbstractC0975e) w6).g());
                }
            }
            for (String str3 : inputParams) {
                String str4 = c0993x.f16738a;
                Matcher matcher = str4 != null ? Pattern.compile(str4, 32).matcher(str3) : null;
                if (matcher == null || !matcher.matches()) {
                    return i11;
                }
                ArrayList arrayList = c0993x.f16739b;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                Iterator it2 = arrayList.iterator();
                int i12 = i11;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String key = (String) next;
                    String group = matcher.group(i13);
                    if (group == null) {
                        group = "";
                    }
                    C0978h c0978h2 = (C0978h) map.get(key);
                    try {
                        if (f6.containsKey(key)) {
                            if (f6.containsKey(key)) {
                                if (c0978h2 != null) {
                                    W w10 = c0978h2.f16659a;
                                    i10 = i11;
                                    Object a2 = w10.a(f6, key);
                                    Intrinsics.d(key, "key");
                                    if (!f6.containsKey(key)) {
                                        throw new IllegalArgumentException("There is no previous value in this bundle.");
                                    }
                                    w10.e(key, f6, w10.c(a2, group));
                                } else {
                                    i10 = i11;
                                }
                                z5 = i10;
                            } else {
                                i10 = i11;
                                z5 = 1;
                            }
                            try {
                                obj = Boolean.valueOf(z5);
                            } catch (IllegalArgumentException unused) {
                                obj = Unit.INSTANCE;
                                arrayList2.add(obj);
                                i12 = i13;
                                i11 = i10;
                            }
                        } else {
                            g(f6, key, group, c0978h2);
                            obj = Unit.INSTANCE;
                            i10 = i11;
                        }
                    } catch (IllegalArgumentException unused2) {
                        i10 = i11;
                    }
                    arrayList2.add(obj);
                    i12 = i13;
                    i11 = i10;
                }
            }
            bundle.putAll(f6);
        }
        return true;
    }

    public final int hashCode() {
        return this.f16554a.hashCode() * 961;
    }
}
