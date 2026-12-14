package U1;

import L4.j;
import R1.N;
import R1.W;
import R1.m0;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final e f15998a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f15999b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public I1.b f16000c;

    /* renamed from: d, reason: collision with root package name */
    public I1.b f16001d;

    /* renamed from: e, reason: collision with root package name */
    public int f16002e;

    public g(ViewGroup viewGroup) {
        View view;
        I1.b bVar = I1.b.f6916e;
        this.f16000c = bVar;
        this.f16001d = bVar;
        Drawable background = viewGroup.getBackground();
        this.f16002e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        e eVar = new e(this, viewGroup.getContext(), viewGroup);
        this.f15998a = eVar;
        eVar.setVisibility(8);
        eVar.setWillNotDraw(true);
        Ch.d dVar = new Ch.d(27, this);
        WeakHashMap weakHashMap = W.f13115a;
        N.c(eVar, dVar);
        m0.a(eVar, new f(this));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                view = null;
                break;
            }
            view = viewGroup.getChildAt(childCount);
            if (view.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (view == null) {
            viewGroup.addView(eVar, 0);
        } else {
            view.addOnAttachStateChangeListener(new j(2, viewGroup, eVar));
        }
    }
}
