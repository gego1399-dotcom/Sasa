package m9;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final C4557b f51739a;

    /* renamed from: b, reason: collision with root package name */
    public final k f51740b;

    /* renamed from: c, reason: collision with root package name */
    public final k f51741c;

    /* renamed from: d, reason: collision with root package name */
    public final k f51742d;

    /* renamed from: e, reason: collision with root package name */
    public final Function2 f51743e;

    /* renamed from: f, reason: collision with root package name */
    public final Kj.n f51744f;

    public m(C4557b c4557b, k kVar, k kVar2, k kVar3, Function2 function2, Kj.n nVar) {
        this.f51739a = c4557b;
        this.f51740b = kVar;
        this.f51741c = kVar2;
        this.f51742d = kVar3;
        this.f51743e = function2;
        this.f51744f = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f51739a, mVar.f51739a) && Intrinsics.areEqual(this.f51740b, mVar.f51740b) && Intrinsics.areEqual(this.f51741c, mVar.f51741c) && Intrinsics.areEqual(this.f51742d, mVar.f51742d) && Intrinsics.areEqual(this.f51743e, mVar.f51743e) && Intrinsics.areEqual(this.f51744f, mVar.f51744f);
    }

    public final int hashCode() {
        int hashCode = this.f51739a.hashCode() * 31;
        k kVar = this.f51740b;
        int hashCode2 = (hashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        k kVar2 = this.f51741c;
        int hashCode3 = (hashCode2 + (kVar2 == null ? 0 : kVar2.hashCode())) * 31;
        k kVar3 = this.f51742d;
        int hashCode4 = (hashCode3 + (kVar3 == null ? 0 : kVar3.hashCode())) * 31;
        Function2 function2 = this.f51743e;
        int hashCode5 = (hashCode4 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Kj.n nVar = this.f51744f;
        return hashCode5 + (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        return "StoredCardSlots(newCardView=" + this.f51739a + ", defaultRowConsent=" + this.f51740b + ", storedCardRowConsent=" + this.f51741c + ", newCardRowConsent=" + this.f51742d + ", listConsentFooter=" + this.f51743e + ", contentHost=" + this.f51744f + ")";
    }
}
