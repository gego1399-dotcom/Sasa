package com.shakebugs.shake.internal;

import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.shakebugs.shake.internal.domain.models.Attachment;
import java.io.File;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class E0 extends kotlin.jvm.internal.i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40071a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E0(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, i11, cls, obj, str, str2);
        this.f40071a = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f40071a) {
            case 0:
                Pair p02 = (Pair) obj;
                Intrinsics.d(p02, "p0");
                ((C2748i) this.receiver).a(p02);
                break;
            case 1:
                Pair p03 = (Pair) obj;
                Intrinsics.d(p03, "p0");
                ((C2748i) this.receiver).a(p03);
                break;
            case 2:
                Pair p04 = (Pair) obj;
                Intrinsics.d(p04, "p0");
                ((C2748i) this.receiver).a(p04);
                break;
            case 3:
                Pair p05 = (Pair) obj;
                Intrinsics.d(p05, "p0");
                ((C2748i) this.receiver).a(p05);
                break;
            case 4:
                Pair p06 = (Pair) obj;
                Intrinsics.d(p06, "p0");
                ((C2748i) this.receiver).a(p06);
                break;
            case 5:
                Pair p07 = (Pair) obj;
                Intrinsics.d(p07, "p0");
                ((C2748i) this.receiver).a(p07);
                break;
            case 6:
                Pair p08 = (Pair) obj;
                Intrinsics.d(p08, "p0");
                ((C2748i) this.receiver).a(p08);
                break;
            case 7:
                File p09 = (File) obj;
                Intrinsics.d(p09, "p0");
                ((C2748i) this.receiver).a(p09);
                break;
            case 8:
                String p010 = (String) obj;
                Intrinsics.d(p010, "p0");
                ((C2749i0) this.receiver).b(p010);
                break;
            case 9:
                ((k9) this.receiver).a((Attachment) obj);
                break;
            case 10:
                ((k9) this.receiver).a((Integer) obj);
                break;
            case 11:
                j8 p011 = (j8) obj;
                Intrinsics.d(p011, "p0");
                ((t4) this.receiver).a(p011);
                break;
            case 12:
                String p012 = (String) obj;
                Intrinsics.d(p012, "p0");
                ((t4) this.receiver).a(p012);
                break;
            case 13:
                ((t4) this.receiver).b(((Boolean) obj).booleanValue());
                break;
            case 14:
                ((t4) this.receiver).a(((Boolean) obj).booleanValue());
                break;
            case 15:
                j8 p013 = (j8) obj;
                Intrinsics.d(p013, "p0");
                ((y2) this.receiver).a(p013);
                break;
            case 16:
                ((y2) this.receiver).b(((Boolean) obj).booleanValue());
                break;
            case 17:
                String p014 = (String) obj;
                Intrinsics.d(p014, "p0");
                ((y2) this.receiver).a(p014);
                break;
            case 18:
                ((y2) this.receiver).a(((Boolean) obj).booleanValue());
                break;
            case 19:
                ((y2) this.receiver).c(((Boolean) obj).booleanValue());
                break;
            case 20:
                ((y4) this.receiver).g(((Boolean) obj).booleanValue());
                break;
            case 21:
                ((y4) this.receiver).f(((Boolean) obj).booleanValue());
                break;
            case 22:
                ((y4) this.receiver).h(((Boolean) obj).booleanValue());
                break;
            case 23:
                ((y4) this.receiver).a(((Boolean) obj).booleanValue());
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                ((y4) this.receiver).d(((Boolean) obj).booleanValue());
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                j8 p015 = (j8) obj;
                Intrinsics.d(p015, "p0");
                ((y4) this.receiver).a(p015);
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                ((y4) this.receiver).e(((Boolean) obj).booleanValue());
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                Attachment p016 = (Attachment) obj;
                Intrinsics.d(p016, "p0");
                ((y4) this.receiver).c(p016);
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                Attachment p017 = (Attachment) obj;
                Intrinsics.d(p017, "p0");
                ((y4) this.receiver).a(p017);
                break;
            default:
                Attachment p018 = (Attachment) obj;
                Intrinsics.d(p018, "p0");
                ((y4) this.receiver).b(p018);
                break;
        }
        return Unit.INSTANCE;
    }
}
