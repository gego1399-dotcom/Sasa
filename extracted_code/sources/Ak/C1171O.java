package ak;

import Qk.AbstractC0744z;

/* renamed from: ak.O, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1171O implements Kk.d, InterfaceC1170N {

    /* renamed from: b, reason: collision with root package name */
    public static final C1171O f20015b = new C1171O(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C1171O f20016c = new C1171O(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20017a;

    public /* synthetic */ C1171O(int i10) {
        this.f20017a = i10;
    }

    @Override // Kk.d
    public AbstractC0744z getType() {
        switch (this.f20017a) {
            case 2:
                throw new IllegalStateException("This method should not be called");
            case 3:
                throw new IllegalStateException("This method should not be called");
            default:
                throw new IllegalStateException("This method should not be called");
        }
    }

    public String toString() {
        switch (this.f20017a) {
            case 6:
                return "NO_SOURCE";
            default:
                return super.toString();
        }
    }
}
