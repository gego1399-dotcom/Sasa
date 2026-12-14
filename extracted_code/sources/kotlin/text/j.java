package kotlin.text;

import java.io.Serializable;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class j implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final String f50950a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50951b;

    public j(String str, int i10) {
        this.f50950a = str;
        this.f50951b = i10;
    }

    private final Object readResolve() {
        Pattern compile = Pattern.compile(this.f50950a, this.f50951b);
        Intrinsics.c(compile, "compile(...)");
        return new Regex(compile);
    }
}
