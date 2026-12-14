package La;

import Da.g;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final List f9804a = CollectionsKt.listOf(Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class);

    public static final ArrayList a(View view) {
        Intrinsics.d(view, "view");
        ArrayList arrayList = new ArrayList();
        Iterator it = f9804a.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (view.isClickable()) {
                    arrayList.add(view);
                }
                Iterator it2 = g.b(view).iterator();
                while (it2.hasNext()) {
                    arrayList.addAll(a((View) it2.next()));
                }
            } else if (((Class) it.next()).isInstance(view)) {
                break;
            }
        }
        return arrayList;
    }

    public static final JSONObject b(View view, View view2) {
        Intrinsics.d(view, "view");
        JSONObject jSONObject = new JSONObject();
        if (view == view2) {
            try {
                jSONObject.put("is_interacted", true);
            } catch (JSONException unused) {
            }
        }
        e(view, jSONObject);
        JSONArray jSONArray = new JSONArray();
        Iterator it = g.b(view).iterator();
        while (it.hasNext()) {
            jSONArray.put(b((View) it.next(), view2));
        }
        jSONObject.put("childviews", jSONArray);
        return jSONObject;
    }

    public static ArrayList c(View view) {
        ArrayList arrayList = new ArrayList();
        Iterator it = g.b(view).iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            String i10 = g.i(view2);
            if (i10.length() > 0) {
                arrayList.add(i10);
            }
            arrayList.addAll(c(view2));
        }
        return arrayList;
    }

    public static final String d(View hostView) {
        Intrinsics.d(hostView, "hostView");
        String i10 = g.i(hostView);
        if (i10.length() > 0) {
            return i10;
        }
        String join = TextUtils.join(" ", c(hostView));
        Intrinsics.c(join, "join(\" \", childrenText)");
        return join;
    }

    public static final void e(View view, JSONObject jSONObject) {
        Intrinsics.d(view, "view");
        try {
            String i10 = g.i(view);
            String h6 = g.h(view);
            jSONObject.put("classname", view.getClass().getSimpleName());
            jSONObject.put("classtypebitmask", g.c(view));
            if (i10.length() > 0) {
                jSONObject.put("text", i10);
            }
            if (h6.length() > 0) {
                jSONObject.put("hint", h6);
            }
            if (view instanceof EditText) {
                jSONObject.put("inputtype", ((EditText) view).getInputType());
            }
        } catch (JSONException unused) {
        }
    }
}
