package Fa;

import android.content.SharedPreferences;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ya.o;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static SharedPreferences f5091a;

    /* renamed from: b, reason: collision with root package name */
    public static final CopyOnWriteArraySet f5092b = new CopyOnWriteArraySet();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f5093c = new ConcurrentHashMap();

    public static void a() {
        ConcurrentHashMap concurrentHashMap;
        SharedPreferences sharedPreferences = o.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
        SharedPreferences sharedPreferences2 = o.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
        if (sharedPreferences.contains("LAST_CLEARED_TIME")) {
            sharedPreferences.edit().clear().apply();
            sharedPreferences2.edit().clear().apply();
        }
        SharedPreferences sharedPreferences3 = o.a().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
        Intrinsics.c(sharedPreferences3, "getApplicationContext().getSharedPreferences(PRODUCT_DETAILS_STORE, Context.MODE_PRIVATE)");
        f5091a = sharedPreferences3;
        Collection stringSet = sharedPreferences3.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
        Collection hashSet = stringSet == null ? new HashSet() : stringSet;
        CopyOnWriteArraySet copyOnWriteArraySet = f5092b;
        copyOnWriteArraySet.addAll(hashSet);
        Iterator it = copyOnWriteArraySet.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            concurrentHashMap = f5093c;
            if (!hasNext) {
                break;
            }
            List Q12 = StringsKt.Q1((String) it.next(), new String[]{";"}, 2, 2);
            concurrentHashMap.put(Q12.get(0), Long.valueOf(Long.parseLong((String) Q12.get(1))));
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences sharedPreferences4 = f5091a;
        if (sharedPreferences4 == null) {
            Intrinsics.k("sharedPreferences");
            throw null;
        }
        long j10 = sharedPreferences4.getLong("LAST_CLEARED_TIME", 0L);
        if (j10 == 0) {
            SharedPreferences sharedPreferences5 = f5091a;
            if (sharedPreferences5 != null) {
                sharedPreferences5.edit().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
                return;
            } else {
                Intrinsics.k("sharedPreferences");
                throw null;
            }
        }
        if (currentTimeMillis - j10 > 604800) {
            for (Map.Entry entry : y.y(concurrentHashMap).entrySet()) {
                String str = (String) entry.getKey();
                long longValue = ((Number) entry.getValue()).longValue();
                if (currentTimeMillis - longValue > 86400) {
                    copyOnWriteArraySet.remove(str + ';' + longValue);
                    concurrentHashMap.remove(str);
                }
            }
            SharedPreferences sharedPreferences6 = f5091a;
            if (sharedPreferences6 == null) {
                Intrinsics.k("sharedPreferences");
                throw null;
            }
            sharedPreferences6.edit().putStringSet("PURCHASE_DETAILS_SET", copyOnWriteArraySet).putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
        }
    }
}
