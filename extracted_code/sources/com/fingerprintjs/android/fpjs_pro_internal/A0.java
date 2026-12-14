package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.pm.PackageManager;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Lcom/fingerprintjs/android/fpjs_pro_internal/w0;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Lcom/fingerprintjs/android/fpjs_pro_internal/w0;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class A0 extends Lambda implements Function1<SafeWithTimeoutProContext, C2014w0> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ W2.o f26940c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26941d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(W2.o oVar, String str) {
        super(1);
        this.f26940c = oVar;
        this.f26941d = str;
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C2014w0 invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = W2.o.f17399c;
        int i11 = ((i10 & 79) + (i10 | 79)) % 128;
        PackageManager packageManager = (PackageManager) this.f26940c.f17407b;
        W2.o.f17399c = (((i11 | 125) << 1) - (i11 ^ 125)) % 128;
        Intrinsics.checkNotNull(packageManager);
        return new C2014w0(packageManager.getApplicationInfo(this.f26941d, 128).dataDir);
    }
}
