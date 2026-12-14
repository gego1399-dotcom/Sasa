package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0003\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/gF31878;", "T", "", "com/fingerprintjs/android/fpjs_pro_internal/U1", "com/fingerprintjs/android/fpjs_pro_internal/V1"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class gF31878<T> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28096d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28097e = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f28098a;

    /* renamed from: b, reason: collision with root package name */
    public final component2 f28099b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f28100c;

    public gF31878(String str, Object obj, component2 component2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this.f28098a = str;
        this.f28099b = component2Var;
        Object wrap = JSONObject.wrap(obj);
        this.f28100c = wrap == null ? JSONObject.NULL : wrap;
    }

    public String a() {
        int i10 = f28096d + 59;
        f28097e = i10 % 128;
        int i11 = i10 % 2;
        String str = this.f28098a;
        if (i11 == 0) {
            int i12 = 84 / 0;
        }
        return str;
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject(kotlin.collections.y.x(CollectionsKt.Y(new Pair(P28427.C1742e2.f27575e.vD14832N6715(), Integer.valueOf(c().getF27998e())), new Pair(P28427.I5.f27404e.vD14832N6715(), this.f28100c))));
        int i10 = f28097e + 45;
        f28096d = i10 % 128;
        if (i10 % 2 == 0) {
            return jSONObject;
        }
        throw null;
    }

    public component2 c() {
        f28096d = (f28097e + 123) % 128;
        int b7 = A3.b();
        int i10 = ~b7;
        int i11 = ~((i10 ^ (-194397274)) | (i10 & (-194397274)));
        int i12 = (((i11 & 1601813915) | (1601813915 ^ i11)) * (-1042)) + 930575582;
        int i13 = -(-((((-194397274) ^ b7) | ((-194397274) & b7)) * 521));
        int i14 = (i12 & i13) + (i12 | i13);
        int i15 = ~((b7 & (-1601813916)) | ((-1601813916) ^ b7));
        int i16 = (i15 & 1416214914) | (1416214914 ^ i15);
        int i17 = (i10 & 1601813915) | (i10 ^ 1601813915);
        int i18 = ~((i17 & (-194397274)) | (i17 ^ (-194397274)));
        int i19 = (((i16 & i18) | (i16 ^ i18)) * 521) + i14;
        int identityHashCode = System.identityHashCode(this);
        int i20 = (((~((470845223 ^ identityHashCode) | (470845223 & identityHashCode))) | 403735296) * (-502)) + 1539164333;
        int i21 = ~identityHashCode;
        int i22 = (i21 & 470845223) | (470845223 ^ i21);
        int i23 = (~((i22 & 107152623) | (i22 ^ 107152623))) * (-502);
        int i24 = (i20 & i23) + (i20 | i23);
        int i25 = -(-(((~((identityHashCode & (-107152624)) | ((-107152624) ^ identityHashCode))) | 470845223) * 502));
        int i26 = (i24 ^ i25) + ((i25 & i24) << 1);
        component2 component2Var = this.f28099b;
        if (i19 <= i26) {
            int i27 = 26 / 0;
        }
        return component2Var;
    }
}
