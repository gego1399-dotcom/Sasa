package com.oppwa.mobile.connect.checkout.uicomponent.processing;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import e.y;

/* loaded from: classes4.dex */
public class ProcessingUiComponentContainer extends UiComponentContainer<ProcessingUiComponent> implements ProcessingUiComponentInteraction {

    /* renamed from: e, reason: collision with root package name */
    private final y f39414e = new a(true);

    public class a extends y {
        public a(boolean z5) {
            super(z5);
        }

        @Override // e.y
        public void handleOnBackPressed() {
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer
    public void i() {
        j().onUiComponentCreated(this);
    }

    @Override // androidx.fragment.app.I
    public void onResume() {
        super.onResume();
        requireActivity().getOnBackPressedDispatcher().a(this, this.f39414e);
    }
}
