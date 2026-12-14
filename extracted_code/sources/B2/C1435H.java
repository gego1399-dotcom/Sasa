package b2;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: b2.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1435H extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1435H f22661c = new C1435H(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        File it = (File) obj;
        Intrinsics.d(it, "it");
        String absolutePath = it.getCanonicalFile().getAbsolutePath();
        Intrinsics.c(absolutePath, "file.canonicalFile.absolutePath");
        return new j0(absolutePath);
    }
}
