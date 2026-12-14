package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.Error;
import dl.C3056n;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/Error;", "p0", "", "vD14832N6715", "(Lcom/fingerprintjs/android/fpjs_pro/Error;)V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class Y2 extends Lambda implements Function1<Error, Unit> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f27862c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3056n f27863d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y2(AtomicBoolean atomicBoolean, C3056n c3056n) {
        super(1);
        this.f27862c = atomicBoolean;
        this.f27863d = c3056n;
    }

    public static /* synthetic */ Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i12;
        int i17 = ~(i16 | i11);
        int i18 = ~i11;
        int i19 = i17 | (~(i18 | i12 | i10));
        int i20 = ~(i16 | i18);
        int i21 = (~i10) | i18;
        int i22 = i20 | (~i21);
        int i23 = ~(i21 | i12);
        int i24 = (1629880320 * i14) + ((-1928462336) * i13) + (742522880 * i15) + ((-1493335646) * i23) + ((-1308296004) * i22) + (1493335646 * i19) + ((-750812765) * i11) + ((i12 * (-750812765)) - 1471086592);
        int j10 = Re.j.j(i14, 2040842291, ((-1261570137) * i13) + i12 + i11 + i15);
        if (Re.j.k(j10, 1741225984, (i14 * (-121732677)) + (i13 * (-1046847217)) + (i15 * 1408202841) + (i23 * 338) + (i22 * (-676)) + (i19 * (-338)) + (i11 * 1408203179) + ((i12 * 1408203179) - 1033136887), 838795264, (2096168960 * j10) + i24) != 1) {
            a(new Object[]{(Y2) objArr[0], (Error) objArr[1]}, C1965k1.D8871(), -1354050114, 1354050115, C1965k1.D8871(), C1965k1.D8871(), C1965k1.D8871());
            return Unit.INSTANCE;
        }
        Y2 y22 = (Y2) objArr[0];
        Error error = (Error) objArr[1];
        if (!y22.f27862c.compareAndSet(false, true)) {
            return null;
        }
        C3056n c3056n = y22.f27863d;
        Result.Companion companion = Result.INSTANCE;
        c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(new com.fingerprintjs.android.fpjs_pro.h(error))));
        return null;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Error error) {
        return a(new Object[]{this, error}, C1965k1.D8871(), 1226055053, -1226055053, C1965k1.D8871(), C1965k1.D8871(), C1965k1.D8871());
    }
}
