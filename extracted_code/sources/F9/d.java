package F9;

import F.Z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f5012a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f5013b;

    /* renamed from: c, reason: collision with root package name */
    public final Function0 f5014c;

    /* renamed from: d, reason: collision with root package name */
    public final Function0 f5015d;

    static {
        new d(new Z(2), new Z(3), new E5.c(10), new E5.c(11));
    }

    public d(Function1 function1, Function1 function12, Function0 function0, Function0 function02) {
        this.f5012a = function1;
        this.f5013b = function12;
        this.f5014c = function0;
        this.f5015d = function02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f5012a, dVar.f5012a) && Intrinsics.areEqual(this.f5013b, dVar.f5013b) && Intrinsics.areEqual(this.f5014c, dVar.f5014c) && Intrinsics.areEqual(this.f5015d, dVar.f5015d);
    }

    public final int hashCode() {
        return this.f5015d.hashCode() + ((this.f5014c.hashCode() + ((this.f5013b.hashCode() + (this.f5012a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RememberMeContactFieldsActions(onEmailChange=" + this.f5012a + ", onPhoneNumberChange=" + this.f5013b + ", onEmailEditClick=" + this.f5014c + ", onPhoneEditClick=" + this.f5015d + ")";
    }
}
