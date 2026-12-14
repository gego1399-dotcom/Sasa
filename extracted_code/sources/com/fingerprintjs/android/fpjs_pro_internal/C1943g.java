package com.fingerprintjs.android.fpjs_pro_internal;

import com.google.android.gms.location.LocationRequest;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1943g extends Lambda implements Function1<String, Boolean> {

    /* renamed from: c, reason: collision with root package name */
    public static final C1943g f28081c = new C1943g(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f28082d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28083e = 1;

    static {
        if (((1 ^ LocationRequest.PRIORITY_NO_POWER) + ((1 & LocationRequest.PRIORITY_NO_POWER) << 1)) % 2 != 0) {
            int i10 = 27 / 0;
        }
    }

    public C1943g() {
        super(1);
    }

    public final Boolean a(String str) {
        f28083e = (f28082d + 97) % 128;
        boolean z5 = false;
        if (str.length() == 0) {
            int i10 = f28083e;
            int i11 = (i10 ^ 75) + ((i10 & 75) << 1);
            f28082d = i11 % 128;
            if (i11 % 2 == 0) {
                z5 = true;
            }
        } else {
            int i12 = f28082d;
            f28083e = ((i12 ^ 117) + ((i12 & 117) << 1)) % 128;
        }
        return Boolean.valueOf(z5);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(String str) {
        f28082d = (f28083e + 117) % 128;
        Boolean a2 = a(str);
        int i10 = f28082d;
        int i11 = (i10 & 71) + (i10 | 71);
        f28083e = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 34 / 0;
        }
        return a2;
    }
}
