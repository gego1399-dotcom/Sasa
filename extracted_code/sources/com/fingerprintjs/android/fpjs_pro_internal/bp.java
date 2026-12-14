package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/bp;", "", "", "setPivotYN16904", "()Ljava/lang/Long;", "vD14832N6715"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class bp {

    /* renamed from: vD14832N6715, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    public final Long f27952a;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/bp$vD14832N6715;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.bp$vD14832N6715, reason: from kotlin metadata */
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static bp D8871(Companion companion, Integer num) {
            Long e10 = AbstractC1940f1.e();
            Long valueOf = num != null ? Long.valueOf(num.intValue()) : null;
            return new bp(e10, (e10 == null || valueOf == null) ? null : Long.valueOf(valueOf.longValue() + e10.longValue()), null);
        }
    }

    public bp(Long l10, Long l11, DefaultConstructorMarker defaultConstructorMarker) {
        this.f27952a = l11;
    }

    public final Long setPivotYN16904() {
        Long l10 = this.f27952a;
        if (l10 == null) {
            return null;
        }
        long longValue = l10.longValue();
        Long e10 = AbstractC1940f1.e();
        if (e10 != null) {
            return Long.valueOf(longValue - e10.longValue());
        }
        return null;
    }
}
