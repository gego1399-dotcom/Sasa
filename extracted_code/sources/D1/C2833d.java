package d1;

import java.util.ArrayList;
import java.util.List;

/* renamed from: d1.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2833d implements Appendable {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f41664a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f41665b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f41666c;

    public C2833d() {
        this.f41664a = new StringBuilder(16);
        this.f41665b = new ArrayList();
        this.f41666c = new ArrayList();
        new ArrayList();
    }

    public final void a(C2836g c2836g) {
        StringBuilder sb2 = this.f41664a;
        int length = sb2.length();
        sb2.append(c2836g.f41673b);
        List list = c2836g.f41672a;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                C2834e c2834e = (C2834e) list.get(i10);
                this.f41666c.add(new C2832c(c2834e.f41667a, c2834e.f41668b + length, c2834e.f41669c + length, c2834e.f41670d));
            }
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C2836g) {
            a((C2836g) charSequence);
            return this;
        }
        this.f41664a.append(charSequence);
        return this;
    }

    public final void b(String str) {
        this.f41664a.append(str);
    }

    public final void c() {
        ArrayList arrayList = this.f41665b;
        if (arrayList.isEmpty()) {
            j1.a.b("Nothing to pop.");
        }
        ((C2832c) arrayList.remove(arrayList.size() - 1)).f41662c = this.f41664a.length();
    }

    public final void d(int i10) {
        ArrayList arrayList = this.f41665b;
        if (i10 >= arrayList.size()) {
            j1.a.b(i10 + " should be less than " + arrayList.size());
        }
        while (arrayList.size() - 1 >= i10) {
            c();
        }
    }

    public final void e(String str, String str2) {
        C2832c c2832c = new C2832c(new G(str2), this.f41664a.length(), 0, str, 4);
        ArrayList arrayList = this.f41665b;
        arrayList.add(c2832c);
        this.f41666c.add(c2832c);
        arrayList.size();
    }

    public final int f(E e10) {
        C2832c c2832c = new C2832c(e10, this.f41664a.length(), 0, null, 12);
        this.f41665b.add(c2832c);
        this.f41666c.add(c2832c);
        return r7.size() - 1;
    }

    public final C2836g g() {
        StringBuilder sb2 = this.f41664a;
        String sb3 = sb2.toString();
        ArrayList arrayList = this.f41666c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(((C2832c) arrayList.get(i10)).a(sb2.length()));
        }
        return new C2836g(sb3, arrayList2);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i10, int i11) {
        boolean z5 = charSequence instanceof C2836g;
        StringBuilder sb2 = this.f41664a;
        if (z5) {
            C2836g c2836g = (C2836g) charSequence;
            int length = sb2.length();
            sb2.append((CharSequence) c2836g.f41673b, i10, i11);
            List a2 = AbstractC2837h.a(c2836g, i10, i11, null);
            if (a2 != null) {
                int size = a2.size();
                for (int i12 = 0; i12 < size; i12++) {
                    C2834e c2834e = (C2834e) a2.get(i12);
                    this.f41666c.add(new C2832c(c2834e.f41667a, c2834e.f41668b + length, c2834e.f41669c + length, c2834e.f41670d));
                }
            }
            return this;
        }
        sb2.append(charSequence, i10, i11);
        return this;
    }

    public C2833d(C2836g c2836g) {
        this();
        a(c2836g);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c2) {
        this.f41664a.append(c2);
        return this;
    }
}
