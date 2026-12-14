package com.google.android.recaptcha.internal;

import kotlin.jvm.functions.Function1;

/* renamed from: com.google.android.recaptcha.internal.v2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2564v2 implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C2564v2 f32689b = new C2564v2(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C2564v2 f32690c = new C2564v2(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32691a;

    public /* synthetic */ C2564v2(int i10) {
        this.f32691a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f32691a) {
            case 0:
                EnumC2456j1 enumC2456j1 = (EnumC2456j1) obj;
                String e10 = AbstractC2550t6.e(enumC2456j1);
                String str = "REAL";
                switch (enumC2456j1.ordinal()) {
                    case 1:
                        str = "INTEGER PRIMARY KEY AUTOINCREMENT";
                        break;
                    case 2:
                        str = "BLOB";
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 17:
                        str = "INTEGER";
                        break;
                    case 9:
                    case 10:
                    case 15:
                    case 16:
                        break;
                    default:
                        str = "COLUMN_UNSPECIFIED";
                        break;
                }
                return Rh.C.u(new StringBuilder(str.length() + e10.length() + 1), e10, " ", str);
            default:
                int i10 = C2486m4.f32507a;
                return String.valueOf(((C2495n4) obj).f32544c);
        }
    }
}
