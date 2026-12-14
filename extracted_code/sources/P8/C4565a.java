package p8;

import W7.x;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

/* renamed from: p8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4565a {

    /* renamed from: a, reason: collision with root package name */
    public final x f53855a;

    /* renamed from: b, reason: collision with root package name */
    public final e f53856b;

    /* renamed from: c, reason: collision with root package name */
    public final e f53857c;

    /* renamed from: d, reason: collision with root package name */
    public final Function2 f53858d;

    /* renamed from: e, reason: collision with root package name */
    public final C4557b f53859e;

    public C4565a(x xVar, e eVar, e eVar2, C4557b c4557b, C4557b c4557b2) {
        this.f53855a = xVar;
        this.f53856b = eVar;
        this.f53857c = eVar2;
        this.f53858d = c4557b;
        this.f53859e = c4557b2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4565a)) {
            return false;
        }
        C4565a c4565a = (C4565a) obj;
        return Intrinsics.areEqual(this.f53855a, c4565a.f53855a) && Intrinsics.areEqual(this.f53856b, c4565a.f53856b) && Intrinsics.areEqual(this.f53857c, c4565a.f53857c) && Intrinsics.areEqual(this.f53858d, c4565a.f53858d) && Intrinsics.areEqual(this.f53859e, c4565a.f53859e);
    }

    public final int hashCode() {
        int hashCode = (this.f53857c.hashCode() + ((this.f53856b.hashCode() + (this.f53855a.hashCode() * 31)) * 31)) * 31;
        Function2 function2 = this.f53858d;
        return this.f53859e.hashCode() + ((hashCode + (function2 == null ? 0 : function2.hashCode())) * 31);
    }

    public final String toString() {
        return "BlendedRememberMeConsent(storedCardRememberMeAuthentication=" + this.f53855a + ", storedCardRow=" + this.f53856b + ", newCardRow=" + this.f53857c + ", listFooter=" + this.f53858d + ", contentHost=" + this.f53859e + ")";
    }
}
