package androidx.appcompat.widget;

import android.view.View;
import p.AbstractC4544b;

/* renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC1220c implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20493a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20494b;

    public /* synthetic */ ViewOnClickListenerC1220c(int i10, Object obj) {
        this.f20493a = i10;
        this.f20494b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f20493a) {
            case 0:
                ((AbstractC4544b) this.f20494b).c();
                break;
            default:
                ((Toolbar) this.f20494b).collapseActionView();
                break;
        }
    }
}
