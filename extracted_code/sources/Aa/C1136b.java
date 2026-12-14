package aa;

import A.B;
import A0.Q;
import P.X;
import P.Y;
import W9.f;
import d1.M;
import i1.InterfaceC3644G;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import t0.InterfaceC4837r;

/* renamed from: aa.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1136b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4837r f19864a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f19865b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f19866c;

    /* renamed from: d, reason: collision with root package name */
    public final M f19867d;

    /* renamed from: e, reason: collision with root package name */
    public final C4557b f19868e;

    /* renamed from: f, reason: collision with root package name */
    public final Function2 f19869f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC3644G f19870g;

    /* renamed from: h, reason: collision with root package name */
    public final Y f19871h;

    /* renamed from: i, reason: collision with root package name */
    public final X f19872i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f19873j;

    /* renamed from: k, reason: collision with root package name */
    public final int f19874k;

    /* renamed from: l, reason: collision with root package name */
    public final int f19875l;
    public final Q m;
    public final f n;

    public C1136b(InterfaceC4837r modifier, boolean z5, boolean z6, M m, C4557b c4557b, Function2 function2, InterfaceC3644G visualTransformation, Y keyboardOptions, X keyboardActions, boolean z10, int i10, int i11, Q q5, f fVar) {
        Intrinsics.d(modifier, "modifier");
        Intrinsics.d(visualTransformation, "visualTransformation");
        Intrinsics.d(keyboardOptions, "keyboardOptions");
        Intrinsics.d(keyboardActions, "keyboardActions");
        this.f19864a = modifier;
        this.f19865b = z5;
        this.f19866c = z6;
        this.f19867d = m;
        this.f19868e = c4557b;
        this.f19869f = function2;
        this.f19870g = visualTransformation;
        this.f19871h = keyboardOptions;
        this.f19872i = keyboardActions;
        this.f19873j = z10;
        this.f19874k = i10;
        this.f19875l = i11;
        this.m = q5;
        this.n = fVar;
    }

    public static C1136b a(C1136b c1136b, InterfaceC4837r interfaceC4837r, M m, InterfaceC3644G interfaceC3644G, Y y6, int i10) {
        InterfaceC4837r modifier = (i10 & 1) != 0 ? c1136b.f19864a : interfaceC4837r;
        boolean z5 = (i10 & 2) != 0 ? c1136b.f19865b : false;
        boolean z6 = (i10 & 4) != 0 ? c1136b.f19866c : true;
        M m6 = (i10 & 8) != 0 ? c1136b.f19867d : m;
        C4557b c4557b = c1136b.f19868e;
        Function2 function2 = (i10 & 32) != 0 ? c1136b.f19869f : null;
        InterfaceC3644G visualTransformation = (i10 & 64) != 0 ? c1136b.f19870g : interfaceC3644G;
        Y keyboardOptions = (i10 & 128) != 0 ? c1136b.f19871h : y6;
        X keyboardActions = c1136b.f19872i;
        boolean z10 = (i10 & 512) != 0 ? c1136b.f19873j : false;
        int i11 = (i10 & 1024) != 0 ? c1136b.f19874k : 2;
        int i12 = (i10 & 2048) != 0 ? c1136b.f19875l : 1;
        c1136b.getClass();
        Q q5 = c1136b.m;
        f fVar = c1136b.n;
        c1136b.getClass();
        Intrinsics.d(modifier, "modifier");
        Intrinsics.d(visualTransformation, "visualTransformation");
        Intrinsics.d(keyboardOptions, "keyboardOptions");
        Intrinsics.d(keyboardActions, "keyboardActions");
        return new C1136b(modifier, z5, z6, m6, c4557b, function2, visualTransformation, keyboardOptions, keyboardActions, z10, i11, i12, q5, fVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136b)) {
            return false;
        }
        C1136b c1136b = (C1136b) obj;
        return Intrinsics.areEqual(this.f19864a, c1136b.f19864a) && this.f19865b == c1136b.f19865b && this.f19866c == c1136b.f19866c && Intrinsics.areEqual(this.f19867d, c1136b.f19867d) && Intrinsics.areEqual(this.f19868e, c1136b.f19868e) && Intrinsics.areEqual(this.f19869f, c1136b.f19869f) && Intrinsics.areEqual(this.f19870g, c1136b.f19870g) && Intrinsics.areEqual(this.f19871h, c1136b.f19871h) && Intrinsics.areEqual(this.f19872i, c1136b.f19872i) && this.f19873j == c1136b.f19873j && this.f19874k == c1136b.f19874k && this.f19875l == c1136b.f19875l && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.m, c1136b.m) && Intrinsics.areEqual(this.n, c1136b.n);
    }

    public final int hashCode() {
        int h6 = B.h(B.h(this.f19864a.hashCode() * 31, 31, this.f19865b), 31, this.f19866c);
        M m = this.f19867d;
        int hashCode = (this.f19868e.hashCode() + ((h6 + (m == null ? 0 : m.hashCode())) * 31)) * 31;
        Function2 function2 = this.f19869f;
        int hashCode2 = this.f19871h.hashCode() + ((this.f19870g.hashCode() + ((hashCode + (function2 == null ? 0 : function2.hashCode())) * 31)) * 31);
        this.f19872i.getClass();
        int e10 = B.e(this.f19875l, B.e(this.f19874k, B.h(hashCode2 * 961, 31, this.f19873j), 31), 961);
        Q q5 = this.m;
        return this.n.hashCode() + ((e10 + (q5 != null ? q5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InputFieldViewStyle(modifier=");
        sb2.append(this.f19864a);
        sb2.append(", enabled=");
        sb2.append(this.f19865b);
        sb2.append(", readOnly=");
        sb2.append(this.f19866c);
        sb2.append(", textStyle=");
        sb2.append(this.f19867d);
        sb2.append(", label=");
        sb2.append(this.f19868e);
        sb2.append(", placeholder=");
        sb2.append(this.f19869f);
        sb2.append(", visualTransformation=");
        sb2.append(this.f19870g);
        sb2.append(", keyboardOptions=");
        sb2.append(this.f19871h);
        sb2.append(", keyboardActions=");
        sb2.append(this.f19872i);
        sb2.append(", singleLine=");
        sb2.append(this.f19873j);
        sb2.append(", maxLines=");
        B.w(sb2, this.f19874k, ", minLines=", this.f19875l, ", interactionSource=null, borderShape=");
        sb2.append(this.m);
        sb2.append(", colors=");
        sb2.append(this.n);
        sb2.append(")");
        return sb2.toString();
    }
}
