package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1958j extends Lambda implements Function1<Long, Boolean> {

    /* renamed from: c, reason: collision with root package name */
    public static final C1958j f28224c = new C1958j(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f28225d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28226e = 1;

    static {
        if (AbstractC1704b.d(0, -18, 1, 2) == 0) {
            int i10 = 25 / 0;
        }
    }

    public C1958j() {
        super(1);
    }

    public final Boolean a(long j10) {
        boolean z5;
        int i10 = f28225d;
        int i11 = i10 + 3;
        f28226e = i11 % 128;
        if (i11 % 2 != 0 ? j10 != 0 : j10 != 0) {
            f28226e = (i10 + 51) % 128;
            z5 = false;
        } else {
            z5 = true;
        }
        Boolean valueOf = Boolean.valueOf(z5);
        f28225d = (f28226e + 123) % 128;
        return valueOf;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(Long l10) {
        int i10 = f28225d;
        int i11 = ((i10 | 119) << 1) - (i10 ^ 119);
        f28226e = i11 % 128;
        Long l11 = l10;
        if (i11 % 2 == 0) {
            a(l11.longValue());
            throw null;
        }
        Boolean a2 = a(l11.longValue());
        int i12 = f28226e + 107;
        f28225d = i12 % 128;
        if (i12 % 2 == 0) {
            return a2;
        }
        throw null;
    }
}
