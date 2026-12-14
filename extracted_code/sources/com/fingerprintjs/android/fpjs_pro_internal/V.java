package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class V extends Lambda implements Function0<String> {

    /* renamed from: c, reason: collision with root package name */
    public static final V f27810c = new V(0);

    /* renamed from: d, reason: collision with root package name */
    public static int f27811d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27812e = 1;

    static {
        if ((((1 | 41) << 1) - (1 ^ 41)) % 2 != 0) {
            int i10 = 57 / 0;
        }
    }

    public V() {
        super(0);
    }

    public final String b() {
        String obj = StringsKt.g2(new String(FilesKt.c0(new File(P28427.C1786j6.f27619e.vD14832N6715())), kotlin.text.a.f50919a)).toString();
        int i10 = f27811d + 99;
        f27812e = i10 % 128;
        if (i10 % 2 != 0) {
            return obj;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f27812e;
        f27811d = (((i10 | 39) << 1) - (i10 ^ 39)) % 128;
        String b7 = b();
        f27812e = (f27811d + 125) % 128;
        return b7;
    }
}
