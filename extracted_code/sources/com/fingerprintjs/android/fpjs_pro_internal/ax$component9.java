package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"com/fingerprintjs/android/fpjs_pro_internal/ax$component9", "", "b", "a", "Lcom/fingerprintjs/android/fpjs_pro_internal/ax$component9$b;", "Lcom/fingerprintjs/android/fpjs_pro_internal/ax$component9$a;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class ax$component9 {

    /* renamed from: a, reason: collision with root package name */
    public static int f27921a;

    /* renamed from: b, reason: collision with root package name */
    public static int f27922b;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/ax$component9$a;", "Lcom/fingerprintjs/android/fpjs_pro_internal/ax$component9;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends ax$component9 {

        /* renamed from: c, reason: collision with root package name */
        public static final a f27923c = new a(null);
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/ax$component9$b;", "Lcom/fingerprintjs/android/fpjs_pro_internal/ax$component9;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b extends ax$component9 {

        /* renamed from: c, reason: collision with root package name */
        public static final b f27924c = new b(null);
    }

    public ax$component9(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static int component9() {
        int i10 = f27921a;
        int i11 = i10 % 7198344;
        f27921a = i10 + 1;
        if (i11 != 0) {
            return f27922b;
        }
        int a2 = Rh.C.a(1158321449);
        f27922b = a2;
        return a2;
    }
}
