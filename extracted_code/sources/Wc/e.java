package Wc;

import a.AbstractC1046a;
import com.google.android.material.internal.CheckableImageButton;

/* loaded from: classes3.dex */
public final class e extends n {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17872e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(m mVar, int i10) {
        super(mVar);
        this.f17872e = i10;
    }

    @Override // Wc.n
    public void q() {
        switch (this.f17872e) {
            case 0:
                m mVar = this.f17913b;
                mVar.f17905o = null;
                CheckableImageButton checkableImageButton = mVar.f17899g;
                checkableImageButton.setOnLongClickListener(null);
                AbstractC1046a.T(checkableImageButton, null);
                break;
        }
    }
}
