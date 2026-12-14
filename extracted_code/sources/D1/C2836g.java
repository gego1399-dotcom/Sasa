package d1;

import com.google.android.recaptcha.internal.I7;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import y.AbstractC5270m;

/* renamed from: d1.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2836g implements CharSequence {

    /* renamed from: a, reason: collision with root package name */
    public final List f41672a;

    /* renamed from: b, reason: collision with root package name */
    public final String f41673b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f41674c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f41675d;

    static {
        I7 i72 = C.f41583a;
    }

    public C2836g(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f41672a = list;
        this.f41673b = str;
        int i10 = 0;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i11 = 0; i11 < size; i11++) {
                C2834e c2834e = (C2834e) list.get(i11);
                Object obj = c2834e.f41667a;
                if (obj instanceof E) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(c2834e);
                } else if (obj instanceof s) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(c2834e);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f41674c = arrayList;
        this.f41675d = arrayList2;
        List w02 = arrayList2 != null ? CollectionsKt.w0(arrayList2, new C2835f(i10)) : null;
        List list2 = w02;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int i12 = ((C2834e) CollectionsKt.J(w02)).f41669c;
        y.y yVar = AbstractC5270m.f57933a;
        y.y yVar2 = new y.y(1);
        yVar2.c(i12);
        int size2 = w02.size();
        for (int i13 = 1; i13 < size2; i13++) {
            C2834e c2834e2 = (C2834e) w02.get(i13);
            while (true) {
                if (yVar2.f57932b != 0) {
                    int b7 = yVar2.b();
                    int i14 = c2834e2.f41668b;
                    int i15 = c2834e2.f41669c;
                    if (i14 >= b7) {
                        yVar2.e(yVar2.f57932b - 1);
                    } else if (i15 > b7) {
                        j1.a.a("Paragraph overlap not allowed, end " + i15 + " should be less than or equal to " + b7);
                    }
                }
            }
            yVar2.c(c2834e2.f41669c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    public final List a(int i10) {
        ?? emptyList;
        List list = this.f41672a;
        if (list != null) {
            emptyList = new ArrayList(list.size());
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = list.get(i11);
                C2834e c2834e = (C2834e) obj;
                if ((c2834e.f41667a instanceof AbstractC2842m) && AbstractC2837h.b(0, i10, c2834e.f41668b, c2834e.f41669c)) {
                    emptyList.add(obj);
                }
            }
        } else {
            emptyList = CollectionsKt.emptyList();
        }
        Intrinsics.b(emptyList, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return emptyList;
    }

    public final List b(int i10, int i11, String str) {
        List list = this.f41672a;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            C2834e c2834e = (C2834e) list.get(i12);
            Object obj = c2834e.f41667a;
            int i13 = c2834e.f41669c;
            int i14 = c2834e.f41668b;
            String str2 = c2834e.f41670d;
            if ((obj instanceof G) && Intrinsics.areEqual(str, str2) && AbstractC2837h.b(i10, i11, i14, i13)) {
                Object obj2 = c2834e.f41667a;
                Intrinsics.b(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                arrayList.add(new C2834e(((G) obj2).f41622a, i14, i13, str2));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
    
        if (r3.isEmpty() != false) goto L29;
     */
    @Override // java.lang.CharSequence
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final d1.C2836g subSequence(int r11, int r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 > r12) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            r2 = 41
            java.lang.String r3 = "start ("
            if (r1 != 0) goto L26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r11)
            java.lang.String r4 = ") should be less or equal to end ("
            r1.append(r4)
            r1.append(r12)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            j1.a.a(r1)
        L26:
            java.lang.String r1 = r10.f41673b
            if (r11 != 0) goto L31
            int r4 = r1.length()
            if (r12 != r4) goto L31
            return r10
        L31:
            java.lang.String r1 = r1.substring(r11, r12)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.c(r1, r4)
            d1.g r4 = d1.AbstractC2837h.f41676a
            if (r11 > r12) goto L3f
            goto L59
        L3f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            r4.append(r11)
            java.lang.String r3 = ") should be less than or equal to end ("
            r4.append(r3)
            r4.append(r12)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            j1.a.a(r2)
        L59:
            java.util.List r2 = r10.f41672a
            if (r2 != 0) goto L5e
            goto La1
        L5e:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.size()
            r3.<init>(r4)
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
        L6e:
            if (r0 >= r4) goto L9b
            java.lang.Object r5 = r2.get(r0)
            d1.e r5 = (d1.C2834e) r5
            int r6 = r5.f41668b
            int r7 = r5.f41669c
            boolean r6 = d1.AbstractC2837h.b(r11, r12, r6, r7)
            if (r6 == 0) goto L98
            d1.e r6 = new d1.e
            java.lang.Object r8 = r5.f41667a
            int r9 = r5.f41668b
            int r9 = java.lang.Math.max(r11, r9)
            int r9 = r9 - r11
            int r7 = java.lang.Math.min(r12, r7)
            int r7 = r7 - r11
            java.lang.String r5 = r5.f41670d
            r6.<init>(r8, r9, r7, r5)
            r3.add(r6)
        L98:
            int r0 = r0 + 1
            goto L6e
        L9b:
            boolean r11 = r3.isEmpty()
            if (r11 == 0) goto La2
        La1:
            r3 = 0
        La2:
            d1.g r11 = new d1.g
            r11.<init>(r3, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.C2836g.subSequence(int, int):d1.g");
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f41673b.charAt(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2836g)) {
            return false;
        }
        C2836g c2836g = (C2836g) obj;
        return Intrinsics.areEqual(this.f41673b, c2836g.f41673b) && Intrinsics.areEqual(this.f41672a, c2836g.f41672a);
    }

    public final int hashCode() {
        int hashCode = this.f41673b.hashCode() * 31;
        List list = this.f41672a;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f41673b.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f41673b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2836g(java.lang.String r5, java.util.ArrayList r6, java.util.List r7, int r8) {
        /*
            r4 = this;
            r0 = r8 & 2
            if (r0 == 0) goto L8
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            r8 = r8 & 4
            if (r8 == 0) goto L10
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
        L10:
            d1.g r8 = d1.AbstractC2837h.f41676a
            boolean r8 = r6.isEmpty()
            if (r8 == 0) goto L20
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L20
            r6 = 0
            goto L6a
        L20:
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L27
            goto L6a
        L27:
            boolean r8 = r6.isEmpty()
            if (r8 == 0) goto L2f
            r6 = r7
            goto L6a
        L2f:
            java.util.ArrayList r8 = new java.util.ArrayList
            int r0 = r6.size()
            int r1 = r7.size()
            int r1 = r1 + r0
            r8.<init>(r1)
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L46:
            if (r2 >= r0) goto L54
            java.lang.Object r3 = r6.get(r2)
            d1.e r3 = (d1.C2834e) r3
            r8.add(r3)
            int r2 = r2 + 1
            goto L46
        L54:
            r6 = r7
            java.util.Collection r6 = (java.util.Collection) r6
            int r6 = r6.size()
        L5b:
            if (r1 >= r6) goto L69
            java.lang.Object r0 = r7.get(r1)
            d1.e r0 = (d1.C2834e) r0
            r8.add(r0)
            int r1 = r1 + 1
            goto L5b
        L69:
            r6 = r8
        L6a:
            r4.<init>(r6, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.C2836g.<init>(java.lang.String, java.util.ArrayList, java.util.List, int):void");
    }

    public /* synthetic */ C2836g(String str) {
        this(str, CollectionsKt.emptyList());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2836g(java.lang.String r2, java.util.List r3) {
        /*
            r1 = this;
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L9
            r3 = 0
        L9:
            java.util.List r3 = (java.util.List) r3
            r1.<init>(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.C2836g.<init>(java.lang.String, java.util.List):void");
    }
}
