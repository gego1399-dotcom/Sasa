package J9;

import com.checkout.components.interfaces.model.contact.Country;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8391a;

    /* renamed from: b, reason: collision with root package name */
    public final W9.p f8392b;

    /* renamed from: c, reason: collision with root package name */
    public final W9.e f8393c;

    /* renamed from: d, reason: collision with root package name */
    public final W9.e f8394d;

    /* renamed from: e, reason: collision with root package name */
    public final W9.e f8395e;

    /* renamed from: f, reason: collision with root package name */
    public final W9.p f8396f;

    /* renamed from: g, reason: collision with root package name */
    public final W9.p f8397g;

    /* renamed from: h, reason: collision with root package name */
    public final W9.p f8398h;

    /* renamed from: i, reason: collision with root package name */
    public final W9.p f8399i;

    /* renamed from: j, reason: collision with root package name */
    public final W9.p f8400j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f8401k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f8402l;
    public final boolean m;
    public final boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final Country f8403o;

    public u(boolean z5, W9.p pVar, W9.e eVar, W9.e eVar2, W9.e eVar3, W9.p prefilledEmailLabelViewItem, W9.p pVar2, W9.p prefilledPhoneLabelViewItem, W9.p pVar3, W9.p pVar4, boolean z6, boolean z10, boolean z11, boolean z12, Country country) {
        Intrinsics.d(prefilledEmailLabelViewItem, "prefilledEmailLabelViewItem");
        Intrinsics.d(prefilledPhoneLabelViewItem, "prefilledPhoneLabelViewItem");
        Intrinsics.d(country, "country");
        this.f8391a = z5;
        this.f8392b = pVar;
        this.f8393c = eVar;
        this.f8394d = eVar2;
        this.f8395e = eVar3;
        this.f8396f = prefilledEmailLabelViewItem;
        this.f8397g = pVar2;
        this.f8398h = prefilledPhoneLabelViewItem;
        this.f8399i = pVar3;
        this.f8400j = pVar4;
        this.f8401k = z6;
        this.f8402l = z10;
        this.m = z11;
        this.n = z12;
        this.f8403o = country;
    }

    public static u a(u uVar, boolean z5, Country country, int i10) {
        boolean z6 = (i10 & 1) != 0 ? uVar.f8391a : z5;
        W9.p pVar = uVar.f8392b;
        W9.e eVar = uVar.f8393c;
        W9.e eVar2 = uVar.f8394d;
        W9.e eVar3 = uVar.f8395e;
        W9.p prefilledEmailLabelViewItem = uVar.f8396f;
        W9.p pVar2 = uVar.f8397g;
        W9.p prefilledPhoneLabelViewItem = uVar.f8398h;
        W9.p pVar3 = uVar.f8399i;
        W9.p pVar4 = uVar.f8400j;
        boolean z10 = (i10 & 1024) != 0 ? uVar.f8401k : false;
        boolean z11 = (i10 & 2048) != 0 ? uVar.f8402l : false;
        boolean z12 = uVar.m;
        boolean z13 = uVar.n;
        Country country2 = (i10 & 16384) != 0 ? uVar.f8403o : country;
        uVar.getClass();
        Intrinsics.d(prefilledEmailLabelViewItem, "prefilledEmailLabelViewItem");
        Intrinsics.d(prefilledPhoneLabelViewItem, "prefilledPhoneLabelViewItem");
        Intrinsics.d(country2, "country");
        return new u(z6, pVar, eVar, eVar2, eVar3, prefilledEmailLabelViewItem, pVar2, prefilledPhoneLabelViewItem, pVar3, pVar4, z10, z11, z12, z13, country2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f8391a == uVar.f8391a && Intrinsics.areEqual(this.f8392b, uVar.f8392b) && Intrinsics.areEqual(this.f8393c, uVar.f8393c) && Intrinsics.areEqual(this.f8394d, uVar.f8394d) && Intrinsics.areEqual(this.f8395e, uVar.f8395e) && Intrinsics.areEqual(this.f8396f, uVar.f8396f) && Intrinsics.areEqual(this.f8397g, uVar.f8397g) && Intrinsics.areEqual(this.f8398h, uVar.f8398h) && Intrinsics.areEqual(this.f8399i, uVar.f8399i) && Intrinsics.areEqual(this.f8400j, uVar.f8400j) && this.f8401k == uVar.f8401k && this.f8402l == uVar.f8402l && this.m == uVar.m && this.n == uVar.n && this.f8403o == uVar.f8403o;
    }

    public final int hashCode() {
        return this.f8403o.hashCode() + A.B.h(A.B.h(A.B.h(A.B.h(AbstractC1704b.e(this.f8400j, AbstractC1704b.e(this.f8399i, q1.o.c(this.f8398h, AbstractC1704b.e(this.f8397g, q1.o.c(this.f8396f, (this.f8395e.hashCode() + ((this.f8394d.hashCode() + ((this.f8393c.hashCode() + AbstractC1704b.e(this.f8392b, Boolean.hashCode(this.f8391a) * 31, 31)) * 31)) * 31)) * 31), 31)), 31), 31), 31, this.f8401k), 31, this.f8402l), 31, this.m), 31, this.n);
    }

    public final String toString() {
        return "SaveCardViewState(isChecked=" + this.f8391a + ", saveCardLabelItem=" + this.f8392b + ", emailViewItem=" + this.f8393c + ", phoneNumberViewItem=" + this.f8394d + ", countryCodeViewItem=" + this.f8395e + ", prefilledEmailLabelViewItem=" + this.f8396f + ", prefilledEmailTextViewItem=" + this.f8397g + ", prefilledPhoneLabelViewItem=" + this.f8398h + ", prefilledPhoneTextViewItem=" + this.f8399i + ", editLabelViewItem=" + this.f8400j + ", showPrefilledEmailView=" + this.f8401k + ", showPrefilledPhoneView=" + this.f8402l + ", hideEmailField=" + this.m + ", hidePhoneField=" + this.n + ", country=" + this.f8403o + ")";
    }
}
