package Da;

import P4.y;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.protocol.User;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ya.o;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static WeakReference f3486a = new WeakReference(null);

    /* renamed from: b, reason: collision with root package name */
    public static Method f3487b;

    public static final View a(View view) {
        while (view != null) {
            if (Intrinsics.areEqual(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
                return view;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
        return null;
    }

    public static final ArrayList b(View view) {
        ViewGroup viewGroup;
        int childCount;
        ArrayList arrayList = new ArrayList();
        if ((view instanceof ViewGroup) && (childCount = (viewGroup = (ViewGroup) view).getChildCount()) > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                arrayList.add(viewGroup.getChildAt(i10));
                if (i11 >= childCount) {
                    break;
                }
                i10 = i11;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (r2.isInstance(r1) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (R1.InterfaceC0774s.class.isInstance(r1) != false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int c(android.view.View r4) {
        /*
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            boolean r0 = r4 instanceof android.widget.ImageView
            if (r0 == 0) goto Lb
            r0 = 2
            goto Lc
        Lb:
            r0 = 0
        Lc:
            boolean r1 = r4.isClickable()
            if (r1 == 0) goto L14
            r0 = r0 | 32
        L14:
            android.view.ViewParent r1 = r4.getParent()
            boolean r2 = r1 instanceof android.widget.AdapterView
            if (r2 == 0) goto L1d
            goto L39
        L1d:
            java.lang.String r2 = "android.support.v4.view.NestedScrollingChild"
            r3 = 0
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> L25
            goto L26
        L25:
            r2 = r3
        L26:
            if (r2 == 0) goto L2f
            boolean r2 = r2.isInstance(r1)
            if (r2 == 0) goto L2f
            goto L39
        L2f:
            java.lang.Class<R1.s> r3 = R1.InterfaceC0774s.class
        L31:
            if (r3 == 0) goto L3b
            boolean r1 = r3.isInstance(r1)
            if (r1 == 0) goto L3b
        L39:
            r0 = r0 | 512(0x200, float:7.175E-43)
        L3b:
            boolean r1 = r4 instanceof android.widget.TextView
            if (r1 == 0) goto L5f
            r1 = r0 | 1025(0x401, float:1.436E-42)
            boolean r2 = r4 instanceof android.widget.Button
            if (r2 == 0) goto L57
            r1 = r0 | 1029(0x405, float:1.442E-42)
            boolean r2 = r4 instanceof android.widget.Switch
            if (r2 == 0) goto L4e
            r0 = r0 | 9221(0x2405, float:1.2921E-41)
            goto L58
        L4e:
            boolean r2 = r4 instanceof android.widget.CheckBox
            if (r2 == 0) goto L57
            r1 = 33797(0x8405, float:4.736E-41)
            r0 = r0 | r1
            goto L58
        L57:
            r0 = r1
        L58:
            boolean r4 = r4 instanceof android.widget.EditText
            if (r4 == 0) goto L8e
            r0 = r0 | 2048(0x800, float:2.87E-42)
            goto L8e
        L5f:
            boolean r1 = r4 instanceof android.widget.Spinner
            if (r1 != 0) goto L8c
            boolean r1 = r4 instanceof android.widget.DatePicker
            if (r1 == 0) goto L68
            goto L8c
        L68:
            boolean r1 = r4 instanceof android.widget.RatingBar
            if (r1 == 0) goto L70
            r4 = 65536(0x10000, float:9.18355E-41)
            r0 = r0 | r4
            goto L8e
        L70:
            boolean r1 = r4 instanceof android.widget.RadioGroup
            if (r1 == 0) goto L77
            r0 = r0 | 16384(0x4000, float:2.2959E-41)
            goto L8e
        L77:
            boolean r1 = r4 instanceof android.view.ViewGroup
            if (r1 == 0) goto L8e
            java.lang.ref.WeakReference r1 = Da.g.f3486a
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            boolean r4 = j(r4, r1)
            if (r4 == 0) goto L8e
            r0 = r0 | 64
            goto L8e
        L8c:
            r0 = r0 | 4096(0x1000, float:5.74E-42)
        L8e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Da.g.c(android.view.View):int");
    }

    public static final JSONObject d(View view) {
        Intrinsics.d(view, "view");
        if (Intrinsics.areEqual(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
            f3486a = new WeakReference(view);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            k(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            ArrayList b7 = b(view);
            int size = b7.size() - 1;
            if (size >= 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    jSONArray.put(d((View) b7.get(i10)));
                    if (i11 > size) {
                        break;
                    }
                    i10 = i11;
                }
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("Da.g", "Failed to create JSONObject for view.", e10);
            return jSONObject;
        }
    }

    public static JSONObject e(View view) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("top", view.getTop());
            jSONObject.put("left", view.getLeft());
            jSONObject.put(Param.WIDTH, view.getWidth());
            jSONObject.put(Param.HEIGHT, view.getHeight());
            jSONObject.put("scrollx", view.getScrollX());
            jSONObject.put("scrolly", view.getScrollY());
            jSONObject.put(RemoteMessageConst.Notification.VISIBILITY, view.getVisibility());
            return jSONObject;
        } catch (JSONException e10) {
            Log.e("Da.g", "Failed to create JSONObject for dimension.", e10);
            return jSONObject;
        }
    }

    public static final View.OnClickListener f(View view) {
        Field declaredField;
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                return (View.OnClickListener) obj2;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnClickListener");
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        }
    }

    public static final View.OnTouchListener g(View view) {
        Field declaredField;
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                return (View.OnTouchListener) obj2;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnTouchListener");
        } catch (ClassNotFoundException unused) {
            HashSet hashSet = o.f58431a;
            return null;
        } catch (IllegalAccessException unused2) {
            HashSet hashSet2 = o.f58431a;
            return null;
        } catch (NoSuchFieldException unused3) {
            HashSet hashSet3 = o.f58431a;
            return null;
        }
    }

    public static final String h(View view) {
        String obj;
        CharSequence hint = view instanceof EditText ? ((EditText) view).getHint() : view instanceof TextView ? ((TextView) view).getHint() : null;
        return (hint == null || (obj = hint.toString()) == null) ? "" : obj;
    }

    public static final String i(View view) {
        CharSequence valueOf;
        Object selectedItem;
        String obj;
        if (view instanceof TextView) {
            valueOf = ((TextView) view).getText();
            if (view instanceof Switch) {
                valueOf = ((Switch) view).isChecked() ? "1" : "0";
            }
        } else if (view instanceof Spinner) {
            Spinner spinner = (Spinner) view;
            if (spinner.getCount() > 0 && (selectedItem = spinner.getSelectedItem()) != null) {
                valueOf = selectedItem.toString();
            }
            valueOf = null;
        } else if (view instanceof DatePicker) {
            DatePicker datePicker = (DatePicker) view;
            valueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(datePicker.getYear()), Integer.valueOf(datePicker.getMonth()), Integer.valueOf(datePicker.getDayOfMonth())}, 3));
        } else if (view instanceof TimePicker) {
            TimePicker timePicker = (TimePicker) view;
            Integer currentHour = timePicker.getCurrentHour();
            Intrinsics.c(currentHour, "view.currentHour");
            int intValue = currentHour.intValue();
            Integer currentMinute = timePicker.getCurrentMinute();
            Intrinsics.c(currentMinute, "view.currentMinute");
            valueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(intValue), Integer.valueOf(currentMinute.intValue())}, 2));
        } else if (view instanceof RadioGroup) {
            RadioGroup radioGroup = (RadioGroup) view;
            int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
            int childCount = radioGroup.getChildCount();
            if (childCount > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    View childAt = radioGroup.getChildAt(i10);
                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                        valueOf = ((RadioButton) childAt).getText();
                        break;
                    }
                    if (i11 >= childCount) {
                        break;
                    }
                    i10 = i11;
                }
            }
            valueOf = null;
        } else {
            if (view instanceof RatingBar) {
                valueOf = String.valueOf(((RatingBar) view).getRating());
            }
            valueOf = null;
        }
        return (valueOf == null || (obj = valueOf.toString()) == null) ? "" : obj;
    }

    public static boolean j(View view, View view2) {
        Intrinsics.d(view, "view");
        if (!Intrinsics.areEqual(view.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup")) {
            return false;
        }
        view.getLocationOnScreen(new int[2]);
        float[] fArr = {r2[0], r2[1]};
        if (f3487b == null) {
            try {
                Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                f3487b = declaredMethod;
                if (declaredMethod == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException unused) {
                HashSet hashSet = o.f58431a;
            } catch (NoSuchMethodException unused2) {
                HashSet hashSet2 = o.f58431a;
            }
        }
        Method method = f3487b;
        View view3 = null;
        if (method != null && view2 != null) {
            try {
                Object invoke = method.invoke(null, fArr, view2);
                if (invoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                }
                View view4 = (View) invoke;
                if (view4.getId() > 0) {
                    Object parent = view4.getParent();
                    if (parent == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                    }
                    view3 = (View) parent;
                }
            } catch (IllegalAccessException unused3) {
                HashSet hashSet3 = o.f58431a;
            } catch (InvocationTargetException unused4) {
                HashSet hashSet4 = o.f58431a;
            }
        }
        return view3 != null && view3.getId() == view.getId();
    }

    public static final void k(View view, JSONObject jSONObject) {
        Intrinsics.d(view, "view");
        try {
            String i10 = i(view);
            String h6 = h(view);
            Object tag = view.getTag();
            CharSequence contentDescription = view.getContentDescription();
            jSONObject.put("classname", view.getClass().getCanonicalName());
            jSONObject.put("classtypebitmask", c(view));
            jSONObject.put(User.JsonKeys.ID, view.getId());
            if (com.bumptech.glide.c.E(view)) {
                jSONObject.put("text", "");
                jSONObject.put("is_user_input", true);
            } else {
                jSONObject.put("text", y.C(y.H0(i10)));
            }
            jSONObject.put("hint", y.C(y.H0(h6)));
            if (tag != null) {
                jSONObject.put("tag", y.C(y.H0(tag.toString())));
            }
            if (contentDescription != null) {
                jSONObject.put("description", y.C(y.H0(contentDescription.toString())));
            }
            jSONObject.put("dimension", e(view));
        } catch (JSONException unused) {
            HashSet hashSet = o.f58431a;
        }
    }
}
