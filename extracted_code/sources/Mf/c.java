package Mf;

import L6.E;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f10266c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static volatile c f10267d;

    /* renamed from: a, reason: collision with root package name */
    public final Context f10268a;

    /* renamed from: b, reason: collision with root package name */
    public volatile ArrayList f10269b;

    public c(Context context) {
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        this.f10268a = applicationContext;
        f10266c.put("FireTVFOSDAT", e.a(applicationContext));
    }

    public static c a(Context context) {
        if (f10267d == null) {
            synchronized (c.class) {
                try {
                    if (f10267d == null) {
                        f10267d = new c(context);
                    }
                } finally {
                }
            }
        }
        return f10267d;
    }

    public final List b() {
        ArrayList arrayList;
        if (this.f10269b != null) {
            return this.f10269b;
        }
        synchronized (this) {
            if (this.f10269b != null) {
                arrayList = this.f10269b;
            } else {
                try {
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry : f10266c.entrySet()) {
                        if (((e) entry.getValue()).b()) {
                            d g8 = E.g(this.f10268a, (String) entry.getKey());
                            if (g8 != null) {
                                arrayList2.add(g8);
                            }
                        }
                    }
                    this.f10269b = arrayList2;
                    arrayList = this.f10269b;
                } catch (Exception e10) {
                    com.bumptech.glide.c.f(4, e10, "Error getting supported attestation mechanisms");
                    this.f10269b = new ArrayList();
                    return this.f10269b;
                }
            }
        }
        return arrayList;
    }
}
