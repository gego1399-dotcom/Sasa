package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/ca;", "p0", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/ca;)[B"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.i1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1955i1 extends Lambda implements Function1<ca, byte[]> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ cf f28215c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1960j1 f28216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1955i1(cf cfVar, C1960j1 c1960j1) {
        super(1);
        this.f28215c = cfVar;
        this.f28216d = c1960j1;
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final byte[] invoke(ca caVar) {
        byte[] component5;
        JSONObject jSONObject = new JSONObject(this.f28215c.a(caVar));
        C1960j1 c1960j1 = this.f28216d;
        ((F1) c1960j1.f28234a).getClass();
        jSONObject.toString(2);
        byte[] bytes = jSONObject.toString().getBytes(kotlin.text.a.f50919a);
        cj cjVar = c1960j1.f28235b;
        return (cjVar == null || (component5 = cjVar.component5(bytes)) == null) ? bytes : component5;
    }
}
