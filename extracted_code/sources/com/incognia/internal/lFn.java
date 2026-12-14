package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class lFn extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final lFn f37605b = new lFn();

    public lFn() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte[] bArr = (byte[]) obj;
        if (bArr.length == 0) {
            return null;
        }
        String str = hEG.f37321b;
        JSONObject b7 = xFC.b(bArr);
        String str2 = hEG.f37321b;
        JSONObject jSONObject = !b7.isNull(str2) ? b7.getJSONObject(str2) : null;
        String str3 = hEG.f37320W;
        Long valueOf = !b7.isNull(str3) ? Long.valueOf(b7.getLong(str3)) : null;
        String str4 = hEG.f37322f9;
        return new JMS(jSONObject, valueOf, b7.isNull(str4) ? null : Long.valueOf(b7.getLong(str4)));
    }
}
