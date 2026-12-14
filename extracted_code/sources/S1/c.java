package S1;

import E1.I;
import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f14910e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f14911f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f14912g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f14913h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f14914i;

    /* renamed from: j, reason: collision with root package name */
    public static final c f14915j;

    /* renamed from: k, reason: collision with root package name */
    public static final c f14916k;

    /* renamed from: l, reason: collision with root package name */
    public static final c f14917l;
    public static final c m;
    public static final c n;

    /* renamed from: o, reason: collision with root package name */
    public static final c f14918o;

    /* renamed from: p, reason: collision with root package name */
    public static final c f14919p;

    /* renamed from: a, reason: collision with root package name */
    public final Object f14920a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14921b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f14922c;

    /* renamed from: d, reason: collision with root package name */
    public final o f14923d;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
        new c(1, (String) null);
        new c(2, (String) null);
        new c(4, (String) null);
        new c(8, (String) null);
        f14910e = new c(16, (String) null);
        new c(32, (String) null);
        f14911f = new c(64, (String) null);
        f14912g = new c(128, (String) null);
        new c(256, h.class);
        new c(512, h.class);
        new c(1024, i.class);
        new c(2048, i.class);
        f14913h = new c(4096, (String) null);
        f14914i = new c(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, (String) null);
        new c(16384, (String) null);
        new c(32768, (String) null);
        new c(65536, (String) null);
        new c(131072, m.class);
        f14915j = new c(262144, (String) null);
        f14916k = new c(524288, (String) null);
        f14917l = new c(1048576, (String) null);
        new c(2097152, n.class);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, k.class);
        m = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        n = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f14918o = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        f14919p = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i10 = Build.VERSION.SDK_INT;
        new c(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new c(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new c(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new c(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, l.class);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, j.class);
        new c(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new c(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new c(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new c(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new c(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new c(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new c(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new c(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new c(i10 >= 34 ? Qf.b.f() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        int i11 = N1.a.f10482a;
        if (i10 >= 36 && I.a() >= 3600001) {
            accessibilityAction = e.a();
        }
        new c(accessibilityAction, R.id.ALT, null, null, null);
    }

    public c(int i10, String str) {
        this(null, i10, str, null, null);
    }

    public final c a(o oVar) {
        return new c(null, this.f14921b, null, oVar, this.f14922c);
    }

    public final int b() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f14920a).getId();
    }

    public final CharSequence c() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f14920a).getLabel();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        Object obj2 = ((c) obj).f14920a;
        Object obj3 = this.f14920a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f14920a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AccessibilityActionCompat: ");
        String d7 = f.d(this.f14921b);
        if (d7.equals("ACTION_UNKNOWN") && c() != null) {
            d7 = c().toString();
        }
        sb2.append(d7);
        return sb2.toString();
    }

    public c(int i10, Class cls) {
        this(null, i10, null, null, cls);
    }

    public c(Object obj, int i10, CharSequence charSequence, o oVar, Class cls) {
        this.f14921b = i10;
        this.f14923d = oVar;
        if (obj == null) {
            this.f14920a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
        } else {
            this.f14920a = obj;
        }
        this.f14922c = cls;
    }
}
