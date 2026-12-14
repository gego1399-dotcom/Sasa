package Y9;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f18687a;

    /* renamed from: b, reason: collision with root package name */
    public final d f18688b;

    public a(b inputFieldState, d errorState) {
        Intrinsics.d(inputFieldState, "inputFieldState");
        Intrinsics.d(errorState, "errorState");
        this.f18687a = inputFieldState;
        this.f18688b = errorState;
    }

    public static a a(a aVar, b bVar) {
        d errorState = aVar.f18688b;
        aVar.getClass();
        Intrinsics.d(errorState, "errorState");
        return new a(bVar, errorState);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f18687a, aVar.f18687a) && Intrinsics.areEqual(this.f18688b, aVar.f18688b);
    }

    public final int hashCode() {
        return this.f18688b.hashCode() + (this.f18687a.hashCode() * 31);
    }

    public final String toString() {
        return "InputComponentState(inputFieldState=" + this.f18687a + ", errorState=" + this.f18688b + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a() {
        this(new b(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31), new d(null, 7));
    }
}
