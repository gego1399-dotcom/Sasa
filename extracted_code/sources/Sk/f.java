package Sk;

import Jk.o;
import Qk.AbstractC0744z;
import Qk.F;
import Qk.M;
import Qk.Q;
import Qk.e0;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f extends F {

    /* renamed from: b, reason: collision with root package name */
    public final Q f15114b;

    /* renamed from: c, reason: collision with root package name */
    public final e f15115c;

    /* renamed from: d, reason: collision with root package name */
    public final h f15116d;

    /* renamed from: e, reason: collision with root package name */
    public final List f15117e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15118f;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f15119g;

    /* renamed from: h, reason: collision with root package name */
    public final String f15120h;

    public f(Q q5, e eVar, h kind, List arguments, boolean z5, String... formatParams) {
        Intrinsics.d(kind, "kind");
        Intrinsics.d(arguments, "arguments");
        Intrinsics.d(formatParams, "formatParams");
        this.f15114b = q5;
        this.f15115c = eVar;
        this.f15116d = kind;
        this.f15117e = arguments;
        this.f15118f = z5;
        this.f15119g = formatParams;
        String str = kind.f15151a;
        Object[] copyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f15120h = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
    }

    @Override // Qk.e0
    /* renamed from: D */
    public final e0 z(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // Qk.F, Qk.e0
    public final e0 E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return this;
    }

    @Override // Qk.F
    /* renamed from: F */
    public final F B(boolean z5) {
        String[] strArr = this.f15119g;
        return new f(this.f15114b, this.f15115c, this.f15116d, this.f15117e, z5, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return this;
    }

    @Override // Qk.AbstractC0744z
    public final o n0() {
        return this.f15115c;
    }

    @Override // Qk.AbstractC0744z
    public final List t() {
        return this.f15117e;
    }

    @Override // Qk.AbstractC0744z
    public final M w() {
        M.f12994b.getClass();
        return M.f12995c;
    }

    @Override // Qk.AbstractC0744z
    public final Q x() {
        return this.f15114b;
    }

    @Override // Qk.AbstractC0744z
    public final boolean y() {
        return this.f15118f;
    }

    @Override // Qk.AbstractC0744z
    public final AbstractC0744z z(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
