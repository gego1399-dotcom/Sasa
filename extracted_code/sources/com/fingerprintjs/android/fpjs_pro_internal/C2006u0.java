package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.u0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C2006u0 extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28450d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28451e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2010v0 f28452c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2006u0(C2010v0 c2010v0) {
        super(0);
        this.f28452c = c2010v0;
    }

    public final String b() {
        f28450d = (f28451e + 101) % 128;
        Object[] objArr = {this.f28452c};
        int a2 = C2020x2.a();
        String a10 = C2010v0.a(objArr, C2020x2.a(), C2020x2.a(), a2, 1947440971, C2020x2.a(), -1947440970);
        int i10 = f28450d;
        f28451e = (((i10 | 21) << 1) - (i10 ^ 21)) % 128;
        return a10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f28450d;
        int i11 = (i10 & 63) + (i10 | 63);
        f28451e = i11 % 128;
        if (i11 % 2 == 0) {
            b();
            throw null;
        }
        String b7 = b();
        f28451e = (f28450d + 13) % 128;
        return b7;
    }
}
