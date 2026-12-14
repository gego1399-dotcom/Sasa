package Fa;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f5057a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f5058b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f5059c;

    /* renamed from: d, reason: collision with root package name */
    public static a f5060d;

    /* renamed from: e, reason: collision with root package name */
    public static c f5061e;

    /* renamed from: f, reason: collision with root package name */
    public static Intent f5062f;

    /* renamed from: g, reason: collision with root package name */
    public static Object f5063g;

    public static final void a(Context context, ArrayList arrayList, boolean z5) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String purchase = (String) it.next();
            try {
                String sku = new JSONObject(purchase).getString("productId");
                Intrinsics.c(sku, "sku");
                Intrinsics.c(purchase, "purchase");
                hashMap.put(sku, purchase);
                arrayList2.add(sku);
            } catch (JSONException e10) {
                Log.e("Fa.d", "Error parsing in-app purchase data.", e10);
            }
        }
        HashMap hashMap2 = g.f5086a;
        for (Map.Entry entry : g.f(context, arrayList2, f5063g, z5).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) hashMap.get(str);
            if (str3 != null) {
                Ha.g.a(str3, str2, z5);
            }
        }
    }
}
