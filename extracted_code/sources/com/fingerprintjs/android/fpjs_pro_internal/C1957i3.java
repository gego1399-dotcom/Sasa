package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "", "", "b", "()Ljava/util/Map;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.i3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1957i3 extends Lambda implements Function0<Map<String, Boolean>> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28221d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28222e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1962j3 f28223c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1957i3(C1962j3 c1962j3) {
        super(0);
        this.f28223c = c1962j3;
    }

    public final Map<String, Boolean> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String vD14832N6715 = P28427.C1749f1.f27582e.vD14832N6715();
        C1962j3 c1962j3 = this.f28223c;
        bh d7 = C1962j3.d(c1962j3);
        Context b7 = C1962j3.b(c1962j3);
        if (!C1925c1.a()) {
            throw new C1920b1(null, null, 3, null);
        }
        linkedHashMap.put(vD14832N6715, d7.vD14832N6715(b7, "development_settings_enabled"));
        String vD14832N67152 = P28427.Z0.f27534e.vD14832N6715();
        bh d8 = C1962j3.d(c1962j3);
        Context b8 = C1962j3.b(c1962j3);
        if (!C1925c1.a()) {
            throw new C1920b1(null, null, 3, null);
        }
        linkedHashMap.put(vD14832N67152, d8.vD14832N6715(b8, "adb_enabled"));
        int i10 = f28222e;
        f28221d = ((i10 & 17) + (i10 | 17)) % 128;
        return linkedHashMap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Map<String, Boolean> invoke() {
        f28222e = (f28221d + 73) % 128;
        Map<String, Boolean> b7 = b();
        int i10 = f28221d;
        f28222e = ((i10 & 55) + (i10 | 55)) % 128;
        return b7;
    }
}
