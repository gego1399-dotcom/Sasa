package F2;

import android.content.Context;

/* loaded from: classes.dex */
public final class m implements InterfaceC0374g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4851a;

    /* renamed from: b, reason: collision with root package name */
    public final o f4852b;

    public m(Context context) {
        this(context, new o());
    }

    @Override // F2.InterfaceC0374g
    public final InterfaceC0375h a() {
        return new n(this.f4851a, this.f4852b.a());
    }

    public m(Context context, o oVar) {
        this.f4851a = context.getApplicationContext();
        this.f4852b = oVar;
    }
}
