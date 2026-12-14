package R1;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.talabat.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* renamed from: R1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0747b {

    /* renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f13130c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f13131a;

    /* renamed from: b, reason: collision with root package name */
    public final C0745a f13132b;

    public C0747b() {
        this(f13130c);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f13131a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public P2.u b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f13131a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new P2.u(7, accessibilityNodeProvider);
        }
        return null;
    }

    public final C0745a c() {
        return this.f13132b;
    }

    public void d(View view, AccessibilityEvent accessibilityEvent) {
        this.f13131a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void e(View view, S1.f fVar) {
        this.f13131a.onInitializeAccessibilityNodeInfo(view, fVar.f14924a);
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f13131a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean g(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f13131a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean h(View view, int i10, Bundle bundle) {
        boolean z5;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        boolean z6 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= list.size()) {
                break;
            }
            S1.c cVar = (S1.c) list.get(i11);
            if (cVar.b() == i10) {
                Class cls = cVar.f14922c;
                S1.o oVar = cVar.f14923d;
                if (oVar != null) {
                    if (cls != null) {
                        try {
                            if (cls.getDeclaredConstructor(null).newInstance(null) == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        } catch (Exception e10) {
                            Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e10);
                        }
                    }
                    z5 = oVar.d(view);
                }
            } else {
                i11++;
            }
        }
        z5 = false;
        if (!z5) {
            z5 = this.f13131a.performAccessibilityAction(view, i10, bundle);
        }
        if (z5 || i10 != R.id.accessibility_action_clickable_span || bundle == null) {
            return z5;
        }
        int i12 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i12)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            int i13 = 0;
            while (true) {
                if (clickableSpanArr == null || i13 >= clickableSpanArr.length) {
                    break;
                }
                if (clickableSpan.equals(clickableSpanArr[i13])) {
                    clickableSpan.onClick(view);
                    z6 = true;
                    break;
                }
                i13++;
            }
        }
        return z6;
    }

    public void i(View view, int i10) {
        this.f13131a.sendAccessibilityEvent(view, i10);
    }

    public void j(View view, AccessibilityEvent accessibilityEvent) {
        this.f13131a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0747b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f13131a = accessibilityDelegate;
        this.f13132b = new C0745a(this);
    }
}
