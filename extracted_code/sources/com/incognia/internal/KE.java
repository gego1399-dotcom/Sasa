package com.incognia.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class KE {

    /* renamed from: W, reason: collision with root package name */
    public static final String f35788W = (String) wGk.f38436L2.getValue();

    /* renamed from: f9, reason: collision with root package name */
    public static final String f35789f9 = (String) wGk.f38482X.getValue();

    /* renamed from: b, reason: collision with root package name */
    public final S0A f35790b;

    public KE(S0A s0a) {
        this.f35790b = s0a;
    }

    public static String W(String str) {
        if (str == null || str.length() == 0 || new Regex(W7z.f36626b).c(str)) {
            return str;
        }
        return null;
    }

    public final String b(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        S0A s0a = this.f35790b;
        int optInt = ((JSONObject) s0a.f36368b.get()).optInt(f35788W, 250);
        String str2 = W7z.f36626b;
        int length = str.length();
        if (length < 0 || length > optInt) {
            return null;
        }
        return str;
    }

    public final List b(List list, List list2) {
        if (list == null || list.isEmpty()) {
            return list;
        }
        int optInt = ((JSONObject) this.f35790b.f36368b.get()).optInt(f35789f9, 3);
        return list.size() <= optInt ? list : list2.isEmpty() ? CollectionsKt.z0(list, optInt) : CollectionsKt.z0(CollectionsKt.R(list, CollectionsKt.K0(list2)), optInt);
    }
}
