package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.braze.ui.contentcards.recycler.SimpleItemTouchHelperCallback;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class M extends AbstractC1373k0 {

    /* renamed from: A, reason: collision with root package name */
    public Rect f22014A;

    /* renamed from: B, reason: collision with root package name */
    public long f22015B;

    /* renamed from: d, reason: collision with root package name */
    public float f22019d;

    /* renamed from: e, reason: collision with root package name */
    public float f22020e;

    /* renamed from: f, reason: collision with root package name */
    public float f22021f;

    /* renamed from: g, reason: collision with root package name */
    public float f22022g;

    /* renamed from: h, reason: collision with root package name */
    public float f22023h;

    /* renamed from: i, reason: collision with root package name */
    public float f22024i;

    /* renamed from: j, reason: collision with root package name */
    public float f22025j;

    /* renamed from: k, reason: collision with root package name */
    public float f22026k;
    public final SimpleItemTouchHelperCallback m;

    /* renamed from: o, reason: collision with root package name */
    public int f22028o;

    /* renamed from: q, reason: collision with root package name */
    public int f22030q;

    /* renamed from: r, reason: collision with root package name */
    public RecyclerView f22031r;

    /* renamed from: t, reason: collision with root package name */
    public VelocityTracker f22033t;
    public ArrayList u;

    /* renamed from: v, reason: collision with root package name */
    public ArrayList f22034v;

    /* renamed from: x, reason: collision with root package name */
    public P2.u f22036x;

    /* renamed from: y, reason: collision with root package name */
    public K f22037y;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f22016a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final float[] f22017b = new float[2];

    /* renamed from: c, reason: collision with root package name */
    public G0 f22018c = null;

    /* renamed from: l, reason: collision with root package name */
    public int f22027l = -1;
    public int n = 0;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f22029p = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final RunnableC1393x f22032s = new RunnableC1393x(1, this);

    /* renamed from: w, reason: collision with root package name */
    public View f22035w = null;

    /* renamed from: z, reason: collision with root package name */
    public final G f22038z = new G(this);

    public M(SimpleItemTouchHelperCallback simpleItemTouchHelperCallback) {
        this.m = simpleItemTouchHelperCallback;
    }

    public static boolean i(View view, float f6, float f10, float f11, float f12) {
        return f6 >= f11 && f6 <= f11 + ((float) view.getWidth()) && f10 >= f12 && f10 <= f12 + ((float) view.getHeight());
    }

    public final int c(G0 g02, int i10) {
        if ((i10 & 12) == 0) {
            return 0;
        }
        int i11 = this.f22023h > BitmapDescriptorFactory.HUE_RED ? 8 : 4;
        VelocityTracker velocityTracker = this.f22033t;
        SimpleItemTouchHelperCallback simpleItemTouchHelperCallback = this.m;
        if (velocityTracker != null && this.f22027l > -1) {
            velocityTracker.computeCurrentVelocity(1000, simpleItemTouchHelperCallback.getSwipeVelocityThreshold(this.f22022g));
            float xVelocity = this.f22033t.getXVelocity(this.f22027l);
            float yVelocity = this.f22033t.getYVelocity(this.f22027l);
            int i12 = xVelocity > BitmapDescriptorFactory.HUE_RED ? 8 : 4;
            float abs = Math.abs(xVelocity);
            if ((i12 & i10) != 0 && i11 == i12 && abs >= simpleItemTouchHelperCallback.getSwipeEscapeVelocity(this.f22021f) && abs > Math.abs(yVelocity)) {
                return i12;
            }
        }
        float swipeThreshold = simpleItemTouchHelperCallback.getSwipeThreshold(g02) * this.f22031r.getWidth();
        if ((i10 & i11) == 0 || Math.abs(this.f22023h) <= swipeThreshold) {
            return 0;
        }
        return i11;
    }

    public final void d(int i10, int i11, MotionEvent motionEvent) {
        int absoluteMovementFlags;
        View g8;
        if (this.f22018c == null && i10 == 2 && this.n != 2) {
            SimpleItemTouchHelperCallback simpleItemTouchHelperCallback = this.m;
            if (simpleItemTouchHelperCallback.isItemViewSwipeEnabled() && this.f22031r.getScrollState() != 1) {
                AbstractC1381o0 layoutManager = this.f22031r.getLayoutManager();
                int i12 = this.f22027l;
                G0 g02 = null;
                if (i12 != -1) {
                    int findPointerIndex = motionEvent.findPointerIndex(i12);
                    float x10 = motionEvent.getX(findPointerIndex) - this.f22019d;
                    float y6 = motionEvent.getY(findPointerIndex) - this.f22020e;
                    float abs = Math.abs(x10);
                    float abs2 = Math.abs(y6);
                    float f6 = this.f22030q;
                    if ((abs >= f6 || abs2 >= f6) && ((abs <= abs2 || !layoutManager.canScrollHorizontally()) && ((abs2 <= abs || !layoutManager.canScrollVertically()) && (g8 = g(motionEvent)) != null))) {
                        g02 = this.f22031r.J(g8);
                    }
                }
                if (g02 == null || (absoluteMovementFlags = (simpleItemTouchHelperCallback.getAbsoluteMovementFlags(this.f22031r, g02) & 65280) >> 8) == 0) {
                    return;
                }
                float x11 = motionEvent.getX(i11);
                float y10 = motionEvent.getY(i11);
                float f10 = x11 - this.f22019d;
                float f11 = y10 - this.f22020e;
                float abs3 = Math.abs(f10);
                float abs4 = Math.abs(f11);
                float f12 = this.f22030q;
                if (abs3 >= f12 || abs4 >= f12) {
                    if (abs3 > abs4) {
                        if (f10 < BitmapDescriptorFactory.HUE_RED && (absoluteMovementFlags & 4) == 0) {
                            return;
                        }
                        if (f10 > BitmapDescriptorFactory.HUE_RED && (absoluteMovementFlags & 8) == 0) {
                            return;
                        }
                    } else {
                        if (f11 < BitmapDescriptorFactory.HUE_RED && (absoluteMovementFlags & 1) == 0) {
                            return;
                        }
                        if (f11 > BitmapDescriptorFactory.HUE_RED && (absoluteMovementFlags & 2) == 0) {
                            return;
                        }
                    }
                    this.f22024i = BitmapDescriptorFactory.HUE_RED;
                    this.f22023h = BitmapDescriptorFactory.HUE_RED;
                    this.f22027l = motionEvent.getPointerId(0);
                    l(g02, 1);
                }
            }
        }
    }

    public final int e(G0 g02, int i10) {
        if ((i10 & 3) == 0) {
            return 0;
        }
        int i11 = this.f22024i > BitmapDescriptorFactory.HUE_RED ? 2 : 1;
        VelocityTracker velocityTracker = this.f22033t;
        SimpleItemTouchHelperCallback simpleItemTouchHelperCallback = this.m;
        if (velocityTracker != null && this.f22027l > -1) {
            velocityTracker.computeCurrentVelocity(1000, simpleItemTouchHelperCallback.getSwipeVelocityThreshold(this.f22022g));
            float xVelocity = this.f22033t.getXVelocity(this.f22027l);
            float yVelocity = this.f22033t.getYVelocity(this.f22027l);
            int i12 = yVelocity > BitmapDescriptorFactory.HUE_RED ? 2 : 1;
            float abs = Math.abs(yVelocity);
            if ((i12 & i10) != 0 && i12 == i11 && abs >= simpleItemTouchHelperCallback.getSwipeEscapeVelocity(this.f22021f) && abs > Math.abs(xVelocity)) {
                return i12;
            }
        }
        float swipeThreshold = simpleItemTouchHelperCallback.getSwipeThreshold(g02) * this.f22031r.getHeight();
        if ((i10 & i11) == 0 || Math.abs(this.f22024i) <= swipeThreshold) {
            return 0;
        }
        return i11;
    }

    public final void f(G0 g02, boolean z5) {
        ArrayList arrayList = this.f22029p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            H h6 = (H) arrayList.get(size);
            if (h6.f21991e == g02) {
                h6.f21997k |= z5;
                if (!h6.f21998l) {
                    h6.f21993g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View g(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y6 = motionEvent.getY();
        G0 g02 = this.f22018c;
        if (g02 != null) {
            View view = g02.itemView;
            if (i(view, x10, y6, this.f22025j + this.f22023h, this.f22026k + this.f22024i)) {
                return view;
            }
        }
        ArrayList arrayList = this.f22029p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            H h6 = (H) arrayList.get(size);
            View view2 = h6.f21991e.itemView;
            if (i(view2, x10, y6, h6.f21995i, h6.f21996j)) {
                return view2;
            }
        }
        RecyclerView recyclerView = this.f22031r;
        for (int e10 = recyclerView.f22134f.e() - 1; e10 >= 0; e10--) {
            View d7 = recyclerView.f22134f.d(e10);
            float translationX = d7.getTranslationX();
            float translationY = d7.getTranslationY();
            if (x10 >= d7.getLeft() + translationX && x10 <= d7.getRight() + translationX && y6 >= d7.getTop() + translationY && y6 <= d7.getBottom() + translationY) {
                return d7;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1373k0
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, C0 c0) {
        rect.setEmpty();
    }

    public final void h(float[] fArr) {
        if ((this.f22028o & 12) != 0) {
            fArr[0] = (this.f22025j + this.f22023h) - this.f22018c.itemView.getLeft();
        } else {
            fArr[0] = this.f22018c.itemView.getTranslationX();
        }
        if ((this.f22028o & 3) != 0) {
            fArr[1] = (this.f22026k + this.f22024i) - this.f22018c.itemView.getTop();
        } else {
            fArr[1] = this.f22018c.itemView.getTranslationY();
        }
    }

    public final void j(G0 g02) {
        int i10;
        int i11;
        int i12;
        if (this.f22031r.isLayoutRequested()) {
            return;
        }
        char c2 = 2;
        if (this.n != 2) {
            return;
        }
        SimpleItemTouchHelperCallback simpleItemTouchHelperCallback = this.m;
        float moveThreshold = simpleItemTouchHelperCallback.getMoveThreshold(g02);
        int i13 = (int) (this.f22025j + this.f22023h);
        int i14 = (int) (this.f22026k + this.f22024i);
        if (Math.abs(i14 - g02.itemView.getTop()) >= g02.itemView.getHeight() * moveThreshold || Math.abs(i13 - g02.itemView.getLeft()) >= g02.itemView.getWidth() * moveThreshold) {
            ArrayList arrayList = this.u;
            if (arrayList == null) {
                this.u = new ArrayList();
                this.f22034v = new ArrayList();
            } else {
                arrayList.clear();
                this.f22034v.clear();
            }
            int boundingBoxMargin = simpleItemTouchHelperCallback.getBoundingBoxMargin();
            int round = Math.round(this.f22025j + this.f22023h) - boundingBoxMargin;
            int round2 = Math.round(this.f22026k + this.f22024i) - boundingBoxMargin;
            int i15 = boundingBoxMargin * 2;
            int width = g02.itemView.getWidth() + round + i15;
            int height = g02.itemView.getHeight() + round2 + i15;
            int i16 = (round + width) / 2;
            int i17 = (round2 + height) / 2;
            AbstractC1381o0 layoutManager = this.f22031r.getLayoutManager();
            int childCount = layoutManager.getChildCount();
            int i18 = 0;
            while (i18 < childCount) {
                char c4 = c2;
                View childAt = layoutManager.getChildAt(i18);
                if (childAt != g02.itemView && childAt.getBottom() >= round2 && childAt.getTop() <= height && childAt.getRight() >= round && childAt.getLeft() <= width) {
                    G0 J10 = this.f22031r.J(childAt);
                    i10 = i16;
                    if (simpleItemTouchHelperCallback.canDropOver(this.f22031r, this.f22018c, J10)) {
                        int abs = Math.abs(i10 - ((childAt.getRight() + childAt.getLeft()) / 2));
                        int abs2 = Math.abs(i17 - ((childAt.getBottom() + childAt.getTop()) / 2));
                        int i19 = (abs2 * abs2) + (abs * abs);
                        int size = this.u.size();
                        i11 = round;
                        i12 = round2;
                        int i20 = 0;
                        int i21 = 0;
                        while (i20 < size) {
                            int i22 = size;
                            if (i19 <= ((Integer) this.f22034v.get(i20)).intValue()) {
                                break;
                            }
                            i21++;
                            i20++;
                            size = i22;
                        }
                        this.u.add(i21, J10);
                        this.f22034v.add(i21, Integer.valueOf(i19));
                        i18++;
                        c2 = c4;
                        round = i11;
                        i16 = i10;
                        round2 = i12;
                    }
                } else {
                    i10 = i16;
                }
                i11 = round;
                i12 = round2;
                i18++;
                c2 = c4;
                round = i11;
                i16 = i10;
                round2 = i12;
            }
            ArrayList arrayList2 = this.u;
            if (arrayList2.size() == 0) {
                return;
            }
            G0 chooseDropTarget = simpleItemTouchHelperCallback.chooseDropTarget(g02, arrayList2, i13, i14);
            if (chooseDropTarget == null) {
                this.u.clear();
                this.f22034v.clear();
                return;
            }
            int absoluteAdapterPosition = chooseDropTarget.getAbsoluteAdapterPosition();
            int absoluteAdapterPosition2 = g02.getAbsoluteAdapterPosition();
            if (simpleItemTouchHelperCallback.onMove(this.f22031r, g02, chooseDropTarget)) {
                simpleItemTouchHelperCallback.onMoved(this.f22031r, g02, absoluteAdapterPosition2, chooseDropTarget, absoluteAdapterPosition, i13, i14);
            }
        }
    }

    public final void k(View view) {
        if (view == this.f22035w) {
            this.f22035w = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0092, code lost:
    
        if (r8 > 0) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(androidx.recyclerview.widget.G0 r21, int r22) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.M.l(androidx.recyclerview.widget.G0, int):void");
    }

    public final void m(int i10, int i11, MotionEvent motionEvent) {
        float x10 = motionEvent.getX(i11);
        float y6 = motionEvent.getY(i11);
        float f6 = x10 - this.f22019d;
        this.f22023h = f6;
        this.f22024i = y6 - this.f22020e;
        if ((i10 & 4) == 0) {
            this.f22023h = Math.max(BitmapDescriptorFactory.HUE_RED, f6);
        }
        if ((i10 & 8) == 0) {
            this.f22023h = Math.min(BitmapDescriptorFactory.HUE_RED, this.f22023h);
        }
        if ((i10 & 1) == 0) {
            this.f22024i = Math.max(BitmapDescriptorFactory.HUE_RED, this.f22024i);
        }
        if ((i10 & 2) == 0) {
            this.f22024i = Math.min(BitmapDescriptorFactory.HUE_RED, this.f22024i);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1373k0
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, C0 c0) {
        float f6;
        float f10;
        if (this.f22018c != null) {
            float[] fArr = this.f22017b;
            h(fArr);
            float f11 = fArr[0];
            f10 = fArr[1];
            f6 = f11;
        } else {
            f6 = 0.0f;
            f10 = 0.0f;
        }
        this.m.onDraw(canvas, recyclerView, this.f22018c, this.f22029p, this.n, f6, f10);
    }

    @Override // androidx.recyclerview.widget.AbstractC1373k0
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, C0 c0) {
        float f6;
        float f10;
        if (this.f22018c != null) {
            float[] fArr = this.f22017b;
            h(fArr);
            float f11 = fArr[0];
            f10 = fArr[1];
            f6 = f11;
        } else {
            f6 = 0.0f;
            f10 = 0.0f;
        }
        this.m.onDrawOver(canvas, recyclerView, this.f22018c, this.f22029p, this.n, f6, f10);
    }
}
