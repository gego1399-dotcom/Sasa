package nk;

import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: nk.C, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4438C extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4438C f53203c = new C4438C(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        gk.z it = (gk.z) obj;
        Intrinsics.d(it, "it");
        return Boolean.valueOf(Modifier.isStatic(it.b().getModifiers()));
    }
}
