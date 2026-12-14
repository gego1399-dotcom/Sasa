package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0001H\u000b¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "", "L", "p0", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1948h extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1948h f28182c = new C1948h(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f28183d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28184e = 1;

    public C1948h() {
        super(1);
    }

    public final Boolean a(List list) {
        Boolean bool = Boolean.FALSE;
        int i10 = f28183d;
        int i11 = i10 + 81;
        f28184e = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        int i12 = i10 + 15;
        f28184e = i12 % 128;
        if (i12 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        int i10 = f28184e;
        f28183d = ((i10 ^ 117) + ((i10 & 117) << 1)) % 128;
        Boolean a2 = a((List) obj);
        int i11 = f28184e;
        f28183d = ((i11 ^ 33) + ((i11 & 33) << 1)) % 128;
        return a2;
    }
}
