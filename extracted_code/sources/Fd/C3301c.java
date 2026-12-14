package fd;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fd.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3301c {

    /* renamed from: b, reason: collision with root package name */
    public static final C3301c f44660b = new C3301c("login");

    /* renamed from: c, reason: collision with root package name */
    public static final C3301c f44661c = new C3301c("signup");

    /* renamed from: a, reason: collision with root package name */
    public final String f44662a;

    public C3301c(String str) {
        this.f44662a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3301c) && Intrinsics.areEqual(this.f44662a, ((C3301c) obj).f44662a);
    }

    public final int hashCode() {
        return this.f44662a.hashCode();
    }

    public final String toString() {
        String str = this.f44662a;
        return C.u(new StringBuilder(String.valueOf(str).length() + 24), "RecaptchaAction(action=", str, ")");
    }
}
