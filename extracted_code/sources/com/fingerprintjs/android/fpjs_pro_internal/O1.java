package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Build;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class O1 extends Lambda implements Function0<String> {

    /* renamed from: c, reason: collision with root package name */
    public static final O1 f27309c = new O1(0);

    /* renamed from: d, reason: collision with root package name */
    public static int f27310d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27311e = 1;

    static {
        if (AbstractC1704b.d(0, -78, 1, 2) == 0) {
            throw null;
        }
    }

    public O1() {
        super(0);
    }

    public final String b() {
        String str = Build.MODEL;
        int i10 = f27311e + 123;
        f27310d = i10 % 128;
        int i11 = i10 % 2;
        Intrinsics.checkNotNull(str);
        if (i11 == 0) {
            return str;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        f27310d = (f27311e + 39) % 128;
        String b7 = b();
        f27311e = (f27310d + 55) % 128;
        return b7;
    }
}
