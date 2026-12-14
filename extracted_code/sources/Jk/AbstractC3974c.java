package jk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import rk.C4736h;
import rk.EnumC4735g;
import zk.C5432c;

/* renamed from: jk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3974c {

    /* renamed from: a, reason: collision with root package name */
    public static final C5432c f50224a = new C5432c("javax.annotation.meta.TypeQualifierNickname");

    /* renamed from: b, reason: collision with root package name */
    public static final C5432c f50225b = new C5432c("javax.annotation.meta.TypeQualifier");

    /* renamed from: c, reason: collision with root package name */
    public static final C5432c f50226c = new C5432c("javax.annotation.meta.TypeQualifierDefault");

    /* renamed from: d, reason: collision with root package name */
    public static final C5432c f50227d = new C5432c("kotlin.annotations.jvm.UnderMigration");

    /* renamed from: e, reason: collision with root package name */
    public static final Object f50228e;

    /* renamed from: f, reason: collision with root package name */
    public static final LinkedHashMap f50229f;

    /* renamed from: g, reason: collision with root package name */
    public static final Set f50230g;

    static {
        EnumC3973b enumC3973b = EnumC3973b.TYPE_PARAMETER_BOUNDS;
        EnumC3973b enumC3973b2 = EnumC3973b.TYPE_USE;
        EnumC3973b enumC3973b3 = EnumC3973b.FIELD;
        EnumC3973b enumC3973b4 = EnumC3973b.METHOD_RETURN_TYPE;
        EnumC3973b enumC3973b5 = EnumC3973b.VALUE_PARAMETER;
        List listOf = CollectionsKt.listOf(enumC3973b3, enumC3973b4, enumC3973b5, enumC3973b, enumC3973b2);
        C5432c c5432c = AbstractC3961C.f50174c;
        EnumC4735g enumC4735g = EnumC4735g.f54656c;
        List list = listOf;
        Map q5 = kotlin.collections.y.q(new Pair(c5432c, new C3989r(new C4736h(enumC4735g), list, false)), new Pair(AbstractC3961C.f50177f, new C3989r(new C4736h(enumC4735g), list, false)));
        f50228e = q5;
        f50229f = kotlin.collections.y.t(kotlin.collections.y.q(new Pair(new C5432c("javax.annotation.ParametersAreNullableByDefault"), new C3989r(new C4736h(EnumC4735g.f54655b), kotlin.collections.o.h(enumC3973b5))), new Pair(new C5432c("javax.annotation.ParametersAreNonnullByDefault"), new C3989r(new C4736h(enumC4735g), kotlin.collections.o.h(enumC3973b5)))), q5);
        f50230g = ArraysKt.o0(new C5432c[]{AbstractC3961C.f50179h, AbstractC3961C.f50180i});
    }
}
