package fa;

import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.Regex;

/* renamed from: fa.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3287b {

    /* renamed from: a, reason: collision with root package name */
    public static final Regex f44643a = new Regex("%(?:\\d+\\$)?d");

    /* JADX WARN: Multi-variable type inference failed */
    public static final String a(int i10, String str) {
        String str2;
        try {
            Result.Companion companion = Result.INSTANCE;
            str2 = Result.m66constructorimpl(String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            str2 = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (!Result.m72isFailureimpl(str2)) {
            str = str2;
        }
        return str;
    }
}
