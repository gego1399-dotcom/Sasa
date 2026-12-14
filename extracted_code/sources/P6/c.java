package P6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c extends Drawable implements f, Animatable {

    /* renamed from: a, reason: collision with root package name */
    public final b f12361a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12362b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12363c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12364d;

    /* renamed from: f, reason: collision with root package name */
    public int f12366f;

    /* renamed from: h, reason: collision with root package name */
    public boolean f12368h;

    /* renamed from: i, reason: collision with root package name */
    public Paint f12369i;

    /* renamed from: j, reason: collision with root package name */
    public Rect f12370j;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12365e = true;

    /* renamed from: g, reason: collision with root package name */
    public final int f12367g = -1;

    public c(b bVar) {
        this.f12361a = bVar;
    }

    public final void a() {
        Y6.g.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f12364d);
        h hVar = (h) this.f12361a.f12360b;
        if (hVar.f12381a.f1657l.f1633c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f12362b) {
            return;
        }
        this.f12362b = true;
        ArrayList arrayList = hVar.f12383c;
        if (hVar.f12390j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean isEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (isEmpty && !hVar.f12386f) {
            hVar.f12386f = true;
            hVar.f12390j = false;
            hVar.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f12364d) {
            return;
        }
        if (this.f12368h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f12370j == null) {
                this.f12370j = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f12370j);
            this.f12368h = false;
        }
        h hVar = (h) this.f12361a.f12360b;
        e eVar = hVar.f12389i;
        Bitmap bitmap = eVar != null ? eVar.f12378g : hVar.f12392l;
        if (this.f12370j == null) {
            this.f12370j = new Rect();
        }
        Rect rect = this.f12370j;
        if (this.f12369i == null) {
            this.f12369i = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f12369i);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f12361a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((h) this.f12361a.f12360b).f12394p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((h) this.f12361a.f12360b).f12393o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f12362b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f12368h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f12369i == null) {
            this.f12369i = new Paint(2);
        }
        this.f12369i.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f12369i == null) {
            this.f12369i = new Paint(2);
        }
        this.f12369i.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        Y6.g.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f12364d);
        this.f12365e = z5;
        if (!z5) {
            this.f12362b = false;
            h hVar = (h) this.f12361a.f12360b;
            ArrayList arrayList = hVar.f12383c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                hVar.f12386f = false;
            }
        } else if (this.f12363c) {
            a();
        }
        return super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f12363c = true;
        this.f12366f = 0;
        if (this.f12365e) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f12363c = false;
        this.f12362b = false;
        h hVar = (h) this.f12361a.f12360b;
        ArrayList arrayList = hVar.f12383c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            hVar.f12386f = false;
        }
    }
}
