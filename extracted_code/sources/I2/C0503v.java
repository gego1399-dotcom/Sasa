package I2;

import C2.InterfaceC0220m;

/* renamed from: I2.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0503v implements InterfaceC0220m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7366b;

    public /* synthetic */ C0503v(boolean z5, int i10) {
        this.f7365a = i10;
        this.f7366b = z5;
    }

    @Override // C2.InterfaceC0220m
    public final void invoke(Object obj) {
        switch (this.f7365a) {
            case 0:
                ((z2.K) obj).onShuffleModeEnabledChanged(this.f7366b);
                break;
            default:
                ((z2.K) obj).onSkipSilenceEnabledChanged(this.f7366b);
                break;
        }
    }
}
