package E1;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: E1.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0276p {

    /* renamed from: a, reason: collision with root package name */
    public final IconCompat f3711a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f3712b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f3713c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3714d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f3715e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f3716f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f3717g;

    public C0276p(int i10, String str, PendingIntent pendingIntent) {
        this(i10 != 0 ? IconCompat.c(null, "", i10) : null, str, pendingIntent, new Bundle());
    }

    public final C0277q a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f3716f;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                c0 c0Var = (c0) it.next();
                c0Var.getClass();
                arrayList2.add(c0Var);
            }
        }
        if (!arrayList.isEmpty()) {
        }
        return new C0277q(this.f3711a, this.f3712b, this.f3713c, this.f3715e, arrayList2.isEmpty() ? null : (c0[]) arrayList2.toArray(new c0[arrayList2.size()]), this.f3714d, this.f3717g);
    }

    public C0276p(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        this.f3714d = true;
        this.f3717g = true;
        this.f3711a = iconCompat;
        this.f3712b = C0280u.c(charSequence);
        this.f3713c = pendingIntent;
        this.f3715e = bundle;
        this.f3716f = null;
        this.f3714d = true;
        this.f3717g = true;
    }
}
