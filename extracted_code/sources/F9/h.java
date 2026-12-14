package F9;

import W9.p;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final p f5033a;

    /* renamed from: b, reason: collision with root package name */
    public final p f5034b;

    /* renamed from: c, reason: collision with root package name */
    public final p f5035c;

    /* renamed from: d, reason: collision with root package name */
    public final p f5036d;

    /* renamed from: e, reason: collision with root package name */
    public final W9.a f5037e;

    /* renamed from: f, reason: collision with root package name */
    public final Z9.c f5038f;

    /* renamed from: g, reason: collision with root package name */
    public final p f5039g;

    /* renamed from: h, reason: collision with root package name */
    public final p f5040h;

    /* renamed from: i, reason: collision with root package name */
    public final p f5041i;

    /* renamed from: j, reason: collision with root package name */
    public final p f5042j;

    /* renamed from: k, reason: collision with root package name */
    public final Z9.c f5043k;

    public h(p pVar, p pVar2, p pVar3, p pVar4, W9.a aVar, Z9.c overflowImageStyle, p pVar5, p pVar6, p pVar7, p pVar8, Z9.c infoImageStyle) {
        Intrinsics.d(overflowImageStyle, "overflowImageStyle");
        Intrinsics.d(infoImageStyle, "infoImageStyle");
        this.f5033a = pVar;
        this.f5034b = pVar2;
        this.f5035c = pVar3;
        this.f5036d = pVar4;
        this.f5037e = aVar;
        this.f5038f = overflowImageStyle;
        this.f5039g = pVar5;
        this.f5040h = pVar6;
        this.f5041i = pVar7;
        this.f5042j = pVar8;
        this.f5043k = infoImageStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f5033a, hVar.f5033a) && Intrinsics.areEqual(this.f5034b, hVar.f5034b) && Intrinsics.areEqual(this.f5035c, hVar.f5035c) && Intrinsics.areEqual(this.f5036d, hVar.f5036d) && Intrinsics.areEqual(this.f5037e, hVar.f5037e) && Intrinsics.areEqual(this.f5038f, hVar.f5038f) && Intrinsics.areEqual(this.f5039g, hVar.f5039g) && Intrinsics.areEqual(this.f5040h, hVar.f5040h) && Intrinsics.areEqual(this.f5041i, hVar.f5041i) && Intrinsics.areEqual(this.f5042j, hVar.f5042j) && Intrinsics.areEqual(this.f5043k, hVar.f5043k);
    }

    public final int hashCode() {
        return this.f5043k.hashCode() + AbstractC1704b.e(this.f5042j, AbstractC1704b.e(this.f5041i, AbstractC1704b.e(this.f5040h, AbstractC1704b.e(this.f5039g, (this.f5038f.hashCode() + ((this.f5037e.hashCode() + AbstractC1704b.e(this.f5036d, AbstractC1704b.e(this.f5035c, AbstractC1704b.e(this.f5034b, this.f5033a.hashCode() * 31, 31), 31), 31)) * 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "WalletScreenStyle(emailItem=" + this.f5033a + ", errorLabelViewItem=" + this.f5034b + ", logoutItem=" + this.f5035c + ", defaultPaymentItem=" + this.f5036d + ", buttonItem=" + this.f5037e + ", overflowImageStyle=" + this.f5038f + ", expiredLabelViewItem=" + this.f5039g + ", defaultLabelViewItem=" + this.f5040h + ", textLabelViewItem=" + this.f5041i + ", infoLabelViewItem=" + this.f5042j + ", infoImageStyle=" + this.f5043k + ")";
    }
}
