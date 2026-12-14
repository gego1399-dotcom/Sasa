package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/C0;", "", "d", "a", "c", "b", "Lcom/fingerprintjs/android/fpjs_pro_internal/C0$d;", "Lcom/fingerprintjs/android/fpjs_pro_internal/C0$a;", "Lcom/fingerprintjs/android/fpjs_pro_internal/C0$c;", "Lcom/fingerprintjs/android/fpjs_pro_internal/C0$b;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class C0 {

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/C0$a;", "Lcom/fingerprintjs/android/fpjs_pro_internal/C0;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends C0 {

        /* renamed from: a, reason: collision with root package name */
        public static final a f26999a = new a(null);
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/C0$b;", "Lcom/fingerprintjs/android/fpjs_pro_internal/C0;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b extends C0 {

        /* renamed from: a, reason: collision with root package name */
        public static final b f27000a = new b(null);

        static {
            int elapsedRealtime;
            int elapsedRealtime2;
            int i10 = C1981n2.f28313f;
            int i11 = i10 % 5851602;
            C1981n2.f28313f = i10 + 1;
            if (i11 != 0) {
                elapsedRealtime = C1981n2.f28314g;
            } else {
                elapsedRealtime = (int) SystemClock.elapsedRealtime();
                C1981n2.f28314g = elapsedRealtime;
            }
            int i12 = (~elapsedRealtime) | (-1288731481);
            int i13 = ~i12;
            int i14 = 812310245 - (~(-(-((((i13 & 1153444608) | (1153444608 ^ i13)) | (~(((-590020770) ^ elapsedRealtime) | ((-590020770) & elapsedRealtime)))) * (-252)))));
            int i15 = ~((i12 & (-725307642)) | (i12 ^ (-725307642)));
            int i16 = ~(elapsedRealtime | (-590020770));
            int i17 = (((i16 & i15) | (i15 ^ i16)) * 252) + (i14 & (-1638621320)) + ((-1638621320) | i14);
            int i18 = C1981n2.f28313f;
            int i19 = i18 % 5851602;
            C1981n2.f28313f = i18 + 1;
            if (i19 != 0) {
                elapsedRealtime2 = C1981n2.f28314g;
            } else {
                elapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                C1981n2.f28314g = elapsedRealtime2;
            }
            int i20 = ~(((-1882528341) & elapsedRealtime2) | ((-1882528341) ^ elapsedRealtime2));
            int i21 = (i20 & 270539344) | (270539344 ^ i20);
            int i22 = ~elapsedRealtime2;
            int i23 = (i22 ^ (-1814020143)) | (i22 & (-1814020143));
            int i24 = ~(i23 | 1882528340);
            int i25 = 1082521112 - (~(-(-(((i21 & i24) | (i21 ^ i24)) * 886))));
            int i26 = ~(i22 | 1882528340);
            int i27 = -(-(((i26 & (-1814020143)) | ((-1814020143) ^ i26)) * (-1772)));
            int i28 = (i25 & i27) + (i27 | i25);
            int i29 = -(-((~i23) * 886));
            if (i17 <= (i28 & i29) + (i29 | i28)) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/C0$c;", "Lcom/fingerprintjs/android/fpjs_pro_internal/C0;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c extends C0 {

        /* renamed from: a, reason: collision with root package name */
        public static final c f27001a = new c(null);
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/C0$d;", "Lcom/fingerprintjs/android/fpjs_pro_internal/C0;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class d extends C0 {

        /* renamed from: a, reason: collision with root package name */
        public static final d f27002a = new d(null);
    }

    public C0(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
