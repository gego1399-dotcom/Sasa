package yl;

import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: yl.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5358d {

    /* renamed from: a, reason: collision with root package name */
    public static final int f58606a;

    static {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            m66constructorimpl = Result.m66constructorimpl(property != null ? kotlin.text.p.o1(property) : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Integer num = (Integer) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
        f58606a = num != null ? num.intValue() : 2097152;
    }
}
