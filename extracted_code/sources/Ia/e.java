package Ia;

import Qj.f;
import Qj.g;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.room.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.x;
import nc.C4415t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ya.v;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f7752a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final List f7753b = CollectionsKt.listOf("other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");

    /* renamed from: c, reason: collision with root package name */
    public static final List f7754c = CollectionsKt.listOf("none", "address", "health");

    /* JADX WARN: Code restructure failed: missing block: B:12:0x006e, code lost:
    
        if (kotlin.text.StringsKt.w1(r7, "en", false) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a() {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap r1 = Ia.e.f7752a
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = 0
            r6 = r2
            r8 = r3
        L13:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Lac
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            Ia.d r4 = (Ia.d) r4
            Ia.c r7 = Ia.c.f7742b
            java.lang.String r7 = r7.b()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
            if (r7 == 0) goto L7c
            java.lang.String r6 = r4.a()
            int r7 = r4.e()
            int r8 = java.lang.Math.max(r8, r7)
            Na.s r7 = Na.C0622s.f10707a
            Na.q r7 = Na.EnumC0621q.SuggestedEvents
            boolean r7 = Na.C0622s.b(r7)
            if (r7 == 0) goto L7c
            android.content.Context r7 = ya.o.a()     // Catch: java.lang.Exception -> L5c
            android.content.res.Resources r7 = r7.getResources()     // Catch: java.lang.Exception -> L5c
            android.content.res.Configuration r7 = r7.getConfiguration()     // Catch: java.lang.Exception -> L5c
            java.util.Locale r7 = r7.locale     // Catch: java.lang.Exception -> L5c
            goto L5d
        L5c:
            r7 = r2
        L5d:
            if (r7 == 0) goto L70
            java.lang.String r7 = r7.getLanguage()
            java.lang.String r9 = "locale.language"
            kotlin.jvm.internal.Intrinsics.c(r7, r9)
            java.lang.String r9 = "en"
            boolean r7 = kotlin.text.StringsKt.w1(r7, r9, r3)
            if (r7 == 0) goto L7c
        L70:
            Aa.a r7 = new Aa.a
            r9 = 3
            r7.<init>(r9)
            r4.f(r7)
            r0.add(r4)
        L7c:
            Ia.c r7 = Ia.c.f7741a
            java.lang.String r7 = r7.b()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
            if (r5 == 0) goto L13
            java.lang.String r6 = r4.a()
            int r5 = r4.e()
            int r8 = java.lang.Math.max(r8, r5)
            Na.s r5 = Na.C0622s.f10707a
            Na.q r5 = Na.EnumC0621q.IntelligentIntegrity
            boolean r5 = Na.C0622s.b(r5)
            if (r5 == 0) goto L13
            Aa.a r5 = new Aa.a
            r7 = 4
            r5.<init>(r7)
            r4.f(r5)
            r0.add(r4)
            goto L13
        Lac:
            if (r6 == 0) goto Lc2
            if (r8 <= 0) goto Lc2
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto Lc2
            Ia.d r4 = new Ia.d
            r7 = 0
            r9 = 0
            java.lang.String r5 = "MTML"
            r4.<init>(r5, r6, r7, r8, r9)
            Ol.d.r(r4, r0)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ia.e.a():void");
    }

    public static JSONObject b() {
        Bundle bundle = new Bundle();
        bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
        String str = v.f58450j;
        v k10 = C4415t.k(null, "app/model_asset", null);
        k10.f58456d = bundle;
        JSONObject jSONObject = k10.c().f58471b;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("data");
            int length = jSONArray.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                    jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                    jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                    jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                    if (jSONObject3.has("rules_uri")) {
                        jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                    }
                    jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return jSONObject2;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public static final String[] c(c cVar, float[][] fArr, String[] strArr) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        d dVar = (d) f7752a.get(cVar.b());
        b b7 = dVar == null ? null : dVar.b();
        if (b7 != null) {
            float[] c2 = dVar.c();
            int length = strArr.length;
            int length2 = fArr[0].length;
            a aVar = new a(new int[]{length, length2});
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    System.arraycopy(fArr[i10], 0, aVar.a(), i10 * length2, length2);
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            a a2 = b7.a(aVar, strArr, cVar.a());
            if (a2 != null && c2 != null && a2.a().length != 0 && c2.length != 0) {
                int ordinal = cVar.ordinal();
                if (ordinal == 0) {
                    int b8 = a2.b(0);
                    int b10 = a2.b(1);
                    float[] a10 = a2.a();
                    if (b10 == c2.length) {
                        g U12 = I.U1(0, b8);
                        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(U12, 10);
                        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                        Iterator it = U12.iterator();
                        while (((f) it).f12962c) {
                            int nextInt = ((x) it).nextInt();
                            int length3 = c2.length;
                            Object obj = "none";
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < length3) {
                                int i14 = i13 + 1;
                                if (a10[(nextInt * b10) + i13] >= c2[i12]) {
                                    obj = f7754c.get(i13);
                                }
                                i12++;
                                i13 = i14;
                            }
                            arrayList.add((String) obj);
                        }
                        Object[] array = arrayList.toArray(new String[0]);
                        if (array != null) {
                            return (String[]) array;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                } else {
                    if (ordinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    int b11 = a2.b(0);
                    int b12 = a2.b(1);
                    float[] a11 = a2.a();
                    if (b12 == c2.length) {
                        g U13 = I.U1(0, b11);
                        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(U13, 10);
                        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                        Iterator it2 = U13.iterator();
                        while (((f) it2).f12962c) {
                            int nextInt2 = ((x) it2).nextInt();
                            int length4 = c2.length;
                            Object obj2 = "other";
                            int i15 = 0;
                            int i16 = 0;
                            while (i15 < length4) {
                                int i17 = i16 + 1;
                                if (a11[(nextInt2 * b12) + i16] >= c2[i15]) {
                                    obj2 = f7753b.get(i16);
                                }
                                i15++;
                                i16 = i17;
                            }
                            arrayList2.add((String) obj2);
                        }
                        Object[] array2 = arrayList2.toArray(new String[0]);
                        if (array2 != null) {
                            return (String[]) array2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
            }
        }
        return null;
    }
}
