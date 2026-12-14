package oh;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import za.f;

/* loaded from: classes.dex */
public final class c extends f {

    /* renamed from: c, reason: collision with root package name */
    public final C4524b f53534c;

    /* renamed from: d, reason: collision with root package name */
    public final MethodCall f53535d;

    public c(MethodCall methodCall, MethodChannel.Result result) {
        super(25);
        this.f53535d = methodCall;
        this.f53534c = new C4524b(result);
    }

    @Override // za.f
    public final Object V(String str) {
        return this.f53535d.a(str);
    }

    @Override // za.f
    public final String X() {
        return this.f53535d.f47337a;
    }

    @Override // za.f
    public final d a0() {
        return this.f53534c;
    }

    @Override // za.f
    public final boolean e0() {
        return this.f53535d.b("transactionId");
    }
}
