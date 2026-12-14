package U1;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class e extends View {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f15994a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f15995b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Context context, ViewGroup viewGroup) {
        super(context);
        this.f15995b = gVar;
        this.f15994a = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Drawable background = this.f15994a.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        g gVar = this.f15995b;
        if (gVar.f16002e != color) {
            gVar.f16002e = color;
            for (int size = gVar.f15999b.size() - 1; size >= 0; size--) {
                ((c) gVar.f15999b.get(size)).b(color);
            }
        }
    }
}
