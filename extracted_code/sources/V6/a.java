package V6;

import C1.f;
import U6.g;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.talabat.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f16763a;

    /* renamed from: b, reason: collision with root package name */
    public final d f16764b;

    /* renamed from: c, reason: collision with root package name */
    public Animatable f16765c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16766d;

    public a(ImageView imageView, int i10) {
        this.f16766d = i10;
        this.f16763a = imageView;
        this.f16764b = new d(imageView);
    }

    @Override // V6.c
    public final void a(U6.c cVar) {
        this.f16763a.setTag(R.id.glide_custom_view_target_tag, cVar);
    }

    @Override // V6.c
    public final void b(Object obj) {
        h(obj);
        if (!(obj instanceof Animatable)) {
            this.f16765c = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f16765c = animatable;
        animatable.start();
    }

    @Override // V6.c
    public final void c(g gVar) {
        d dVar = this.f16764b;
        ArrayList arrayList = dVar.f16769b;
        ImageView imageView = dVar.f16768a;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int a2 = dVar.a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        int a10 = dVar.a(imageView.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((a2 > 0 || a2 == Integer.MIN_VALUE) && (a10 > 0 || a10 == Integer.MIN_VALUE)) {
            gVar.k(a2, a10);
            return;
        }
        if (!arrayList.contains(gVar)) {
            arrayList.add(gVar);
        }
        if (dVar.f16770c == null) {
            ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
            f fVar = new f(dVar);
            dVar.f16770c = fVar;
            viewTreeObserver.addOnPreDrawListener(fVar);
        }
    }

    @Override // V6.c
    public final void d(g gVar) {
        this.f16764b.f16769b.remove(gVar);
    }

    @Override // V6.c
    public final void e(Drawable drawable) {
        h(null);
        this.f16765c = null;
        this.f16763a.setImageDrawable(drawable);
    }

    @Override // V6.c
    public final void f(Drawable drawable) {
        d dVar = this.f16764b;
        ViewTreeObserver viewTreeObserver = dVar.f16768a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(dVar.f16770c);
        }
        dVar.f16770c = null;
        dVar.f16769b.clear();
        Animatable animatable = this.f16765c;
        if (animatable != null) {
            animatable.stop();
        }
        h(null);
        this.f16765c = null;
        this.f16763a.setImageDrawable(drawable);
    }

    @Override // V6.c
    public final void g(Drawable drawable) {
        h(null);
        this.f16765c = null;
        this.f16763a.setImageDrawable(drawable);
    }

    @Override // V6.c
    public final U6.c getRequest() {
        Object tag = this.f16763a.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof U6.c) {
            return (U6.c) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public final void h(Object obj) {
        switch (this.f16766d) {
            case 0:
                this.f16763a.setImageBitmap((Bitmap) obj);
                break;
            default:
                this.f16763a.setImageDrawable((Drawable) obj);
                break;
        }
    }

    @Override // R6.i
    public final void onDestroy() {
    }

    @Override // R6.i
    public final void onStart() {
        Animatable animatable = this.f16765c;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // R6.i
    public final void onStop() {
        Animatable animatable = this.f16765c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final String toString() {
        return "Target for: " + this.f16763a;
    }
}
