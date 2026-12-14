package G9;

import A.B;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f5695a;

    /* renamed from: b, reason: collision with root package name */
    public final HintItem f5696b;

    /* renamed from: c, reason: collision with root package name */
    public final HintItem f5697c;

    /* renamed from: d, reason: collision with root package name */
    public final HintItem f5698d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f5699e;

    /* renamed from: f, reason: collision with root package name */
    public final b f5700f;

    public e(String email, HintItem hintItem, HintItem hintItem2, HintItem hintItem3, boolean z5, b style) {
        Intrinsics.d(email, "email");
        Intrinsics.d(style, "style");
        this.f5695a = email;
        this.f5696b = hintItem;
        this.f5697c = hintItem2;
        this.f5698d = hintItem3;
        this.f5699e = z5;
        this.f5700f = style;
    }

    public static e a(e eVar, boolean z5) {
        String email = eVar.f5695a;
        HintItem hintItem = eVar.f5696b;
        HintItem hintItem2 = eVar.f5697c;
        HintItem hintItem3 = eVar.f5698d;
        b style = eVar.f5700f;
        eVar.getClass();
        Intrinsics.d(email, "email");
        Intrinsics.d(style, "style");
        return new e(email, hintItem, hintItem2, hintItem3, z5, style);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f5695a, eVar.f5695a) && Intrinsics.areEqual(this.f5696b, eVar.f5696b) && Intrinsics.areEqual(this.f5697c, eVar.f5697c) && Intrinsics.areEqual(this.f5698d, eVar.f5698d) && this.f5699e == eVar.f5699e && Intrinsics.areEqual(this.f5700f, eVar.f5700f);
    }

    public final int hashCode() {
        int hashCode = this.f5695a.hashCode() * 31;
        HintItem hintItem = this.f5696b;
        int hashCode2 = (hashCode + (hintItem == null ? 0 : hintItem.hashCode())) * 31;
        HintItem hintItem2 = this.f5697c;
        int hashCode3 = (hashCode2 + (hintItem2 == null ? 0 : hintItem2.hashCode())) * 31;
        HintItem hintItem3 = this.f5698d;
        return this.f5700f.hashCode() + B.h((hashCode3 + (hintItem3 != null ? hintItem3.hashCode() : 0)) * 31, 31, this.f5699e);
    }

    public final String toString() {
        return "ChallengeViewState(email=" + this.f5695a + ", whatsappHint=" + this.f5696b + ", emailHint=" + this.f5697c + ", phoneHint=" + this.f5698d + ", isLoading=" + this.f5699e + ", style=" + this.f5700f + ")";
    }
}
