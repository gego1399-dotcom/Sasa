package T0;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.talabat.R;
import h0.AbstractC3510v;
import java.util.LinkedHashMap;
import kl.C4061e;

/* loaded from: classes3.dex */
public abstract class o1 {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f15432a = new LinkedHashMap();

    public static final gl.j0 a(Context context) {
        gl.j0 j0Var;
        LinkedHashMap linkedHashMap = f15432a;
        synchronized (linkedHashMap) {
            try {
                Object obj = linkedHashMap.get(context);
                if (obj == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    fl.i a2 = Rd.A0.a(-1, null, null, 6);
                    S4.j jVar = new S4.j(new m1(contentResolver, uriFor, new n1(a2, P4.y.J(Looper.getMainLooper())), a2, context, null, 0));
                    dl.G0 d7 = dl.J.d();
                    C4061e c4061e = dl.W.f42970a;
                    obj = gl.a0.s(jVar, new il.d(Rd.A0.L(d7, il.o.f47249a)), new gl.i0(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, obj);
                }
                j0Var = (gl.j0) obj;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j0Var;
    }

    public static final AbstractC3510v b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC3510v) {
            return (AbstractC3510v) tag;
        }
        return null;
    }
}
