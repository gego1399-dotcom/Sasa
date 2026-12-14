package androidx.appcompat.widget;

import q.InterfaceC4612A;

/* loaded from: classes3.dex */
public final class J extends A0 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Q f20371j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f20372k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, Q q5) {
        super(appCompatSpinner2);
        this.f20372k = appCompatSpinner;
        this.f20371j = q5;
    }

    @Override // androidx.appcompat.widget.A0
    public final InterfaceC4612A b() {
        return this.f20371j;
    }

    @Override // androidx.appcompat.widget.A0
    public final boolean c() {
        AppCompatSpinner appCompatSpinner = this.f20372k;
        if (appCompatSpinner.getInternalPopup().a()) {
            return true;
        }
        appCompatSpinner.f20331f.j(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
        return true;
    }
}
