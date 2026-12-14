package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bÀ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/c1;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.c1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1925c1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1925c1 f27975a = new C1925c1();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f27976b = LazyKt.lazy(a.f27977c);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.c1$a */
    public static final class a extends Lambda implements Function0<Boolean> {

        /* renamed from: c, reason: collision with root package name */
        public static final a f27977c = new a(0);

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            boolean z5 = false;
            try {
                System.loadLibrary("fp");
                z5 = true;
            } catch (Exception | UnsatisfiedLinkError unused) {
            }
            return Boolean.valueOf(z5);
        }
    }

    public static boolean a() {
        return ((Boolean) f27976b.getValue()).booleanValue();
    }
}
