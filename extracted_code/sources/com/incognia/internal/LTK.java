package com.incognia.internal;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LTK {
    public static final ArrayList gmP;

    /* renamed from: W, reason: collision with root package name */
    public final z5 f35845W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f35846b;

    /* renamed from: f9, reason: collision with root package name */
    public final ArrayList f35847f9;
    public TCP sVU;

    static {
        ArrayList arrayList = new ArrayList(3);
        for (int i10 = 0; i10 < 3; i10++) {
            arrayList.add(Long.valueOf(TimeUnit.SECONDS.toMillis(5L)));
        }
        gmP = arrayList;
    }

    public LTK(S0A s0a, pl2 pl2Var, z5 z5Var) {
        this.f35846b = pl2Var;
        this.f35845W = z5Var;
        String str = (String) wGk.f38555v.getValue();
        ArrayList arrayList = gmP;
        JSONArray optJSONArray = ((JSONObject) s0a.f36368b.get()).optJSONArray(str);
        if (optJSONArray != null) {
            ArrayList arrayList2 = new ArrayList();
            try {
                int length = optJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    arrayList2.add(Long.valueOf(optJSONArray.getLong(i10)));
                }
                arrayList = arrayList2;
            } catch (JSONException unused) {
            }
        }
        this.f35847f9 = arrayList;
    }
}
