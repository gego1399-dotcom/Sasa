package S1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes3.dex */
public final class a extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final int f14906a;

    /* renamed from: b, reason: collision with root package name */
    public final f f14907b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14908c;

    public a(int i10, f fVar, int i11) {
        this.f14906a = i10;
        this.f14907b = fVar;
        this.f14908c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f14906a);
        this.f14907b.f14924a.performAction(this.f14908c, bundle);
    }
}
