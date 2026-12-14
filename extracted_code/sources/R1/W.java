package R1;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.C1259w;
import com.talabat.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap f13115a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Field f13116b = null;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f13117c = false;

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f13118d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* renamed from: e, reason: collision with root package name */
    public static final I f13119e = new I();

    /* renamed from: f, reason: collision with root package name */
    public static final K f13120f = new K();

    public static C0748b0 a(View view) {
        if (f13115a == null) {
            f13115a = new WeakHashMap();
        }
        C0748b0 c0748b0 = (C0748b0) f13115a.get(view);
        if (c0748b0 != null) {
            return c0748b0;
        }
        C0748b0 c0748b02 = new C0748b0(view);
        f13115a.put(view, c0748b02);
        return c0748b02;
    }

    public static void b(H0 h02, View view) {
        WindowInsets f6 = h02.f();
        if (f6 != null) {
            WindowInsets a2 = Build.VERSION.SDK_INT >= 30 ? T.a(view, f6) : L.a(view, f6);
            if (a2.equals(f6)) {
                return;
            }
            H0.g(view, a2);
        }
    }

    public static View.AccessibilityDelegate c(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return S.a(view);
        }
        if (f13117c) {
            return null;
        }
        if (f13116b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f13116b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f13117c = true;
                return null;
            }
        }
        try {
            Object obj = f13116b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f13117c = true;
            return null;
        }
    }

    public static CharSequence d(View view) {
        return (CharSequence) new J(1).a(view);
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] f(C1259w c1259w) {
        return Build.VERSION.SDK_INT >= 31 ? U.a(c1259w) : (String[]) c1259w.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void g(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z5 = d(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z5) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z5 ? 32 : 2048);
                obtain.setContentChangeTypes(i10);
                if (z5) {
                    obtain.getText().add(d(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i10 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                        return;
                    } catch (AbstractMethodError e10) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e10);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i10);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add(d(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0757g h(View view, C0757g c0757g) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(c0757g);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return U.b(view, c0757g);
        }
        W1.g gVar = (W1.g) view.getTag(R.id.tag_on_receive_content_listener);
        InterfaceC0780y interfaceC0780y = f13119e;
        if (gVar == null) {
            if (view instanceof InterfaceC0780y) {
                interfaceC0780y = (InterfaceC0780y) view;
            }
            return interfaceC0780y.onReceiveContent(c0757g);
        }
        C0757g a2 = W1.g.a(view, c0757g);
        if (a2 == null) {
            return null;
        }
        if (view instanceof InterfaceC0780y) {
            interfaceC0780y = (InterfaceC0780y) view;
        }
        return interfaceC0780y.onReceiveContent(a2);
    }

    public static void i(View view, int i10) {
        ArrayList e10 = e(view);
        for (int i11 = 0; i11 < e10.size(); i11++) {
            if (((S1.c) e10.get(i11)).b() == i10) {
                e10.remove(i11);
                return;
            }
        }
    }

    public static void j(View view, S1.c cVar, S1.o oVar) {
        S1.c a2 = cVar.a(oVar);
        View.AccessibilityDelegate c2 = c(view);
        C0747b c0747b = c2 == null ? null : c2 instanceof C0745a ? ((C0745a) c2).f13126a : new C0747b(c2);
        if (c0747b == null) {
            c0747b = new C0747b();
        }
        l(view, c0747b);
        i(view, a2.b());
        e(view).add(a2);
        g(view, 0);
    }

    public static void k(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            S.b(view, context, iArr, attributeSet, typedArray, i10, 0);
        }
    }

    public static void l(View view, C0747b c0747b) {
        if (c0747b == null && (c(view) instanceof C0745a)) {
            c0747b = new C0747b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0747b == null ? null : c0747b.c());
    }

    public static void m(View view, CharSequence charSequence) {
        new J(1).b(view, charSequence);
        K k10 = f13120f;
        if (charSequence == null) {
            k10.f13107a.remove(view);
            view.removeOnAttachStateChangeListener(k10);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(k10);
        } else {
            k10.f13107a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(k10);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(k10);
            }
        }
    }
}
