package Hh;

/* renamed from: Hh.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0452h extends e.y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacks2C0456l f6555b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0452h(ComponentCallbacks2C0456l componentCallbacks2C0456l) {
        super(true);
        this.f6555b = componentCallbacks2C0456l;
    }

    @Override // e.y
    public final void handleOnBackPressed() {
        this.f6555b.f0();
    }
}
