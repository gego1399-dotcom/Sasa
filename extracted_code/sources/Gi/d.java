package Gi;

import androidx.room.I;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Hi.c f5747a;

    /* renamed from: b, reason: collision with root package name */
    public int f5748b;

    /* renamed from: c, reason: collision with root package name */
    public int f5749c;

    /* renamed from: d, reason: collision with root package name */
    public c f5750d;

    public d(Hi.c builder) {
        Intrinsics.d(builder, "builder");
        this.f5747a = builder;
        this.f5750d = (c) f.f5753b.k1();
    }

    public final Hi.b a(String str) {
        if (this.f5748b == 0) {
            return null;
        }
        int i10 = Hi.f.f6661a;
        int abs = Math.abs(Hi.f.a(str, 0, str.length()));
        int i11 = this.f5749c;
        while (true) {
            int i12 = abs % i11;
            int i13 = i12 * 6;
            if (this.f5750d.a(i13) == -1) {
                return null;
            }
            if (b(str, i13)) {
                return (Hi.b) this.f5747a.subSequence(this.f5750d.a(i13 + 3), this.f5750d.a(i13 + 4));
            }
            abs = i12 + 1;
            i11 = this.f5749c;
        }
    }

    public final boolean b(CharSequence charSequence, int i10) {
        int a2 = this.f5750d.a(i10 + 1);
        int a10 = this.f5750d.a(i10 + 2);
        int i11 = Hi.f.f6661a;
        Hi.c cVar = this.f5747a;
        Intrinsics.d(cVar, "<this>");
        if (a10 - a2 != charSequence.length()) {
            return false;
        }
        for (int i12 = a2; i12 < a10; i12++) {
            int charAt = cVar.charAt(i12);
            if (65 <= charAt && charAt < 91) {
                charAt += 32;
            }
            int charAt2 = charSequence.charAt(i12 - a2);
            if (65 <= charAt2 && charAt2 < 91) {
                charAt2 += 32;
            }
            if (charAt != charAt2) {
                return false;
            }
        }
        return true;
    }

    public final void c(int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = this.f5748b;
        double d7 = i15;
        int i16 = this.f5749c;
        if (d7 >= i16 * 0.75d) {
            c cVar = this.f5750d;
            this.f5748b = 0;
            this.f5749c = (i16 * 2) | 128;
            c cVar2 = (c) f.f5753b.k1();
            int size = (cVar.f5746a.size() * 2) | 1;
            for (int i17 = 0; i17 < size; i17++) {
                cVar2.f5746a.add(f.f5752a.k1());
            }
            cVar2.getClass();
            this.f5750d = cVar2;
            al.l p1 = I.p1(new b(cVar, null));
            while (p1.hasNext()) {
                int intValue = ((Number) p1.next()).intValue();
                c(cVar.a(intValue + 1), cVar.a(intValue + 2), cVar.a(intValue + 3), cVar.a(intValue + 4));
            }
            f.f5753b.c2(cVar);
            if (i15 != this.f5748b) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        Hi.c cVar3 = this.f5747a;
        int abs = Math.abs(Hi.f.a(cVar3, i10, i11));
        CharSequence subSequence = cVar3.subSequence(i10, i11);
        int i18 = abs % this.f5749c;
        int i19 = -1;
        while (true) {
            i14 = i18 * 6;
            if (this.f5750d.a(i14) == -1) {
                break;
            }
            if (b(subSequence, i14)) {
                i19 = i18;
            }
            i18 = (i18 + 1) % this.f5749c;
        }
        this.f5750d.b(i14, abs);
        this.f5750d.b(i14 + 1, i10);
        this.f5750d.b(i14 + 2, i11);
        this.f5750d.b(i14 + 3, i12);
        this.f5750d.b(i14 + 4, i13);
        this.f5750d.b(i14 + 5, -1);
        if (i19 != -1) {
            this.f5750d.b((i19 * 6) + 5, i18);
        }
        this.f5748b++;
    }

    public final void d() {
        this.f5748b = 0;
        this.f5749c = 0;
        e eVar = f.f5753b;
        eVar.c2(this.f5750d);
        this.f5750d = (c) eVar.k1();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        e eVar = f.f5752a;
        c cVar = this.f5750d;
        cVar.getClass();
        al.l p1 = I.p1(new b(cVar, null));
        while (p1.hasNext()) {
            int intValue = ((Number) p1.next()).intValue();
            sb2.append((CharSequence) "");
            int a2 = this.f5750d.a(intValue + 1);
            int a10 = this.f5750d.a(intValue + 2);
            sb2.append(this.f5747a.subSequence(a2, a10));
            sb2.append((CharSequence) " => ");
            sb2.append(r5.subSequence(this.f5750d.a(intValue + 3), this.f5750d.a(intValue + 4)));
            sb2.append((CharSequence) "\n");
        }
        return sb2.toString();
    }
}
