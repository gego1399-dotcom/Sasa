package z2;

import java.io.IOException;

/* loaded from: classes3.dex */
public class F extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f58764a;

    /* renamed from: b, reason: collision with root package name */
    public final int f58765b;

    public F(int i10, String str, Throwable th2, boolean z5) {
        super(str, th2);
        this.f58764a = z5;
        this.f58765b = i10;
    }

    public static F a(RuntimeException runtimeException, String str) {
        return new F(1, str, runtimeException, true);
    }

    public static F b(String str, Exception exc) {
        return new F(4, str, exc, true);
    }

    public static F c(String str) {
        return new F(1, str, null, false);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(message != null ? message.concat(" ") : "");
        sb2.append("{contentIsMalformed=");
        sb2.append(this.f58764a);
        sb2.append(", dataType=");
        return Rh.C.k(this.f58765b, "}", sb2);
    }
}
