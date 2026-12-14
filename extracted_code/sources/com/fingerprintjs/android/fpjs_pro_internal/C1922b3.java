package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.b3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1922b3 extends Lambda implements Function1<SafeWithTimeoutProContext, String> {

    /* renamed from: c, reason: collision with root package name */
    public static final C1922b3 f27943c = new C1922b3(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f27944d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27945e = 1;

    public C1922b3() {
        super(1);
    }

    public final String a(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f27945e;
        f27944d = ((i10 & 29) + (i10 | 29)) % 128;
        TimeZone timeZone = TimeZone.getDefault();
        Intrinsics.checkNotNull(timeZone);
        String id2 = timeZone.getID();
        Intrinsics.checkNotNull(id2);
        f27944d = (f27945e + 33) % 128;
        return id2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ String invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f27944d;
        f27945e = ((i10 ^ 69) + ((i10 & 69) << 1)) % 128;
        String a2 = a(safeWithTimeoutProContext);
        f27944d = (f27945e + 115) % 128;
        return a2;
    }
}
