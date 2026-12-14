package Fa;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox;
import ya.o;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f5086a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f5087b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final String f5088c = o.a().getPackageName();

    /* renamed from: d, reason: collision with root package name */
    public static final SharedPreferences f5089d = o.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final SharedPreferences f5090e = o.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    public static final void a() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences sharedPreferences = f5089d;
        long j10 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
        if (j10 == 0) {
            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
        } else if (currentTimeMillis - j10 > 604800) {
            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
        }
    }

    public static ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        SharedPreferences sharedPreferences = f5090e;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("productId");
                long j10 = jSONObject.getLong("purchaseTime");
                String string2 = jSONObject.getString("purchaseToken");
                if (currentTimeMillis - (j10 / 1000) <= 86400 && !Intrinsics.areEqual(sharedPreferences.getString(string, ""), string2)) {
                    edit.putString(string, string2);
                    arrayList2.add(str);
                }
            } catch (JSONException unused) {
            }
        }
        edit.apply();
        return arrayList2;
    }

    public static Class c(Context context, String str) {
        Class<?> cls;
        HashMap hashMap = f5087b;
        Class cls2 = (Class) hashMap.get(str);
        if (cls2 != null) {
            return cls2;
        }
        try {
            cls = context.getClassLoader().loadClass(str);
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls != null) {
            hashMap.put(str, cls);
        }
        return cls;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Method d(String str, Class cls) {
        Class[] clsArr;
        HashMap hashMap = f5086a;
        Method method = (Method) hashMap.get(str);
        if (method != null) {
            return method;
        }
        int hashCode = str.hashCode();
        Class TYPE = Integer.TYPE;
        switch (hashCode) {
            case -1801122596:
                if (str.equals("getPurchases")) {
                    Intrinsics.c(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class};
                    break;
                }
                clsArr = null;
                break;
            case -1450694211:
                if (str.equals("isBillingSupported")) {
                    Intrinsics.c(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class};
                    break;
                }
                clsArr = null;
                break;
            case -1123215065:
                if (str.equals("asInterface")) {
                    clsArr = new Class[]{IBinder.class};
                    break;
                }
                clsArr = null;
                break;
            case -594356707:
                if (str.equals("getPurchaseHistory")) {
                    Intrinsics.c(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class, Bundle.class};
                    break;
                }
                clsArr = null;
                break;
            case -573310373:
                if (str.equals("getSkuDetails")) {
                    Intrinsics.c(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, Bundle.class};
                    break;
                }
                clsArr = null;
                break;
            default:
                clsArr = null;
                break;
        }
        Method A9 = clsArr == null ? Vb.c.A(cls, str, null) : Vb.c.A(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        if (A9 != null) {
            hashMap.put(str, A9);
        }
        return A9;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050 A[EDGE_INSN: B:18:0x0050->B:21:0x0050 BREAK  A[LOOP:0: B:6:0x0011->B:17:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList e(android.content.Context r6, java.lang.Object r7, java.lang.String r8) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r7 != 0) goto L8
            goto L50
        L8:
            boolean r1 = i(r6, r7, r8)
            if (r1 == 0) goto L50
            r1 = 0
            r2 = 0
            r3 = r1
        L11:
            r4 = 3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = Fa.g.f5088c
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r5, r8, r3}
            java.lang.String r4 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r5 = "getPurchases"
            java.lang.Object r3 = h(r6, r4, r5, r7, r3)
            if (r3 == 0) goto L49
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.String r4 = "RESPONSE_CODE"
            int r4 = r3.getInt(r4)
            if (r4 != 0) goto L49
            java.lang.String r4 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r4 = r3.getStringArrayList(r4)
            if (r4 == 0) goto L50
            int r5 = r4.size()
            int r5 = r5 + r2
            r0.addAll(r4)
            java.lang.String r2 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r2 = r3.getString(r2)
            r3 = r2
            r2 = r5
            goto L4a
        L49:
            r3 = r1
        L4a:
            r4 = 30
            if (r2 >= r4) goto L50
            if (r3 != 0) goto L11
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Fa.g.e(android.content.Context, java.lang.Object, java.lang.String):java.util.ArrayList");
    }

    public static final LinkedHashMap f(Context context, ArrayList arrayList, Object obj, boolean z5) {
        int i10;
        SharedPreferences sharedPreferences;
        int size;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            i10 = 0;
            sharedPreferences = f5089d;
            if (!hasNext) {
                break;
            }
            String sku = (String) it.next();
            String string = sharedPreferences.getString(sku, null);
            if (string != null) {
                List Q12 = StringsKt.Q1(string, new String[]{";"}, 2, 2);
                if (currentTimeMillis - Long.parseLong((String) Q12.get(0)) < 43200) {
                    Intrinsics.c(sku, "sku");
                    linkedHashMap.put(sku, Q12.get(1));
                }
            }
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (!linkedHashMap.containsKey(str)) {
                arrayList2.add(str);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (obj != null && !arrayList2.isEmpty()) {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList2);
            Object h6 = h(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, new Object[]{3, f5088c, z5 ? SubSampleInformationBox.TYPE : "inapp", bundle});
            if (h6 != null) {
                Bundle bundle2 = (Bundle) h6;
                if (bundle2.getInt("RESPONSE_CODE") == 0) {
                    ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                    if (stringArrayList != null && arrayList2.size() == stringArrayList.size() && arrayList2.size() - 1 >= 0) {
                        while (true) {
                            int i11 = i10 + 1;
                            String str2 = arrayList2.get(i10);
                            Intrinsics.c(str2, "skuList[i]");
                            String str3 = stringArrayList.get(i10);
                            Intrinsics.c(str3, "skuDetailsList[i]");
                            linkedHashMap2.put(str2, str3);
                            if (i11 > size) {
                                break;
                            }
                            i10 = i11;
                        }
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() / 1000;
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        edit.putString((String) entry.getKey(), currentTimeMillis2 + ';' + ((String) entry.getValue()));
                    }
                    edit.apply();
                }
            }
        }
        linkedHashMap.putAll(linkedHashMap2);
        return linkedHashMap;
    }

    public static boolean g(String skuDetail) {
        Intrinsics.d(skuDetail, "skuDetail");
        try {
            String optString = new JSONObject(skuDetail).optString("freeTrialPeriod");
            if (optString != null) {
                return optString.length() > 0;
            }
            return false;
        } catch (JSONException unused) {
            return false;
        }
    }

    public static Object h(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method d7;
        Class c2 = c(context, str);
        if (c2 == null || (d7 = d(str2, c2)) == null) {
            return null;
        }
        return Vb.c.I(c2, obj, d7, Arrays.copyOf(objArr, objArr.length));
    }

    public static boolean i(Context context, Object obj, String str) {
        Object h6;
        return (obj == null || (h6 = h(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, f5088c, str})) == null || ((Integer) h6).intValue() != 0) ? false : true;
    }
}
