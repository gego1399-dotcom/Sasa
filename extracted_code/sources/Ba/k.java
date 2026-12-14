package Ba;

import Na.D;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.G;
import kotlin.jvm.internal.Intrinsics;
import ya.A;
import ya.v;

/* loaded from: classes3.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f1851a = G.l(200, 202);

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f1852b = G.l(503, 504, 429);

    /* renamed from: c, reason: collision with root package name */
    public static i f1853c;

    /* renamed from: d, reason: collision with root package name */
    public static List f1854d;

    /* renamed from: e, reason: collision with root package name */
    public static int f1855e;

    public static final void a(String str, String url, String str2) {
        Intrinsics.d(url, "url");
        io.sentry.util.g gVar = D.f10601c;
        io.sentry.util.g.m(A.f58366c, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", str, url, str2);
        f1853c = new i(str, url, str2);
        f1854d = new ArrayList();
    }

    public static List b() {
        List list = f1854d;
        if (list != null) {
            return list;
        }
        Intrinsics.k("transformedEvents");
        throw null;
    }

    public static final void c(v vVar) {
        try {
            ya.o.c().execute(new A2.b(1, vVar));
        } catch (Exception unused) {
        }
    }
}
