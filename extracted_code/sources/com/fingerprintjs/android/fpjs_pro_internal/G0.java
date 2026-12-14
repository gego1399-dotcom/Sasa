package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/text/MatchResult$Destructured;", "p0", "Lcom/fingerprintjs/android/fpjs_pro_internal/I0;", "a", "(Lkotlin/text/MatchResult$Destructured;)Lcom/fingerprintjs/android/fpjs_pro_internal/I0;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class G0 extends Lambda implements Function1<MatchResult.Destructured, I0> {

    /* renamed from: c, reason: collision with root package name */
    public static final G0 f27153c = new G0(1);

    static {
        if (AbstractC1704b.d(1, -18, 1, 2) != 0) {
            throw null;
        }
    }

    public G0() {
        super(1);
    }

    public final I0 a(MatchResult.Destructured destructured) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(new I0(destructured.getMatch().getGroupValues().get(1), destructured.getMatch().getGroupValues().get(2)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        return (I0) component13.vD14832N6715(bk.component5(m66constructorimpl), null);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ I0 invoke(MatchResult.Destructured destructured) {
        I0 a2 = a(destructured);
        int identityHashCode = System.identityHashCode(this);
        int i10 = ~identityHashCode;
        int i11 = (~((i10 & 1892032060) | (1892032060 ^ i10))) | (-1912585917);
        int i12 = ((-1078069297) & identityHashCode) | ((-1078069297) ^ identityHashCode);
        int i13 = (-1036111245) - (~(-(-((i11 | (~i12)) * (-502)))));
        int i14 = ~identityHashCode;
        int i15 = (i14 & 1892032060) | (1892032060 ^ i14);
        int i16 = ~((i15 & (-1098623153)) | (i15 ^ (-1098623153)));
        int i17 = ~i12;
        int i18 = ((i16 & i17) | (i16 ^ i17)) * 502;
        int i19 = (i13 ^ i18) + ((i18 & i13) << 1);
        int identityHashCode2 = System.identityHashCode(this);
        int i20 = ~identityHashCode2;
        int i21 = -(-(((~((i20 & (-948274494)) | ((-948274494) ^ i20))) | 8683836) * (-241)));
        int i22 = ((1660024755 ^ i21) + ((i21 & 1660024755) << 1)) - 1692352926;
        int i23 = ~identityHashCode2;
        int i24 = (i23 & (-948274494)) | ((-948274494) ^ i23);
        int i25 = ~((i24 & (-980633154)) | (i24 ^ (-980633154)));
        int i26 = ((i25 & (-989316990)) | ((-989316990) ^ i25)) * 241;
        if (i19 <= (i22 & i26) + (i26 | i22)) {
            int i27 = 77 / 0;
        }
        return a2;
    }
}
