package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.LocationManager;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.q2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1993q2 extends Lambda implements Function1<SafeWithTimeoutProContext, List<? extends String>> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28369d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28370e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1996r2 f28371c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1993q2(C1996r2 c1996r2) {
        super(1);
        this.f28371c = c1996r2;
    }

    public final List<String> a(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f28370e;
        f28369d = (((i10 | 99) << 1) - (i10 ^ 99)) % 128;
        LocationManager c2 = C1996r2.c(this.f28371c);
        Intrinsics.checkNotNull(c2);
        List<String> allProviders = c2.getAllProviders();
        Intrinsics.checkNotNull(allProviders);
        ArrayList H4 = CollectionsKt.H(allProviders);
        int i11 = f28370e;
        f28369d = ((i11 & 69) + (i11 | 69)) % 128;
        return H4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ List<? extends String> invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f28370e;
        f28369d = ((i10 & 45) + (i10 | 45)) % 128;
        List<String> a2 = a(safeWithTimeoutProContext);
        f28370e = (f28369d + 83) % 128;
        return a2;
    }
}
