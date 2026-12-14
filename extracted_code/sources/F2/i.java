package F2;

import java.io.IOException;

/* loaded from: classes3.dex */
public class i extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public final int f4826a;

    public i(int i10) {
        this.f4826a = i10;
    }

    public i(int i10, Throwable th2) {
        super(th2);
        this.f4826a = i10;
    }

    public i(String str, int i10) {
        super(str);
        this.f4826a = i10;
    }

    public i(int i10, Exception exc, String str) {
        super(str, exc);
        this.f4826a = i10;
    }
}
