package p8;

import V7.q;
import com.checkout.components.interfaces.model.paymentsession.StoredCardConsentType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final StoredCardConsentType f53882a;

    /* renamed from: b, reason: collision with root package name */
    public final Function2 f53883b;

    /* renamed from: c, reason: collision with root package name */
    public final Function2 f53884c;

    /* renamed from: d, reason: collision with root package name */
    public final Function2 f53885d;

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f53886e;

    /* renamed from: f, reason: collision with root package name */
    public final Function1 f53887f;

    public e(StoredCardConsentType consentType, Function2 function2, Function2 function22, Function2 function23, Function1 function1, Function1 function12) {
        Intrinsics.d(consentType, "consentType");
        this.f53882a = consentType;
        this.f53883b = function2;
        this.f53884c = function22;
        this.f53885d = function23;
        this.f53886e = function1;
        this.f53887f = function12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r6v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v3, types: [kotlin.jvm.functions.Function1] */
    public static e a(e eVar, C4557b c4557b, C4557b c4557b2, C4557b c4557b3, q qVar, q qVar2, int i10) {
        Function2 function2 = c4557b2;
        StoredCardConsentType consentType = eVar.f53882a;
        if ((i10 & 4) != 0) {
            function2 = eVar.f53884c;
        }
        C4557b c4557b4 = c4557b3;
        if ((i10 & 8) != 0) {
            c4557b4 = eVar.f53885d;
        }
        q qVar3 = qVar;
        if ((i10 & 16) != 0) {
            qVar3 = eVar.f53886e;
        }
        q qVar4 = qVar2;
        if ((i10 & 32) != 0) {
            qVar4 = eVar.f53887f;
        }
        q qVar5 = qVar4;
        Intrinsics.d(consentType, "consentType");
        q qVar6 = qVar3;
        return new e(consentType, c4557b, function2, c4557b4, qVar6, qVar5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f53882a == eVar.f53882a && Intrinsics.areEqual(this.f53883b, eVar.f53883b) && Intrinsics.areEqual(this.f53884c, eVar.f53884c) && Intrinsics.areEqual(this.f53885d, eVar.f53885d) && Intrinsics.areEqual(this.f53886e, eVar.f53886e) && Intrinsics.areEqual(this.f53887f, eVar.f53887f);
    }

    public final int hashCode() {
        int hashCode = (this.f53884c.hashCode() + ((this.f53883b.hashCode() + (this.f53882a.hashCode() * 31)) * 31)) * 31;
        Function2 function2 = this.f53885d;
        return this.f53887f.hashCode() + ((this.f53886e.hashCode() + ((hashCode + (function2 == null ? 0 : function2.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "RememberMeConsentContent(consentType=" + this.f53882a + ", abovePayButton=" + this.f53883b + ", belowPayButtonOnDefaultRow=" + this.f53884c + ", belowPayButtonOnListRow=" + this.f53885d + ", validateForSubmission=" + this.f53886e + ", isValid=" + this.f53887f + ")";
    }
}
