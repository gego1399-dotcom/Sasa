package jk;

import Rj.InterfaceC0850f;
import com.google.android.recaptcha.internal.I7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* renamed from: jk.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C3994w extends kotlin.jvm.internal.h implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C3994w f50263a = new C3994w(1);

    @Override // kotlin.jvm.internal.AbstractC4081c, Rj.InterfaceC0847c
    public final String getName() {
        return "getDefaultReportLevelForAnnotation";
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0850f getOwner() {
        return kotlin.jvm.internal.w.f50902a.c("compiler.common.jvm", AbstractC3992u.class);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final String getSignature() {
        return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C5432c p02 = (C5432c) obj;
        Intrinsics.d(p02, "p0");
        C5432c c5432c = AbstractC3992u.f50255a;
        InterfaceC3963E.f50188E0.getClass();
        I7 configuredReportLevels = C3962D.f50187b;
        kotlin.i iVar = new kotlin.i(1, 7, 20);
        Intrinsics.d(configuredReportLevels, "configuredReportLevels");
        EnumC3964F enumC3964F = (EnumC3964F) ((Pk.j) configuredReportLevels.f31783b).invoke(p02);
        if (enumC3964F != null) {
            return enumC3964F;
        }
        I7 i72 = AbstractC3992u.f50257c;
        i72.getClass();
        C3993v c3993v = (C3993v) ((Pk.j) i72.f31783b).invoke(p02);
        if (c3993v == null) {
            return EnumC3964F.IGNORE;
        }
        kotlin.i iVar2 = c3993v.f50261b;
        return (iVar2 == null || iVar2.f50866d - iVar.f50866d > 0) ? c3993v.f50260a : c3993v.f50262c;
    }
}
