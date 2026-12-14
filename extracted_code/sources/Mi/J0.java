package mi;

import android.webkit.JsResult;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final /* synthetic */ class J0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51942a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M0 f51943b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JsResult f51944c;

    public /* synthetic */ J0(M0 m02, JsResult jsResult, int i10) {
        this.f51942a = i10;
        this.f51943b = m02;
        this.f51944c = jsResult;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        A0 a02 = (A0) obj;
        switch (this.f51942a) {
            case 0:
                if (!a02.f51917d) {
                    boolean equals = Boolean.TRUE.equals(a02.f51915b);
                    JsResult jsResult = this.f51944c;
                    if (!equals) {
                        jsResult.cancel();
                        break;
                    } else {
                        jsResult.confirm();
                        break;
                    }
                } else {
                    Gl.C c2 = this.f51943b.f51953b.f52043a;
                    Throwable th2 = a02.f51916c;
                    Objects.requireNonNull(th2);
                    c2.getClass();
                    Gl.C.i(th2);
                    break;
                }
            default:
                if (!a02.f51917d) {
                    this.f51944c.confirm();
                    break;
                } else {
                    Gl.C c4 = this.f51943b.f51953b.f52043a;
                    Throwable th3 = a02.f51916c;
                    Objects.requireNonNull(th3);
                    c4.getClass();
                    Gl.C.i(th3);
                    break;
                }
        }
        return null;
    }
}
