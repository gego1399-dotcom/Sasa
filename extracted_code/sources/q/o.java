package q;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import p.InterfaceC4545c;

/* loaded from: classes3.dex */
public final class o extends FrameLayout implements InterfaceC4545c {

    /* renamed from: a, reason: collision with root package name */
    public final CollapsibleActionView f54195a;

    /* JADX WARN: Multi-variable type inference failed */
    public o(View view) {
        super(view.getContext());
        this.f54195a = (CollapsibleActionView) view;
        addView(view);
    }
}
