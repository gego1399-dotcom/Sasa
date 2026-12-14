package zg;

import com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.util.view.EditTextWrapper;
import com.oppwa.mobile.connect.core.nfc.model.CardDetails;
import i.InterfaceC3614a;

/* renamed from: zg.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5423b implements InterfaceC3614a, EditTextWrapper.InputWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardUiComponentContainer f59188a;

    public /* synthetic */ C5423b(CardUiComponentContainer cardUiComponentContainer) {
        this.f59188a = cardUiComponentContainer;
    }

    @Override // i.InterfaceC3614a
    public void a(Object obj) {
        this.f59188a.b((CardDetails) obj);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.view.EditTextWrapper.InputWatcher
    public void onInputChange(String str) {
        this.f59188a.b(str);
    }
}
