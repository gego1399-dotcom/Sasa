package y4;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class D {

    /* renamed from: b, reason: collision with root package name */
    public final View f58247b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f58246a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f58248c = new ArrayList();

    public D(View view) {
        this.f58247b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof D)) {
            return false;
        }
        D d7 = (D) obj;
        return this.f58247b == d7.f58247b && this.f58246a.equals(d7.f58246a);
    }

    public final int hashCode() {
        return this.f58246a.hashCode() + (this.f58247b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder o3 = j0.f.o("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        o3.append(this.f58247b);
        o3.append("\n");
        String h6 = j0.f.h(o3.toString(), "    values:");
        HashMap hashMap = this.f58246a;
        for (String str : hashMap.keySet()) {
            h6 = h6 + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return h6;
    }
}
