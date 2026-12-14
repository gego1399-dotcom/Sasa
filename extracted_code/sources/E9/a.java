package E9;

import K8.c;
import Y8.b;
import com.checkout.components.interfaces.insight.LogLevel;
import kotlin.jvm.internal.Intrinsics;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final c f4152a;

    public a(c cVar) {
        this.f4152a = cVar;
    }

    @Override // Y8.b
    public final void b(String str, String str2, String message, String str3) {
        Intrinsics.d(message, "message");
        c.c(this.f4152a, str, str2, message, str3, 16);
    }

    @Override // Y8.b
    public final void c() {
        C4910c.g((C4910c) this.f4152a, LogLevel.WARN, "Invalid email format", null, 12);
    }
}
