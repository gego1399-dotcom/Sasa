package dl;

import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: dl.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3072y {
    public static final Object a(Object obj) {
        if (!(obj instanceof C3070w)) {
            return Result.m66constructorimpl(obj);
        }
        Result.Companion companion = Result.INSTANCE;
        return Result.m66constructorimpl(ResultKt.createFailure(((C3070w) obj).f43043a));
    }
}
