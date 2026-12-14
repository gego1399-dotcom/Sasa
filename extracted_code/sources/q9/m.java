package q9;

import Na.X;
import e.y;

/* loaded from: classes3.dex */
public final class m extends y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f54342b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X f54343c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, X x10) {
        super(true);
        this.f54342b = nVar;
        this.f54343c = x10;
    }

    @Override // e.y
    public final void handleOnBackPressed() {
        X x10 = this.f54343c;
        if (x10.canGoBack()) {
            x10.goBack();
            return;
        }
        n nVar = this.f54342b;
        nVar.f54346c.invoke(nVar.f54347d.b("dismissed", "user_back_press"));
        nVar.c();
    }
}
