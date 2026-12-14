package jk;

import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class x {

    /* renamed from: c, reason: collision with root package name */
    public static final x f50264c;

    /* renamed from: a, reason: collision with root package name */
    public final z f50265a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f50266b;

    static {
        C5432c c5432c = AbstractC3992u.f50255a;
        kotlin.i configuredKotlinVersion = kotlin.i.f50862e;
        Intrinsics.d(configuredKotlinVersion, "configuredKotlinVersion");
        C3993v c3993v = AbstractC3992u.f50258d;
        kotlin.i iVar = c3993v.f50261b;
        EnumC3964F globalReportLevel = (iVar == null || iVar.f50866d - configuredKotlinVersion.f50866d > 0) ? c3993v.f50260a : c3993v.f50262c;
        Intrinsics.d(globalReportLevel, "globalReportLevel");
        z zVar = new z(globalReportLevel, globalReportLevel == EnumC3964F.WARN ? null : globalReportLevel);
        C3994w c3994w = C3994w.f50263a;
        f50264c = new x(zVar);
    }

    public x(z zVar) {
        C3994w c3994w = C3994w.f50263a;
        this.f50265a = zVar;
        this.f50266b = zVar.f50272e || c3994w.invoke(AbstractC3992u.f50255a) == EnumC3964F.IGNORE;
    }

    public final String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f50265a + ", getReportLevelForAnnotation=" + C3994w.f50263a + ')';
    }
}
