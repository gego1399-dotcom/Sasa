package F9;

import A.B;
import W9.p;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f5044a;

    /* renamed from: b, reason: collision with root package name */
    public final p f5045b;

    /* renamed from: c, reason: collision with root package name */
    public final p f5046c;

    /* renamed from: d, reason: collision with root package name */
    public final p f5047d;

    /* renamed from: e, reason: collision with root package name */
    public final W9.a f5048e;

    /* renamed from: f, reason: collision with root package name */
    public final p f5049f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5050g;

    /* renamed from: h, reason: collision with root package name */
    public final Z9.c f5051h;

    /* renamed from: i, reason: collision with root package name */
    public final List f5052i;

    /* renamed from: j, reason: collision with root package name */
    public final SavedCardRowItem f5053j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f5054k;

    public i(String str, p pVar, p pVar2, p pVar3, W9.a aVar, p pVar4, boolean z5, Z9.c overflowImageStyle, List list, SavedCardRowItem addCardItem, boolean z6) {
        Intrinsics.d(overflowImageStyle, "overflowImageStyle");
        Intrinsics.d(addCardItem, "addCardItem");
        this.f5044a = str;
        this.f5045b = pVar;
        this.f5046c = pVar2;
        this.f5047d = pVar3;
        this.f5048e = aVar;
        this.f5049f = pVar4;
        this.f5050g = z5;
        this.f5051h = overflowImageStyle;
        this.f5052i = list;
        this.f5053j = addCardItem;
        this.f5054k = z6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    public static i a(i iVar, String str, p pVar, boolean z5, ArrayList arrayList, int i10) {
        String str2 = (i10 & 1) != 0 ? iVar.f5044a : str;
        p pVar2 = iVar.f5045b;
        p pVar3 = (i10 & 4) != 0 ? iVar.f5046c : pVar;
        p pVar4 = iVar.f5047d;
        W9.a aVar = iVar.f5048e;
        p pVar5 = iVar.f5049f;
        boolean z6 = (i10 & 64) != 0 ? iVar.f5050g : z5;
        Z9.c overflowImageStyle = iVar.f5051h;
        ArrayList arrayList2 = (i10 & 256) != 0 ? iVar.f5052i : arrayList;
        SavedCardRowItem addCardItem = iVar.f5053j;
        boolean z10 = iVar.f5054k;
        iVar.getClass();
        Intrinsics.d(overflowImageStyle, "overflowImageStyle");
        Intrinsics.d(addCardItem, "addCardItem");
        return new i(str2, pVar2, pVar3, pVar4, aVar, pVar5, z6, overflowImageStyle, arrayList2, addCardItem, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual(this.f5044a, iVar.f5044a) && Intrinsics.areEqual(this.f5045b, iVar.f5045b) && Intrinsics.areEqual(this.f5046c, iVar.f5046c) && Intrinsics.areEqual(this.f5047d, iVar.f5047d) && Intrinsics.areEqual(this.f5048e, iVar.f5048e) && Intrinsics.areEqual(this.f5049f, iVar.f5049f) && this.f5050g == iVar.f5050g && Intrinsics.areEqual(this.f5051h, iVar.f5051h) && Intrinsics.areEqual(this.f5052i, iVar.f5052i) && Intrinsics.areEqual(this.f5053j, iVar.f5053j) && this.f5054k == iVar.f5054k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5054k) + ((this.f5053j.hashCode() + B.g((this.f5051h.hashCode() + B.h(AbstractC1704b.e(this.f5049f, (this.f5048e.hashCode() + AbstractC1704b.e(this.f5047d, AbstractC1704b.e(this.f5046c, AbstractC1704b.e(this.f5045b, this.f5044a.hashCode() * 31, 31), 31), 31)) * 31, 31), 31, this.f5050g)) * 31, 31, this.f5052i)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WalletScreenViewState(selectedMethodId=");
        sb2.append(this.f5044a);
        sb2.append(", emailItem=");
        sb2.append(this.f5045b);
        sb2.append(", errorLabelViewItem=");
        sb2.append(this.f5046c);
        sb2.append(", logoutItem=");
        sb2.append(this.f5047d);
        sb2.append(", buttonItem=");
        sb2.append(this.f5048e);
        sb2.append(", defaultPaymentItem=");
        sb2.append(this.f5049f);
        sb2.append(", defaultPaymentChecked=");
        sb2.append(this.f5050g);
        sb2.append(", overflowImageStyle=");
        sb2.append(this.f5051h);
        sb2.append(", walletListItems=");
        sb2.append(this.f5052i);
        sb2.append(", addCardItem=");
        sb2.append(this.f5053j);
        sb2.append(", showPayButton=");
        return AbstractC3533l.l(sb2, this.f5054k, ")");
    }
}
