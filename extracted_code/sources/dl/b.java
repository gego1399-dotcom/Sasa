package Dl;

import Dc.h;
import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes4.dex */
public final class b extends AppCompatImageView {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f3581b = false;

    /* renamed from: a, reason: collision with root package name */
    public Cl.a f3582a;

    public b(Context context) {
        super(context, null);
        super.setOnClickListener(new h(1, this));
        setImageResource(2131230857);
    }

    public void setListener(Cl.a aVar) {
        this.f3582a = aVar;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
    }
}
