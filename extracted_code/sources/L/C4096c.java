package l;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: l.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4096c implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4099f f51062a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4097d f51063b;

    public C4096c(C4097d c4097d, C4099f c4099f) {
        this.f51063b = c4097d;
        this.f51062a = c4099f;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        C4097d c4097d = this.f51063b;
        DialogInterface.OnClickListener onClickListener = c4097d.n;
        C4099f c4099f = this.f51062a;
        onClickListener.onClick(c4099f.f51086b, i10);
        if (c4097d.f51077p) {
            return;
        }
        c4099f.f51086b.dismiss();
    }
}
