package W1;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.C1262x0;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class c implements View.OnTouchListener {

    /* renamed from: r, reason: collision with root package name */
    public static final int f17224r = ViewConfiguration.getTapTimeout();

    /* renamed from: a, reason: collision with root package name */
    public final a f17225a;

    /* renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f17226b;

    /* renamed from: c, reason: collision with root package name */
    public final C1262x0 f17227c;

    /* renamed from: d, reason: collision with root package name */
    public Dc.f f17228d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f17229e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f17230f;

    /* renamed from: g, reason: collision with root package name */
    public final int f17231g;

    /* renamed from: h, reason: collision with root package name */
    public final int f17232h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f17233i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f17234j;

    /* renamed from: k, reason: collision with root package name */
    public final float[] f17235k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f17236l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f17237o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17238p;

    /* renamed from: q, reason: collision with root package name */
    public final C1262x0 f17239q;

    public c(C1262x0 c1262x0) {
        a aVar = new a();
        aVar.f17219e = Long.MIN_VALUE;
        aVar.f17221g = -1L;
        aVar.f17220f = 0L;
        this.f17225a = aVar;
        this.f17226b = new AccelerateInterpolator();
        float[] fArr = {BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED};
        this.f17229e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f17230f = fArr2;
        float[] fArr3 = {BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED};
        this.f17233i = fArr3;
        float[] fArr4 = {BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED};
        this.f17234j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f17235k = fArr5;
        this.f17227c = c1262x0;
        float f6 = Resources.getSystem().getDisplayMetrics().density;
        float f10 = ((int) ((1575.0f * f6) + 0.5f)) / 1000.0f;
        fArr5[0] = f10;
        fArr5[1] = f10;
        float f11 = ((int) ((f6 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f11;
        fArr4[1] = f11;
        this.f17231g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f17232h = f17224r;
        aVar.f17215a = ServiceStarter.ERROR_UNKNOWN;
        aVar.f17216b = ServiceStarter.ERROR_UNKNOWN;
        this.f17239q = c1262x0;
    }

    public static float b(float f6, float f10, float f11) {
        return f6 > f11 ? f11 : f6 < f10 ? f10 : f6;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(int r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.f17229e
            r0 = r0[r4]
            float[] r1 = r3.f17230f
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.c(r6, r0)
            float r5 = r5 - r1
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.f17226b
            if (r6 >= 0) goto L25
            float r5 = -r5
            float r5 = r0.getInterpolation(r5)
            float r5 = -r5
            goto L2d
        L25:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L36
            float r5 = r0.getInterpolation(r5)
        L2d:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = b(r5, r6, r0)
            goto L37
        L36:
            r5 = r2
        L37:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.f17233i
            r0 = r0[r4]
            float[] r1 = r3.f17234j
            r1 = r1[r4]
            float[] r2 = r3.f17235k
            r4 = r2[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L51
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            return r4
        L51:
            float r5 = -r5
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.c.a(int, float, float, float):float");
    }

    public final float c(float f6, float f10) {
        if (f10 != BitmapDescriptorFactory.HUE_RED) {
            int i10 = this.f17231g;
            if (i10 == 0 || i10 == 1) {
                if (f6 < f10) {
                    if (f6 >= BitmapDescriptorFactory.HUE_RED) {
                        return 1.0f - (f6 / f10);
                    }
                    if (this.f17237o && i10 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i10 == 2 && f6 < BitmapDescriptorFactory.HUE_RED) {
                return f6 / (-f10);
            }
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    public final void d() {
        int i10 = 0;
        if (this.m) {
            this.f17237o = false;
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        a aVar = this.f17225a;
        int i11 = (int) (currentAnimationTimeMillis - aVar.f17219e);
        int i12 = aVar.f17216b;
        if (i11 > i12) {
            i10 = i12;
        } else if (i11 >= 0) {
            i10 = i11;
        }
        aVar.f17223i = i10;
        aVar.f17222h = aVar.a(currentAnimationTimeMillis);
        aVar.f17221g = currentAnimationTimeMillis;
    }

    public final boolean e() {
        C1262x0 c1262x0;
        int count;
        a aVar = this.f17225a;
        float f6 = aVar.f17218d;
        int abs = (int) (f6 / Math.abs(f6));
        Math.abs(aVar.f17217c);
        if (abs != 0 && (count = (c1262x0 = this.f17239q).getCount()) != 0) {
            int childCount = c1262x0.getChildCount();
            int firstVisiblePosition = c1262x0.getFirstVisiblePosition();
            int i10 = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && c1262x0.getChildAt(0).getTop() >= 0)) : !(i10 >= count && c1262x0.getChildAt(childCount - 1).getBottom() <= c1262x0.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f17238p
            r1 = 0
            if (r0 != 0) goto L7
            goto L7d
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7d
        L17:
            r7.d()
            return r1
        L1b:
            r7.n = r2
            r7.f17236l = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            androidx.appcompat.widget.x0 r4 = r7.f17227c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            W1.a r9 = r7.f17225a
            r9.f17217c = r0
            r9.f17218d = r8
            boolean r8 = r7.f17237o
            if (r8 != 0) goto L7d
            boolean r8 = r7.e()
            if (r8 == 0) goto L7d
            Dc.f r8 = r7.f17228d
            if (r8 != 0) goto L61
            Dc.f r8 = new Dc.f
            r9 = 7
            r8.<init>(r9, r7)
            r7.f17228d = r8
        L61:
            r7.f17237o = r2
            r7.m = r2
            boolean r8 = r7.f17236l
            if (r8 != 0) goto L76
            int r8 = r7.f17232h
            if (r8 <= 0) goto L76
            Dc.f r9 = r7.f17228d
            long r5 = (long) r8
            java.util.WeakHashMap r8 = R1.W.f13115a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7b
        L76:
            Dc.f r8 = r7.f17228d
            r8.run()
        L7b:
            r7.f17236l = r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.c.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
