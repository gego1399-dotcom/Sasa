package La;

import Da.g;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import org.json.JSONObject;
import ya.o;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public static final HashSet f9817e = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final View.OnClickListener f9818a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f9819b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f9820c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9821d;

    public f(View view, View view2, String str) {
        this.f9818a = g.f(view);
        this.f9819b = new WeakReference(view2);
        this.f9820c = new WeakReference(view);
        String lowerCase = str.toLowerCase();
        Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase()");
        this.f9821d = p.k1(lowerCase, "activity", "");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intrinsics.d(view, "view");
        View.OnClickListener onClickListener = this.f9818a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        View view2 = (View) this.f9819b.get();
        View view3 = (View) this.f9820c.get();
        if (view2 == null || view3 == null) {
            return;
        }
        try {
            String d7 = b.d(view3);
            String b7 = a.b(d7, view3);
            if (b7 == null) {
                return;
            }
            LinkedHashMap linkedHashMap = a.f9801a;
            String str = linkedHashMap.containsKey(b7) ? (String) linkedHashMap.get(b7) : null;
            if (str != null) {
                if (Intrinsics.areEqual(str, "other")) {
                    return;
                }
                o.c().execute(new Aa.c(21, str, d7));
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("view", b.b(view2, view3));
                jSONObject.put("screenname", this.f9821d);
                o.c().execute(new e(jSONObject, d7, this, b7));
            }
        } catch (Exception unused) {
        }
    }
}
