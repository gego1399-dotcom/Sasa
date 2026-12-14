package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/component2;", "", "b", "a", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$a;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class component2 {

    /* renamed from: b, reason: collision with root package name */
    public static int f27991b = 1;

    /* renamed from: c, reason: collision with root package name */
    public static int f27992c;

    /* renamed from: d, reason: collision with root package name */
    public static int f27993d;

    /* renamed from: a, reason: collision with root package name */
    public final int f27994a;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\n\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/component2$a;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class a extends component2 {

        /* renamed from: e, reason: collision with root package name */
        public static final a f27995e = new a(0, null);

        /* renamed from: f, reason: collision with root package name */
        public static int f27996f = 0;

        /* renamed from: g, reason: collision with root package name */
        public static int f27997g = 1;

        static {
            if (25 % 2 == 0) {
                int i10 = 1 / 0;
            }
        }

        public final boolean equals(Object obj) {
            int i10 = f27997g;
            int i11 = (i10 + 67) % 128;
            f27996f = i11;
            if (this == obj) {
                f27997g = (i11 + 1) % 128;
                return true;
            }
            if (obj instanceof a) {
                f27997g = ((i11 & 37) + (i11 | 37)) % 128;
                return true;
            }
            int i12 = ((i10 & 5) + (i10 | 5)) % 128;
            f27996f = i12;
            int i13 = i12 + 35;
            f27997g = i13 % 128;
            if (i13 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public final int hashCode() {
            int i10 = f27997g;
            int i11 = ((i10 | 71) << 1) - (i10 ^ 71);
            f27996f = i11 % 128;
            if (i11 % 2 == 0) {
                return 1760430767;
            }
            throw null;
        }

        public final String toString() {
            int i10;
            f27997g = (f27996f + 121) % 128;
            int i11 = com.fingerprintjs.android.fpjs_pro.r.f26930e;
            int i12 = i11 % 7047851;
            com.fingerprintjs.android.fpjs_pro.r.f26930e = i11 + 1;
            if (i12 != 0) {
                i10 = com.fingerprintjs.android.fpjs_pro.r.f26931f;
            } else {
                i10 = (int) Runtime.getRuntime().totalMemory();
                com.fingerprintjs.android.fpjs_pro.r.f26931f = i10;
            }
            int i13 = -(-(((~(1328100320 | i10)) | 117511104) * (-502)));
            int i14 = (((((-681443459) | i13) << 1) - (i13 ^ (-681443459))) - (~(-(-((~((~i10) | (-537280516))) * (-502)))))) - 1;
            int i15 = ~((i10 & 654791619) | (654791619 ^ i10));
            int i16 = (((i15 & 1328100320) | (1328100320 ^ i15)) * 502) + i14;
            int identityHashCode = System.identityHashCode(this);
            int i17 = ~identityHashCode;
            int i18 = ((1865669851 | i17) * (-369)) + 2035404426;
            int i19 = ~(((-1813076052) ^ i17) | ((-1813076052) & i17));
            int i20 = -(-(((i19 & 1663222938) | (1663222938 ^ i19)) * (-369)));
            int i21 = (i18 & i20) + (i18 | i20);
            int i22 = ~((identityHashCode & 1813076051) | (1813076051 ^ identityHashCode));
            int i23 = (i22 & 52593800) | (52593800 ^ i22);
            int i24 = ~((i17 & (-1813076052)) | ((-1813076052) ^ i17) | 1663222938);
            int i25 = ((i23 & i24) | (i23 ^ i24)) * 369;
            if (i16 > (i21 ^ i25) + ((i25 & i21) << 1)) {
                int i26 = 9 / 0;
            }
            return "D8871";
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2;", "a", "b", "c", "d", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b$a;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b$b;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b$c;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b$d;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class b extends component2 {

        /* renamed from: e, reason: collision with root package name */
        public final int f27998e;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\n\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b$a;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b;"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class a extends b {

            /* renamed from: f, reason: collision with root package name */
            public static final a f27999f = new a(-1, null);

            /* renamed from: g, reason: collision with root package name */
            public static int f28000g = 0;

            /* renamed from: h, reason: collision with root package name */
            public static int f28001h = 1;

            static {
                if (AbstractC1704b.d(0, -70, 1, 2) == 0) {
                    int i10 = 15 / 0;
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
            
                throw null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
            
                r5 = (com.fingerprintjs.android.fpjs_pro_internal.component2.b.a) r5;
                r5 = (r0 & 71) + (r0 | 71);
                com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f28001h = r5 % 128;
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
            
                if ((r5 % 2) != 0) goto L19;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
            
                r5 = 95 / 0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
            
                return true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0016, code lost:
            
                return true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0014, code lost:
            
                if (r4 == r5) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
            
                if (r4 == r5) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
            
                if ((r5 instanceof com.fingerprintjs.android.fpjs_pro_internal.component2.b.a) != false) goto L16;
             */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
            
                r0 = (r0 + 103) % 128;
                com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f28001h = r0;
                r0 = r0 + 125;
                com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f28000g = r0 % 128;
             */
            /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
            
                if ((r0 % 2) != 0) goto L14;
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
            
                return false;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean equals(java.lang.Object r5) {
                /*
                    r4 = this;
                    int r0 = com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f28000g
                    int r1 = r0 + 91
                    int r2 = r1 % 128
                    com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f28001h = r2
                    int r1 = r1 % 2
                    r2 = 1
                    r3 = 0
                    if (r1 != 0) goto L14
                    r1 = 98
                    int r1 = r1 / r3
                    if (r4 != r5) goto L17
                    goto L16
                L14:
                    if (r4 != r5) goto L17
                L16:
                    return r2
                L17:
                    boolean r1 = r5 instanceof com.fingerprintjs.android.fpjs_pro_internal.component2.b.a
                    if (r1 != 0) goto L2e
                    int r0 = r0 + 103
                    int r0 = r0 % 128
                    com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f28001h = r0
                    int r0 = r0 + 125
                    int r5 = r0 % 128
                    com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f28000g = r5
                    int r0 = r0 % 2
                    if (r0 != 0) goto L2c
                    return r3
                L2c:
                    r5 = 0
                    throw r5
                L2e:
                    com.fingerprintjs.android.fpjs_pro_internal.component2$b$a r5 = (com.fingerprintjs.android.fpjs_pro_internal.component2.b.a) r5
                    r5 = r0 & 71
                    r0 = r0 | 71
                    int r5 = r5 + r0
                    int r0 = r5 % 128
                    com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f28001h = r0
                    int r5 = r5 % 2
                    if (r5 != 0) goto L40
                    r5 = 95
                    int r5 = r5 / r3
                L40:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.equals(java.lang.Object):boolean");
            }

            public final int hashCode() {
                int i10 = f28001h + 55;
                f28000g = i10 % 128;
                if (i10 % 2 == 0) {
                    return -857063736;
                }
                throw null;
            }

            public final String toString() {
                int i10 = f28001h;
                int i11 = ((i10 | 45) << 1) - (i10 ^ 45);
                int i12 = i11 % 128;
                f28000g = i12;
                if (i11 % 2 != 0) {
                    throw null;
                }
                int i13 = (i12 ^ 97) + ((i12 & 97) << 1);
                f28001h = i13 % 128;
                if (i13 % 2 == 0) {
                    int i14 = 69 / 0;
                }
                return "D8871";
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\n\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b$b;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b;"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.component2$b$b, reason: collision with other inner class name */
        public static final /* data */ class C0001b extends b {

            /* renamed from: f, reason: collision with root package name */
            public static final C0001b f28002f = new C0001b(-2, null);

            /* renamed from: g, reason: collision with root package name */
            public static int f28003g = 0;

            /* renamed from: h, reason: collision with root package name */
            public static int f28004h = 1;

            static {
                if (15 % 2 == 0) {
                    int i10 = 53 / 0;
                }
            }

            public final boolean equals(Object obj) {
                int i10 = f28004h;
                int i11 = ((i10 ^ 65) + ((i10 & 65) << 1)) % 128;
                f28003g = i11;
                if (this == obj) {
                    f28003g = (((i10 | 85) << 1) - (i10 ^ 85)) % 128;
                    return true;
                }
                if (obj instanceof C0001b) {
                    return true;
                }
                f28004h = ((i11 ^ 75) + ((i11 & 75) << 1)) % 128;
                return false;
            }

            public final int hashCode() {
                int i10 = f28004h;
                int i11 = (i10 ^ 29) + ((i10 & 29) << 1);
                f28003g = i11 % 128;
                if (i11 % 2 != 0) {
                    throw null;
                }
                f28003g = ((i10 ^ 117) + ((i10 & 117) << 1)) % 128;
                return 988138177;
            }

            public final String toString() {
                int i10 = f28003g;
                int i11 = (i10 & 81) + (i10 | 81);
                f28004h = i11 % 128;
                if (i11 % 2 != 0) {
                    return "component5";
                }
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\n\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b$c;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b;"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class c extends b {

            /* renamed from: f, reason: collision with root package name */
            public static final c f28005f = new c(-3, null);

            /* renamed from: g, reason: collision with root package name */
            public static int f28006g = 0;

            /* renamed from: h, reason: collision with root package name */
            public static int f28007h = 1;

            public final boolean equals(Object obj) {
                int i10 = f28007h;
                int i11 = (i10 + 33) % 128;
                f28006g = i11;
                if (this == obj) {
                    int i12 = i11 + 115;
                    f28007h = i12 % 128;
                    if (i12 % 2 != 0) {
                        return true;
                    }
                    throw null;
                }
                if (obj instanceof c) {
                    return true;
                }
                f28006g = ((i10 & 103) + (i10 | 103)) % 128;
                return false;
            }

            public final int hashCode() {
                int i10 = f28006g;
                int i11 = (((i10 | 73) << 1) - (i10 ^ 73)) % 128;
                f28007h = i11;
                int i12 = i11 + 51;
                f28006g = i12 % 128;
                if (i12 % 2 != 0) {
                    int i13 = 42 / 0;
                }
                return 988138178;
            }

            public final String toString() {
                int i10 = (f28007h + 49) % 128;
                f28006g = i10;
                int i11 = (i10 ^ 39) + ((i10 & 39) << 1);
                f28007h = i11 % 128;
                if (i11 % 2 != 0) {
                    return "setPivotYN16904";
                }
                throw null;
            }
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bÆ\n\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b$d;", "Lcom/fingerprintjs/android/fpjs_pro_internal/component2$b;"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class d extends b {

            /* renamed from: f, reason: collision with root package name */
            public static final d f28008f = new d(-4, null);

            /* renamed from: g, reason: collision with root package name */
            public static int f28009g = 0;

            /* renamed from: h, reason: collision with root package name */
            public static int f28010h = 1;

            public final boolean equals(Object obj) {
                int i10 = f28010h;
                int i11 = ((i10 ^ 67) + ((i10 & 67) << 1)) % 128;
                f28009g = i11;
                if (this == obj) {
                    f28010h = (i11 + 75) % 128;
                    return true;
                }
                if (obj instanceof d) {
                    f28009g = (i10 + 99) % 128;
                    return true;
                }
                int i12 = (i11 ^ 29) + ((i11 & 29) << 1);
                f28010h = i12 % 128;
                boolean z5 = i12 % 2 == 0;
                f28010h = ((i11 ^ 37) + ((i11 & 37) << 1)) % 128;
                return z5;
            }

            public final int hashCode() {
                int i10 = f28009g + 113;
                f28010h = i10 % 128;
                if (i10 % 2 != 0) {
                    return 988138179;
                }
                throw null;
            }

            public final String toString() {
                System.identityHashCode(this);
                System.identityHashCode(this);
                int i10 = f28009g;
                int i11 = ((i10 | 51) << 1) - (i10 ^ 51);
                f28010h = i11 % 128;
                if (i11 % 2 != 0) {
                    return "vD14832N6715";
                }
                throw null;
            }
        }

        public b(int i10, DefaultConstructorMarker defaultConstructorMarker) {
            super(i10, null);
            this.f27998e = i10;
        }

        @Override // com.fingerprintjs.android.fpjs_pro_internal.component2
        /* renamed from: a, reason: from getter */
        public final int getF27998e() {
            return this.f27998e;
        }
    }

    public component2(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this.f27994a = i10;
    }

    public static int setPivotYN16904() {
        int i10 = f27992c;
        int i11 = i10 % 8987373;
        f27992c = i10 + 1;
        if (i11 != 0) {
            return f27993d;
        }
        int i12 = (int) Runtime.getRuntime().totalMemory();
        f27993d = i12;
        return i12;
    }

    /* renamed from: a */
    public int getF27998e() {
        int i10 = f27991b + 83;
        int i11 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        int i12 = i11 + 57;
        f27991b = i12 % 128;
        if (i12 % 2 != 0) {
            return this.f27994a;
        }
        throw null;
    }
}
