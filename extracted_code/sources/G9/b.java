package G9;

import W9.p;
import com.checkout.components.interfaces.model.rememberme.HintType;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final p f5675a;

    /* renamed from: b, reason: collision with root package name */
    public final p f5676b;

    /* renamed from: c, reason: collision with root package name */
    public final p f5677c;

    /* renamed from: d, reason: collision with root package name */
    public final p f5678d;

    /* renamed from: e, reason: collision with root package name */
    public final p f5679e;

    /* renamed from: f, reason: collision with root package name */
    public final p f5680f;

    /* renamed from: g, reason: collision with root package name */
    public final p f5681g;

    /* renamed from: h, reason: collision with root package name */
    public final p f5682h;

    /* renamed from: i, reason: collision with root package name */
    public final p f5683i;

    /* renamed from: j, reason: collision with root package name */
    public final p f5684j;

    /* renamed from: k, reason: collision with root package name */
    public final p f5685k;

    /* renamed from: l, reason: collision with root package name */
    public final p f5686l;
    public final p m;
    public final p n;

    /* renamed from: o, reason: collision with root package name */
    public final p f5687o;

    /* renamed from: p, reason: collision with root package name */
    public final p f5688p;

    public b(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, p pVar9, p pVar10, p pVar11, p pVar12, p pVar13, p pVar14, p pVar15, p pVar16) {
        this.f5675a = pVar;
        this.f5676b = pVar2;
        this.f5677c = pVar3;
        this.f5678d = pVar4;
        this.f5679e = pVar5;
        this.f5680f = pVar6;
        this.f5681g = pVar7;
        this.f5682h = pVar8;
        this.f5683i = pVar9;
        this.f5684j = pVar10;
        this.f5685k = pVar11;
        this.f5686l = pVar12;
        this.m = pVar13;
        this.n = pVar14;
        this.f5687o = pVar15;
        this.f5688p = pVar16;
    }

    public final p a(HintType type) {
        Intrinsics.d(type, "type");
        int i10 = a.f5674a[type.ordinal()];
        if (i10 == 1) {
            return this.f5676b;
        }
        if (i10 == 2) {
            return this.f5677c;
        }
        if (i10 == 3) {
            return this.f5678d;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f5675a, bVar.f5675a) && Intrinsics.areEqual(this.f5676b, bVar.f5676b) && Intrinsics.areEqual(this.f5677c, bVar.f5677c) && Intrinsics.areEqual(this.f5678d, bVar.f5678d) && Intrinsics.areEqual(this.f5679e, bVar.f5679e) && Intrinsics.areEqual(this.f5680f, bVar.f5680f) && Intrinsics.areEqual(this.f5681g, bVar.f5681g) && Intrinsics.areEqual(this.f5682h, bVar.f5682h) && Intrinsics.areEqual(this.f5683i, bVar.f5683i) && Intrinsics.areEqual(this.f5684j, bVar.f5684j) && Intrinsics.areEqual(this.f5685k, bVar.f5685k) && Intrinsics.areEqual(this.f5686l, bVar.f5686l) && Intrinsics.areEqual(this.m, bVar.m) && Intrinsics.areEqual(this.n, bVar.n) && Intrinsics.areEqual(this.f5687o, bVar.f5687o) && Intrinsics.areEqual(this.f5688p, bVar.f5688p);
    }

    public final int hashCode() {
        return this.f5688p.hashCode() + AbstractC1704b.e(this.f5687o, AbstractC1704b.e(this.n, AbstractC1704b.e(this.m, AbstractC1704b.e(this.f5686l, AbstractC1704b.e(this.f5685k, AbstractC1704b.e(this.f5684j, AbstractC1704b.e(this.f5683i, AbstractC1704b.e(this.f5682h, AbstractC1704b.e(this.f5681g, AbstractC1704b.e(this.f5680f, AbstractC1704b.e(this.f5679e, AbstractC1704b.e(this.f5678d, AbstractC1704b.e(this.f5677c, AbstractC1704b.e(this.f5676b, this.f5675a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "AuthenticationScreenStyle(headingItem=" + this.f5675a + ", descriptionEmailItem=" + this.f5676b + ", descriptionPhoneItem=" + this.f5677c + ", descriptionWhatsappItem=" + this.f5678d + ", phoneDescriptionItem=" + this.f5679e + ", phoneButtonTextItem=" + this.f5680f + ", whatsappButtonTextItem=" + this.f5681g + ", resendEmailItem=" + this.f5682h + ", differentMethodItem=" + this.f5683i + ", emailItem=" + this.f5684j + ", changeItem=" + this.f5685k + ", otpErrorItem=" + this.f5686l + ", otpResendDescriptionItem=" + this.m + ", otpResendCtaItem=" + this.n + ", getToKnowUsItem=" + this.f5687o + ", continueWithoutSavedDetailsItem=" + this.f5688p + ")";
    }
}
