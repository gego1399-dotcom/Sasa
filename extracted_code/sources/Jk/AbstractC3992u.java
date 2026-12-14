package jk;

import com.google.android.recaptcha.internal.I7;
import kotlin.Pair;
import zk.C5432c;

/* renamed from: jk.u, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3992u {

    /* renamed from: a, reason: collision with root package name */
    public static final C5432c f50255a;

    /* renamed from: b, reason: collision with root package name */
    public static final C5432c[] f50256b;

    /* renamed from: c, reason: collision with root package name */
    public static final I7 f50257c;

    /* renamed from: d, reason: collision with root package name */
    public static final C3993v f50258d;

    static {
        C5432c c5432c = new C5432c("org.jspecify.nullness");
        C5432c c5432c2 = new C5432c("org.jspecify.annotations");
        f50255a = c5432c2;
        C5432c c5432c3 = new C5432c("io.reactivex.rxjava3.annotations");
        C5432c c5432c4 = new C5432c("org.checkerframework.checker.nullness.compatqual");
        String b7 = c5432c3.b();
        f50256b = new C5432c[]{new C5432c(b7.concat(".Nullable")), new C5432c(b7.concat(".NonNull"))};
        C5432c c5432c5 = new C5432c("org.jetbrains.annotations");
        C3993v c3993v = C3993v.f50259d;
        Pair pair = new Pair(c5432c5, c3993v);
        Pair pair2 = new Pair(new C5432c("androidx.annotation"), c3993v);
        Pair pair3 = new Pair(new C5432c("android.support.annotation"), c3993v);
        Pair pair4 = new Pair(new C5432c("android.annotation"), c3993v);
        Pair pair5 = new Pair(new C5432c("com.android.annotations"), c3993v);
        Pair pair6 = new Pair(new C5432c("org.eclipse.jdt.annotation"), c3993v);
        Pair pair7 = new Pair(new C5432c("org.checkerframework.checker.nullness.qual"), c3993v);
        Pair pair8 = new Pair(c5432c4, c3993v);
        Pair pair9 = new Pair(new C5432c("javax.annotation"), c3993v);
        Pair pair10 = new Pair(new C5432c("edu.umd.cs.findbugs.annotations"), c3993v);
        Pair pair11 = new Pair(new C5432c("io.reactivex.annotations"), c3993v);
        C5432c c5432c6 = new C5432c("androidx.annotation.RecentlyNullable");
        EnumC3964F enumC3964F = EnumC3964F.WARN;
        Pair pair12 = new Pair(c5432c6, new C3993v(enumC3964F, 4));
        Pair pair13 = new Pair(new C5432c("androidx.annotation.RecentlyNonNull"), new C3993v(enumC3964F, 4));
        Pair pair14 = new Pair(new C5432c("lombok"), c3993v);
        kotlin.i iVar = new kotlin.i(1, 9, 0);
        EnumC3964F enumC3964F2 = EnumC3964F.STRICT;
        f50257c = new I7(kotlin.collections.y.q(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, new Pair(c5432c, new C3993v(enumC3964F, iVar, enumC3964F2)), new Pair(c5432c2, new C3993v(enumC3964F, new kotlin.i(1, 9, 0), enumC3964F2)), new Pair(c5432c3, new C3993v(enumC3964F, new kotlin.i(1, 8, 0), enumC3964F2))));
        f50258d = new C3993v(enumC3964F, 4);
    }
}
