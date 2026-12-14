package com.incognia.internal;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class mTX {

    /* renamed from: b, reason: collision with root package name */
    public static final String f37692b = ICR.b(new byte[]{-25, -64, 126, 29, 6, 5, -81, -23, -98, -69, -39, -92, 22, -21, -113, 95, -23, 39, -118, 116, 45, -57, -75, 97, 25, 35, -31, -11, 114, -23, -60, 35});

    /* renamed from: W, reason: collision with root package name */
    public static final String f37691W = ICR.b(new byte[]{123, -82, 13, -45, 118, 57, -81, 69, 88, -87, -89, 122, 74, -6, -9, -55, 21, -103, -92, -39, -121, -69, -10, -125, -118, -64, 69, 68, -59, -50, -83, 25});

    public static JSONObject b(uK uKVar) {
        JSONObject jSONObject = new JSONObject();
        Boolean bool = uKVar.f38254b;
        if (bool != null) {
            jSONObject.put(f37692b, bool.booleanValue());
        }
        VXt vXt = uKVar.f38253W;
        if (vXt != null) {
            String str = f37691W;
            String str2 = Dih.f35344b;
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = vXt.f36574b;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                fZ fZVar = (fZ) obj;
                String str3 = F3.f35425b;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(F3.f35425b, fZVar.f37219b);
                jSONObject3.put(F3.f35424W, fZVar.f37218W);
                jSONArray.put(jSONObject3);
            }
            jSONObject2.put(Dih.f35344b, jSONArray);
            jSONObject2.put(Dih.f35343W, vXt.f36573W);
            jSONObject2.put(Dih.f35345f9, vXt.f36575f9);
            jSONObject2.put(Dih.sVU, vXt.sVU);
            jSONObject.put(str, jSONObject2);
        }
        return jSONObject;
    }
}
