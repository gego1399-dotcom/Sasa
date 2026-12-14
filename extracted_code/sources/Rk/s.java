package Rk;

import Qk.AbstractC0722c;
import Qk.C0735p;
import Qk.O;
import Qk.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final q f14609a;

    /* renamed from: b, reason: collision with root package name */
    public static final o f14610b;

    /* renamed from: c, reason: collision with root package name */
    public static final r f14611c;

    /* renamed from: d, reason: collision with root package name */
    public static final p f14612d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ s[] f14613e;

    static {
        q qVar = new q();
        f14609a = qVar;
        o oVar = new o();
        f14610b = oVar;
        r rVar = new r();
        f14611c = rVar;
        p pVar = new p();
        f14612d = pVar;
        f14613e = new s[]{qVar, oVar, rVar, pVar};
    }

    public static s b(e0 e0Var) {
        Intrinsics.d(e0Var, "<this>");
        if (e0Var.y()) {
            return f14610b;
        }
        if (e0Var instanceof C0735p) {
        }
        return AbstractC0722c.g(g.l(false, null, 24), AbstractC0722c.l(e0Var), O.f12997b) ? f14612d : f14611c;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f14613e.clone();
    }

    public abstract s a(e0 e0Var);
}
