package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Process;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003"}, d2 = {"com/fingerprintjs/android/fpjs_pro_internal/copy$D8871", "", "a", "Lcom/fingerprintjs/android/fpjs_pro_internal/copy$D8871$a;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class copy$D8871 {

    /* renamed from: a, reason: collision with root package name */
    public static int f28011a;

    /* renamed from: b, reason: collision with root package name */
    public static int f28012b;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/copy$D8871$a;", "Lcom/fingerprintjs/android/fpjs_pro_internal/copy$D8871;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends copy$D8871 {

        /* renamed from: c, reason: collision with root package name */
        public static final a f28013c = new a(null);
    }

    public copy$D8871(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static int component5() {
        int i10 = f28011a;
        int i11 = i10 % 8702024;
        f28011a = i10 + 1;
        if (i11 != 0) {
            return f28012b;
        }
        int myPid = Process.myPid();
        f28012b = myPid;
        return myPid;
    }
}
