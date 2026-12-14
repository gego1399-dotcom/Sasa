package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/text/MatchResult;", "p0", "Lkotlin/text/MatchResult$Destructured;", "a", "(Lkotlin/text/MatchResult;)Lkotlin/text/MatchResult$Destructured;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class F0 extends Lambda implements Function1<MatchResult, MatchResult.Destructured> {

    /* renamed from: c, reason: collision with root package name */
    public static final F0 f27144c = new F0(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f27145d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27146e = 1;

    static {
        if (81 % 2 == 0) {
            throw null;
        }
    }

    public F0() {
        super(1);
    }

    public final MatchResult.Destructured a(MatchResult matchResult) {
        int i10 = f27145d;
        f27146e = ((i10 & 59) + (i10 | 59)) % 128;
        MatchResult.Destructured destructured = matchResult.getDestructured();
        int i11 = f27146e;
        f27145d = (((i11 | 113) << 1) - (i11 ^ 113)) % 128;
        return destructured;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ MatchResult.Destructured invoke(MatchResult matchResult) {
        J3.setPivotYN16904();
        System.identityHashCode(this);
        MatchResult.Destructured a2 = a(matchResult);
        f27146e = (f27145d + 33) % 128;
        return a2;
    }
}
