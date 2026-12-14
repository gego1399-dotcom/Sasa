package Fi;

import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Fi.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0382g extends AbstractC0388m {

    /* renamed from: f, reason: collision with root package name */
    public static final C0382g f5224f;

    /* renamed from: d, reason: collision with root package name */
    public final String f5225d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5226e;

    static {
        String str = "*";
        f5224f = new C0382g(str, str);
    }

    public C0382g(String str, String str2, String str3, List list) {
        super(str3, list);
        this.f5225d = str;
        this.f5226e = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0382g)) {
            return false;
        }
        C0382g c0382g = (C0382g) obj;
        return kotlin.text.p.e1(this.f5225d, c0382g.f5225d, true) && kotlin.text.p.e1(this.f5226e, c0382g.f5226e, true) && Intrinsics.areEqual((List) this.f5236c, (List) c0382g.f5236c);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.f5225d.toLowerCase(locale);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        int hashCode = lowerCase.hashCode();
        String lowerCase2 = this.f5226e.toLowerCase(locale);
        Intrinsics.c(lowerCase2, "toLowerCase(...)");
        return (((List) this.f5236c).hashCode() * 31) + lowerCase2.hashCode() + (hashCode * 31) + hashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0089, code lost:
    
        if (r1 != null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u(Fi.C0382g r7) {
        /*
            r6 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.Intrinsics.d(r7, r0)
            java.lang.String r0 = r7.f5226e
            java.lang.String r1 = r7.f5225d
            java.lang.String r2 = "*"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L1c
            java.lang.String r3 = r6.f5225d
            boolean r1 = kotlin.text.p.e1(r1, r3, r5)
            if (r1 != 0) goto L1c
            return r4
        L1c:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r1 != 0) goto L2b
            java.lang.String r1 = r6.f5226e
            boolean r0 = kotlin.text.p.e1(r0, r1, r5)
            if (r0 != 0) goto L2b
            return r4
        L2b:
            java.lang.Object r7 = r7.f5236c
            java.util.List r7 = (java.util.List) r7
            java.util.Iterator r7 = r7.iterator()
        L33:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r7.next()
            Fi.l r0 = (Fi.C0387l) r0
            java.lang.String r1 = r0.f5232a
            java.lang.String r0 = r0.f5233b
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r3 == 0) goto L7f
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r1 == 0) goto L51
        L4f:
            r0 = r5
            goto L90
        L51:
            java.lang.Object r1 = r6.f5236c
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r3 = r1 instanceof java.util.Collection
            if (r3 == 0) goto L66
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L66
        L64:
            r0 = r4
            goto L90
        L66:
            java.util.Iterator r1 = r1.iterator()
        L6a:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L64
            java.lang.Object r3 = r1.next()
            Fi.l r3 = (Fi.C0387l) r3
            java.lang.String r3 = r3.f5233b
            boolean r3 = kotlin.text.p.e1(r3, r0, r5)
            if (r3 == 0) goto L6a
            goto L4f
        L7f:
            java.lang.String r1 = r6.q(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r3 == 0) goto L8c
            if (r1 == 0) goto L64
            goto L4f
        L8c:
            boolean r0 = kotlin.text.p.e1(r1, r0, r5)
        L90:
            if (r0 != 0) goto L33
            return r4
        L93:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Fi.C0382g.u(Fi.g):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        if (kotlin.text.p.e1(r1.f5233b, r7, true) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Fi.C0382g v(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f5236c
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            java.lang.String r2 = "charset"
            if (r1 == 0) goto L59
            r3 = 1
            if (r1 == r3) goto L41
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r4 = r1 instanceof java.util.Collection
            if (r4 == 0) goto L20
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L20
            goto L59
        L20:
            java.util.Iterator r1 = r1.iterator()
        L24:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L59
            java.lang.Object r4 = r1.next()
            Fi.l r4 = (Fi.C0387l) r4
            java.lang.String r5 = r4.f5232a
            boolean r5 = kotlin.text.p.e1(r5, r2, r3)
            if (r5 == 0) goto L24
            java.lang.String r4 = r4.f5233b
            boolean r4 = kotlin.text.p.e1(r4, r7, r3)
            if (r4 == 0) goto L24
            goto L58
        L41:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            Fi.l r1 = (Fi.C0387l) r1
            java.lang.String r4 = r1.f5232a
            boolean r4 = kotlin.text.p.e1(r4, r2, r3)
            if (r4 == 0) goto L59
            java.lang.String r1 = r1.f5233b
            boolean r1 = kotlin.text.p.e1(r1, r7, r3)
            if (r1 == 0) goto L59
        L58:
            return r6
        L59:
            Fi.g r1 = new Fi.g
            java.lang.Object r3 = r6.f5235b
            java.lang.String r3 = (java.lang.String) r3
            java.util.Collection r0 = (java.util.Collection) r0
            Fi.l r4 = new Fi.l
            r4.<init>(r2, r7)
            java.util.List r7 = kotlin.collections.CollectionsKt.plus(r0, r4)
            java.lang.String r0 = r6.f5225d
            java.lang.String r2 = r6.f5226e
            r1.<init>(r0, r2, r3, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Fi.C0382g.v(java.lang.String):Fi.g");
    }

    public /* synthetic */ C0382g(String str, String str2) {
        this(str, str2, CollectionsKt.emptyList());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0382g(String contentType, String contentSubtype, List parameters) {
        this(contentType, contentSubtype, contentType + '/' + contentSubtype, parameters);
        Intrinsics.d(contentType, "contentType");
        Intrinsics.d(contentSubtype, "contentSubtype");
        Intrinsics.d(parameters, "parameters");
    }
}
