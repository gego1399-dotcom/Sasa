package Fi;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import pl.C4601a;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public final class D {

    /* renamed from: k, reason: collision with root package name */
    public static final M f5173k = kotlin.jvm.internal.k.h("http://localhost");

    /* renamed from: a, reason: collision with root package name */
    public String f5174a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5175b;

    /* renamed from: c, reason: collision with root package name */
    public int f5176c;

    /* renamed from: d, reason: collision with root package name */
    public H f5177d;

    /* renamed from: e, reason: collision with root package name */
    public String f5178e;

    /* renamed from: f, reason: collision with root package name */
    public String f5179f;

    /* renamed from: g, reason: collision with root package name */
    public String f5180g;

    /* renamed from: h, reason: collision with root package name */
    public List f5181h;

    /* renamed from: i, reason: collision with root package name */
    public q f5182i;

    /* renamed from: j, reason: collision with root package name */
    public N f5183j;

    /* JADX WARN: Multi-variable type inference failed */
    public D() {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        List pathSegments = CollectionsKt.emptyList();
        B.f5172b.getClass();
        Intrinsics.d(pathSegments, "pathSegments");
        this.f5174a = "";
        int i10 = 0;
        this.f5175b = false;
        this.f5176c = 0;
        this.f5177d = null;
        this.f5178e = null;
        this.f5179f = null;
        Set set = AbstractC0378c.f5214a;
        Charset charset = kotlin.text.a.f50919a;
        Intrinsics.d(charset, "charset");
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.c(charset.newEncoder(), "newEncoder(...)");
        AbstractC0378c.g(new C4601a(), new B9.e(10, sb2));
        this.f5180g = sb2.toString();
        List<String> list = pathSegments;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (String str : list) {
            Intrinsics.d(str, "<this>");
            arrayList.add(AbstractC0378c.f(2, str));
        }
        this.f5181h = arrayList;
        q qVar = new q(1);
        while (true) {
            kotlin.collections.r rVar = kotlin.collections.r.f50851a;
            if (!rVar.hasNext()) {
                this.f5182i = qVar;
                this.f5183j = new N(i10, qVar);
                return;
            }
            String name = (String) rVar.next();
            Intrinsics.d(name, "name");
            List emptyList = CollectionsKt.emptyList();
            String e10 = AbstractC0378c.e(name, false);
            List<String> list2 = emptyList;
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
            for (String str2 : list2) {
                Intrinsics.d(str2, "<this>");
                arrayList2.add(AbstractC0378c.e(str2, true));
            }
            qVar.G0(e10, arrayList2);
        }
    }

    public final void a() {
        if (this.f5174a.length() <= 0 && !Intrinsics.areEqual(c().f5188a, "file")) {
            M m = f5173k;
            this.f5174a = m.f5194a;
            if (this.f5177d == null) {
                this.f5177d = m.f5200g;
            }
            if (this.f5176c == 0) {
                d(m.f5195b);
            }
        }
    }

    public final M b() {
        int collectionSizeOrDefault;
        a();
        H h6 = this.f5177d;
        String str = this.f5174a;
        int i10 = this.f5176c;
        List list = this.f5181h;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC0378c.c((String) it.next()));
        }
        B m = AbstractC5192a.m((q) this.f5183j.f5207b);
        String d7 = AbstractC0378c.d(0, 0, 15, this.f5180g);
        String str2 = this.f5178e;
        String c2 = str2 != null ? AbstractC0378c.c(str2) : null;
        String str3 = this.f5179f;
        String c4 = str3 != null ? AbstractC0378c.c(str3) : null;
        a();
        StringBuilder sb2 = new StringBuilder(256);
        kotlin.jvm.internal.j.k(this, sb2);
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return new M(h6, str, i10, arrayList, m, d7, c2, c4, sb3);
    }

    public final H c() {
        H h6 = this.f5177d;
        if (h6 != null) {
            return h6;
        }
        H h10 = H.f5185c;
        return H.f5185c;
    }

    public final void d(int i10) {
        if (i10 < 0 || i10 >= 65536) {
            throw new IllegalArgumentException(j0.f.f(i10, "Port must be between 0 and 65535, or 0 if not set. Provided: ").toString());
        }
        this.f5176c = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(256);
        kotlin.jvm.internal.j.k(this, sb2);
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }
}
