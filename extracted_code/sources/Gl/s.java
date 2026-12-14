package Gl;

import com.adjust.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public String f5972a;

    /* renamed from: d, reason: collision with root package name */
    public String f5975d;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f5977f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f5978g;

    /* renamed from: h, reason: collision with root package name */
    public String f5979h;

    /* renamed from: b, reason: collision with root package name */
    public String f5973b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f5974c = "";

    /* renamed from: e, reason: collision with root package name */
    public int f5976e = -1;

    public s() {
        ArrayList arrayList = new ArrayList();
        this.f5977f = arrayList;
        arrayList.add("");
    }

    public final t a() {
        int collectionSizeOrDefault;
        ArrayList arrayList;
        int collectionSizeOrDefault2;
        String str = this.f5972a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String e10 = C0405b.e(0, 0, 7, this.f5973b);
        String e11 = C0405b.e(0, 0, 7, this.f5974c);
        String str2 = this.f5975d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int b7 = b();
        ArrayList arrayList2 = this.f5977f;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(C0405b.e(0, 0, 7, (String) it.next()));
        }
        ArrayList<String> arrayList4 = this.f5978g;
        if (arrayList4 != null) {
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10);
            arrayList = new ArrayList(collectionSizeOrDefault2);
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? C0405b.e(0, 0, 3, str3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.f5979h;
        return new t(str, e10, e11, str2, b7, arrayList3, arrayList, str4 != null ? C0405b.e(0, 0, 7, str4) : null, toString());
    }

    public final int b() {
        int i10 = this.f5976e;
        if (i10 != -1) {
            return i10;
        }
        String scheme = this.f5972a;
        Intrinsics.checkNotNull(scheme);
        Intrinsics.d(scheme, "scheme");
        if (Intrinsics.areEqual(scheme, "http")) {
            return 80;
        }
        return Intrinsics.areEqual(scheme, Constants.SCHEME) ? 443 : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01f7, code lost:
    
        if (r7 < 65536) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        if (r12 == ':') goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(Gl.t r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Gl.s.c(Gl.t, java.lang.String):void");
    }

    public final void d(int i10, int i11, String str) {
        if (i10 == i11) {
            return;
        }
        char charAt = str.charAt(i10);
        ArrayList arrayList = this.f5977f;
        if (charAt == '/' || charAt == '\\') {
            arrayList.clear();
            arrayList.add("");
            i10++;
        } else {
            arrayList.set(arrayList.size() - 1, "");
        }
        while (i10 < i11) {
            int f6 = Hl.b.f(i10, str, i11, "/\\");
            boolean z5 = f6 < i11;
            String b7 = C0405b.b(str, i10, f6, 240, " \"<>^`{}|/\\?#");
            if (!Intrinsics.areEqual(b7, ".") && !b7.equalsIgnoreCase("%2e")) {
                if (!Intrinsics.areEqual(b7, "..") && !b7.equalsIgnoreCase("%2e.") && !b7.equalsIgnoreCase(".%2e") && !b7.equalsIgnoreCase("%2e%2e")) {
                    if (((CharSequence) j0.f.d(1, arrayList)).length() == 0) {
                        arrayList.set(arrayList.size() - 1, b7);
                    } else {
                        arrayList.add(b7);
                    }
                    if (z5) {
                        arrayList.add("");
                    }
                } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                    arrayList.add("");
                } else {
                    arrayList.set(arrayList.size() - 1, "");
                }
            }
            i10 = z5 ? f6 + 1 : f6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        if (r1 != r3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r6.f5972a
            if (r1 == 0) goto L12
            r0.append(r1)
            java.lang.String r1 = "://"
            r0.append(r1)
            goto L17
        L12:
            java.lang.String r1 = "//"
            r0.append(r1)
        L17:
            java.lang.String r1 = r6.f5973b
            int r1 = r1.length()
            r2 = 58
            if (r1 <= 0) goto L22
            goto L2a
        L22:
            java.lang.String r1 = r6.f5974c
            int r1 = r1.length()
            if (r1 <= 0) goto L44
        L2a:
            java.lang.String r1 = r6.f5973b
            r0.append(r1)
            java.lang.String r1 = r6.f5974c
            int r1 = r1.length()
            if (r1 <= 0) goto L3f
            r0.append(r2)
            java.lang.String r1 = r6.f5974c
            r0.append(r1)
        L3f:
            r1 = 64
            r0.append(r1)
        L44:
            java.lang.String r1 = r6.f5975d
            if (r1 == 0) goto L66
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            boolean r1 = kotlin.text.StringsKt.x1(r1, r2)
            if (r1 == 0) goto L61
            r1 = 91
            r0.append(r1)
            java.lang.String r1 = r6.f5975d
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            goto L66
        L61:
            java.lang.String r1 = r6.f5975d
            r0.append(r1)
        L66:
            int r1 = r6.f5976e
            r3 = -1
            if (r1 != r3) goto L6f
            java.lang.String r1 = r6.f5972a
            if (r1 == 0) goto L97
        L6f:
            int r1 = r6.b()
            java.lang.String r4 = r6.f5972a
            if (r4 == 0) goto L91
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.String r5 = "http"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r5 == 0) goto L85
            r3 = 80
            goto L8f
        L85:
            java.lang.String r5 = "https"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L8f
            r3 = 443(0x1bb, float:6.21E-43)
        L8f:
            if (r1 == r3) goto L97
        L91:
            r0.append(r2)
            r0.append(r1)
        L97:
            java.lang.String r1 = "<this>"
            java.util.ArrayList r2 = r6.f5977f
            kotlin.jvm.internal.Intrinsics.d(r2, r1)
            int r1 = r2.size()
            r3 = 0
        La3:
            if (r3 >= r1) goto Lb6
            r4 = 47
            r0.append(r4)
            java.lang.Object r4 = r2.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            int r3 = r3 + 1
            goto La3
        Lb6:
            java.util.ArrayList r1 = r6.f5978g
            if (r1 == 0) goto Lc7
            r1 = 63
            r0.append(r1)
            java.util.ArrayList r1 = r6.f5978g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            Gl.C0405b.g(r0, r1)
        Lc7:
            java.lang.String r1 = r6.f5979h
            if (r1 == 0) goto Ld5
            r1 = 35
            r0.append(r1)
            java.lang.String r1 = r6.f5979h
            r0.append(r1)
        Ld5:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Gl.s.toString():java.lang.String");
    }
}
