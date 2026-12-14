package fk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import o2.C4479d;
import zk.C5431b;

/* renamed from: fk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3318b {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f44779a;

    public /* synthetic */ C3318b(ClassLoader classLoader) {
        this.f44779a = classLoader;
    }

    public C4479d a(C5431b classId, yk.f jvmMetadataVersion) {
        c p10;
        Intrinsics.d(classId, "classId");
        Intrinsics.d(jvmMetadataVersion, "jvmMetadataVersion");
        String j12 = p.j1(classId.h().b(), '.', '$');
        if (!classId.g().d()) {
            j12 = classId.g() + '.' + j12;
        }
        Class P5 = com.bumptech.glide.c.P(j12, this.f44779a);
        if (P5 == null || (p10 = com.bumptech.glide.d.p(P5)) == null) {
            return null;
        }
        return new C4479d(13, p10);
    }
}
