package Z1;

import P2.u;
import R1.C0747b;
import R1.W;
import T0.A;
import V2.f;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.chip.Chip;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public abstract class a extends C0747b {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET);

    /* renamed from: o, reason: collision with root package name */
    public static final f f19077o = new f(14);

    /* renamed from: p, reason: collision with root package name */
    public static final f f19078p = new f(15);

    /* renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f19083h;

    /* renamed from: i, reason: collision with root package name */
    public final Chip f19084i;

    /* renamed from: j, reason: collision with root package name */
    public A f19085j;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f19079d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    public final Rect f19080e = new Rect();

    /* renamed from: f, reason: collision with root package name */
    public final Rect f19081f = new Rect();

    /* renamed from: g, reason: collision with root package name */
    public final int[] f19082g = new int[2];

    /* renamed from: k, reason: collision with root package name */
    public int f19086k = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: l, reason: collision with root package name */
    public int f19087l = LinearLayoutManager.INVALID_OFFSET;
    public int m = LinearLayoutManager.INVALID_OFFSET;

    public a(Chip chip) {
        this.f19084i = chip;
        this.f19083h = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        WeakHashMap weakHashMap = W.f13115a;
        if (chip.getImportantForAccessibility() == 0) {
            chip.setImportantForAccessibility(1);
        }
    }

    @Override // R1.C0747b
    public final u b(View view) {
        if (this.f19085j == null) {
            this.f19085j = new A(this, 1);
        }
        return this.f19085j;
    }

    @Override // R1.C0747b
    public final void e(View view, S1.f fVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f14924a;
        this.f13131a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = ((Ic.d) this).f7808q;
        Ic.f fVar2 = chip.f31240e;
        accessibilityNodeInfo.setCheckable(fVar2 != null && fVar2.f7831R);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        fVar.i(chip.getAccessibilityClassName());
        fVar.o(chip.getText());
    }

    public final boolean k(int i10) {
        if (this.f19087l != i10) {
            return false;
        }
        this.f19087l = LinearLayoutManager.INVALID_OFFSET;
        Ic.d dVar = (Ic.d) this;
        if (i10 == 1) {
            Chip chip = dVar.f7808q;
            chip.m = false;
            chip.refreshDrawableState();
        }
        r(i10, 8);
        return true;
    }

    public final S1.f l(int i10) {
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        S1.f fVar = new S1.f(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        fVar.i("android.view.View");
        Rect rect = n;
        obtain.setBoundsInParent(rect);
        obtain.setBoundsInScreen(rect);
        fVar.f14925b = -1;
        Chip chip = this.f19084i;
        obtain.setParent(chip);
        p(i10, fVar);
        if (fVar.g() == null && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f19080e;
        fVar.f(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = obtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        obtain.setPackageName(chip.getContext().getPackageName());
        fVar.f14926c = i10;
        obtain.setSource(chip, i10);
        if (this.f19086k == i10) {
            obtain.setAccessibilityFocused(true);
            fVar.a(128);
        } else {
            obtain.setAccessibilityFocused(false);
            fVar.a(64);
        }
        boolean z5 = this.f19087l == i10;
        if (z5) {
            fVar.a(2);
        } else if (obtain.isFocusable()) {
            fVar.a(1);
        }
        obtain.setFocused(z5);
        int[] iArr = this.f19082g;
        chip.getLocationOnScreen(iArr);
        Rect rect3 = this.f19079d;
        obtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            fVar.f(rect3);
            if (fVar.f14925b != -1) {
                S1.f fVar2 = new S1.f(AccessibilityNodeInfo.obtain());
                for (int i11 = fVar.f14925b; i11 != -1; i11 = fVar2.f14925b) {
                    fVar2.f14925b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = fVar2.f14924a;
                    accessibilityNodeInfo.setParent(chip, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    p(i11, fVar2);
                    fVar2.f(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
        }
        Rect rect4 = this.f19081f;
        if (chip.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = fVar.f14924a;
                accessibilityNodeInfo2.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && chip.getWindowVisibility() == 0) {
                    Object parent = chip.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view = (View) parent;
                            if (view.getAlpha() <= BitmapDescriptorFactory.HUE_RED || view.getVisibility() != 0) {
                                break;
                            }
                            parent = view.getParent();
                        } else if (parent != null) {
                            accessibilityNodeInfo2.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return fVar;
    }

    public abstract void m(ArrayList arrayList);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n(int r19, android.graphics.Rect r20) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.a.n(int, android.graphics.Rect):boolean");
    }

    public final S1.f o(int i10) {
        if (i10 != -1) {
            return l(i10);
        }
        Chip chip = this.f19084i;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(chip);
        S1.f fVar = new S1.f(obtain);
        WeakHashMap weakHashMap = W.f13115a;
        chip.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        m(arrayList);
        if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            fVar.f14924a.addChild(chip, ((Integer) arrayList.get(i11)).intValue());
        }
        return fVar;
    }

    public abstract void p(int i10, S1.f fVar);

    public final boolean q(int i10) {
        int i11;
        Chip chip = this.f19084i;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i11 = this.f19087l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            k(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f19087l = i10;
        Ic.d dVar = (Ic.d) this;
        if (i10 == 1) {
            Chip chip2 = dVar.f7808q;
            chip2.m = true;
            chip2.refreshDrawableState();
        }
        r(i10, 8);
        return true;
    }

    public final void r(int i10, int i11) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i10 == Integer.MIN_VALUE || !this.f19083h.isEnabled() || (parent = (view = this.f19084i).getParent()) == null) {
            return;
        }
        if (i10 != -1) {
            obtain = AccessibilityEvent.obtain(i11);
            S1.f o3 = o(i10);
            obtain.getText().add(o3.g());
            AccessibilityNodeInfo accessibilityNodeInfo = o3.f14924a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            obtain.setClassName(accessibilityNodeInfo.getClassName());
            obtain.setSource(view, i10);
            obtain.setPackageName(view.getContext().getPackageName());
        } else {
            obtain = AccessibilityEvent.obtain(i11);
            view.onInitializeAccessibilityEvent(obtain);
        }
        parent.requestSendAccessibilityEvent(view, obtain);
    }
}
