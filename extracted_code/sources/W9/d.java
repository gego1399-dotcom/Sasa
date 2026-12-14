package W9;

import A.B;
import A0.C0076u;
import aa.C1138d;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d extends m {

    /* renamed from: l, reason: collision with root package name */
    public final C1138d f17808l;
    public final C1138d m;
    public final C1138d n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f17809o;

    /* renamed from: p, reason: collision with root package name */
    public final g f17810p;

    /* renamed from: q, reason: collision with root package name */
    public final p f17811q;

    /* renamed from: r, reason: collision with root package name */
    public final p f17812r;

    /* renamed from: s, reason: collision with root package name */
    public final p f17813s;

    /* renamed from: t, reason: collision with root package name */
    public final q f17814t;
    public final long u;

    /* renamed from: v, reason: collision with root package name */
    public final long f17815v;

    /* renamed from: w, reason: collision with root package name */
    public final long f17816w;

    /* renamed from: x, reason: collision with root package name */
    public final C1138d f17817x;

    public d(C1138d emoji, C1138d countryName, C1138d dialingCode, boolean z5, g gVar, p pVar, p pVar2, p pVar3, q qVar, long j10, long j11, long j12) {
        Intrinsics.d(emoji, "emoji");
        Intrinsics.d(countryName, "countryName");
        Intrinsics.d(dialingCode, "dialingCode");
        this.f17808l = emoji;
        this.m = countryName;
        this.n = dialingCode;
        this.f17809o = z5;
        this.f17810p = gVar;
        this.f17811q = pVar;
        this.f17812r = pVar2;
        this.f17813s = pVar3;
        this.f17814t = qVar;
        this.u = j10;
        this.f17815v = j11;
        this.f17816w = j12;
        this.f17817x = countryName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f17808l, dVar.f17808l) && Intrinsics.areEqual(this.m, dVar.m) && Intrinsics.areEqual(this.n, dVar.n) && this.f17809o == dVar.f17809o && Intrinsics.areEqual(this.f17810p, dVar.f17810p) && Intrinsics.areEqual(this.f17811q, dVar.f17811q) && Intrinsics.areEqual(this.f17812r, dVar.f17812r) && Intrinsics.areEqual(this.f17813s, dVar.f17813s) && Intrinsics.areEqual(this.f17814t, dVar.f17814t) && C0076u.c(this.u, dVar.u) && C0076u.c(this.f17815v, dVar.f17815v) && C0076u.c(this.f17816w, dVar.f17816w);
    }

    @Override // W9.m
    /* renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long mo4getContainerColor0d7_KjU() {
        return this.u;
    }

    @Override // W9.m
    public final p getNotFoundViewSubtitle() {
        return this.f17813s;
    }

    @Override // W9.m
    public final p getNotFoundViewTitle() {
        return this.f17812r;
    }

    @Override // W9.m
    public final g getSearchField() {
        return this.f17810p;
    }

    @Override // W9.m
    public final p getTitle() {
        return this.f17811q;
    }

    @Override // W9.m
    public final q getTopAppBarViewStyle() {
        return this.f17814t;
    }

    public final int hashCode() {
        int hashCode = (this.f17814t.hashCode() + AbstractC1704b.e(this.f17813s, AbstractC1704b.e(this.f17812r, AbstractC1704b.e(this.f17811q, (this.f17810p.hashCode() + B.h((this.n.hashCode() + ((this.m.hashCode() + (this.f17808l.hashCode() * 31)) * 31)) * 31, 31, this.f17809o)) * 31, 31), 31), 31)) * 31;
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f17816w) + B.f(B.f(hashCode, 31, this.u), 31, this.f17815v);
    }

    public final String toString() {
        String i10 = C0076u.i(this.u);
        String i11 = C0076u.i(this.f17815v);
        String i12 = C0076u.i(this.f17816w);
        StringBuilder sb2 = new StringBuilder("CountryPickerViewState(emoji=");
        sb2.append(this.f17808l);
        sb2.append(", countryName=");
        sb2.append(this.m);
        sb2.append(", dialingCode=");
        sb2.append(this.n);
        sb2.append(", isRTL=");
        sb2.append(this.f17809o);
        sb2.append(", searchField=");
        sb2.append(this.f17810p);
        sb2.append(", title=");
        sb2.append(this.f17811q);
        sb2.append(", notFoundViewTitle=");
        sb2.append(this.f17812r);
        sb2.append(", notFoundViewSubtitle=");
        sb2.append(this.f17813s);
        sb2.append(", topAppBarViewStyle=");
        sb2.append(this.f17814t);
        sb2.append(", containerColor=");
        sb2.append(i10);
        sb2.append(", selectedRadioButtonColor=");
        return B.r(sb2, i11, ", unSelectedRadioButtonColor=", i12, ")");
    }
}
