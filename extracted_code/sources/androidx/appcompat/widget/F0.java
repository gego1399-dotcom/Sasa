package androidx.appcompat.widget;

/* loaded from: classes3.dex */
public final class F0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20359a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J0 f20360b;

    public /* synthetic */ F0(J0 j02, int i10) {
        this.f20359a = i10;
        this.f20360b = j02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20359a) {
            case 0:
                C1262x0 c1262x0 = this.f20360b.f20377c;
                if (c1262x0 != null) {
                    c1262x0.setListSelectionHidden(true);
                    c1262x0.requestLayout();
                    break;
                }
                break;
            default:
                J0 j02 = this.f20360b;
                C1262x0 c1262x02 = j02.f20377c;
                if (c1262x02 != null && c1262x02.isAttachedToWindow() && j02.f20377c.getCount() > j02.f20377c.getChildCount() && j02.f20377c.getChildCount() <= j02.m) {
                    j02.f20397z.setInputMethodMode(2);
                    j02.b();
                    break;
                }
                break;
        }
    }
}
