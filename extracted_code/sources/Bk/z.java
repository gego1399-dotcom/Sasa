package Bk;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class z implements v {

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f2143W;

    /* renamed from: A, reason: collision with root package name */
    public final x f2144A;

    /* renamed from: B, reason: collision with root package name */
    public final x f2145B;

    /* renamed from: C, reason: collision with root package name */
    public final x f2146C;

    /* renamed from: D, reason: collision with root package name */
    public final x f2147D;

    /* renamed from: E, reason: collision with root package name */
    public final x f2148E;

    /* renamed from: F, reason: collision with root package name */
    public final x f2149F;

    /* renamed from: G, reason: collision with root package name */
    public final x f2150G;

    /* renamed from: H, reason: collision with root package name */
    public final x f2151H;

    /* renamed from: I, reason: collision with root package name */
    public final x f2152I;

    /* renamed from: J, reason: collision with root package name */
    public final x f2153J;

    /* renamed from: K, reason: collision with root package name */
    public final x f2154K;

    /* renamed from: L, reason: collision with root package name */
    public final x f2155L;

    /* renamed from: M, reason: collision with root package name */
    public final x f2156M;

    /* renamed from: N, reason: collision with root package name */
    public final x f2157N;

    /* renamed from: O, reason: collision with root package name */
    public final x f2158O;

    /* renamed from: P, reason: collision with root package name */
    public final x f2159P;

    /* renamed from: Q, reason: collision with root package name */
    public final x f2160Q;

    /* renamed from: R, reason: collision with root package name */
    public final x f2161R;

    /* renamed from: S, reason: collision with root package name */
    public final x f2162S;

    /* renamed from: T, reason: collision with root package name */
    public final x f2163T;

    /* renamed from: U, reason: collision with root package name */
    public final x f2164U;

    /* renamed from: V, reason: collision with root package name */
    public final x f2165V;

    /* renamed from: a, reason: collision with root package name */
    public boolean f2166a;

    /* renamed from: b, reason: collision with root package name */
    public final x f2167b = new x(C0201b.f2100d, this);

    /* renamed from: c, reason: collision with root package name */
    public final x f2168c;

    /* renamed from: d, reason: collision with root package name */
    public final x f2169d;

    /* renamed from: e, reason: collision with root package name */
    public final x f2170e;

    /* renamed from: f, reason: collision with root package name */
    public final x f2171f;

    /* renamed from: g, reason: collision with root package name */
    public final x f2172g;

    /* renamed from: h, reason: collision with root package name */
    public final x f2173h;

    /* renamed from: i, reason: collision with root package name */
    public final x f2174i;

    /* renamed from: j, reason: collision with root package name */
    public final x f2175j;

    /* renamed from: k, reason: collision with root package name */
    public final x f2176k;

    /* renamed from: l, reason: collision with root package name */
    public final x f2177l;
    public final x m;
    public final x n;

    /* renamed from: o, reason: collision with root package name */
    public final x f2178o;

    /* renamed from: p, reason: collision with root package name */
    public final x f2179p;

    /* renamed from: q, reason: collision with root package name */
    public final x f2180q;

    /* renamed from: r, reason: collision with root package name */
    public final x f2181r;

    /* renamed from: s, reason: collision with root package name */
    public final x f2182s;

    /* renamed from: t, reason: collision with root package name */
    public final x f2183t;
    public final x u;

    /* renamed from: v, reason: collision with root package name */
    public final x f2184v;

    /* renamed from: w, reason: collision with root package name */
    public final x f2185w;

    /* renamed from: x, reason: collision with root package name */
    public final x f2186x;

    /* renamed from: y, reason: collision with root package name */
    public final x f2187y;

    /* renamed from: z, reason: collision with root package name */
    public final x f2188z;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f2143W = new Rj.x[]{xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "withDefinedIn", "getWithDefinedIn()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "modifiers", "getModifiers()Ljava/util/Set;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "startFromName", "getStartFromName()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "debugMode", "getDebugMode()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "verbose", "getVerbose()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "unitReturnType", "getUnitReturnType()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "withoutReturnType", "getWithoutReturnType()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "enhancedTypes", "getEnhancedTypes()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderDefaultModality", "getRenderDefaultModality()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "receiverAfterName", "getReceiverAfterName()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), xVar.f(new kotlin.jvm.internal.m(xVar.b(z.class), "informativeErrorType", "getInformativeErrorType()Z"))};
    }

    public z() {
        Boolean bool = Boolean.TRUE;
        this.f2168c = new x(bool, this);
        this.f2169d = new x(bool, this);
        this.f2170e = new x(u.f2123b, this);
        Boolean bool2 = Boolean.FALSE;
        this.f2171f = new x(bool2, this);
        this.f2172g = new x(bool2, this);
        this.f2173h = new x(bool2, this);
        this.f2174i = new x(bool2, this);
        this.f2175j = new x(bool2, this);
        this.f2176k = new x(bool, this);
        this.f2177l = new x(bool2, this);
        this.m = new x(bool2, this);
        this.n = new x(bool2, this);
        this.f2178o = new x(bool, this);
        this.f2179p = new x(bool, this);
        this.f2180q = new x(bool2, this);
        this.f2181r = new x(bool2, this);
        this.f2182s = new x(bool2, this);
        this.f2183t = new x(bool2, this);
        this.u = new x(bool2, this);
        this.f2184v = new x(bool2, this);
        this.f2185w = new x(bool2, this);
        this.f2186x = new x(y.f2142c, this);
        this.f2187y = new x(w.f2139c, this);
        this.f2188z = new x(bool, this);
        this.f2144A = new x(C.f2082b, this);
        this.f2145B = new x(n.f2112a, this);
        this.f2146C = new x(H.f2091a, this);
        this.f2147D = new x(D.f2084a, this);
        this.f2148E = new x(bool2, this);
        this.f2149F = new x(bool2, this);
        this.f2150G = new x(E.f2088a, this);
        this.f2151H = new x(bool2, this);
        this.f2152I = new x(bool2, this);
        this.f2153J = new x(kotlin.collections.u.f50854a, this);
        this.f2154K = new x(A.f2079a, this);
        this.f2155L = new x(null, this);
        this.f2156M = new x(EnumC0200a.NO_ARGUMENTS, this);
        this.f2157N = new x(bool2, this);
        this.f2158O = new x(bool, this);
        this.f2159P = new x(bool, this);
        this.f2160Q = new x(bool2, this);
        this.f2161R = new x(bool, this);
        this.f2162S = new x(bool, this);
        this.f2163T = new x(bool2, this);
        this.f2164U = new x(bool2, this);
        this.f2165V = new x(bool, this);
    }

    @Override // Bk.v
    public final void a() {
        this.f2148E.a(this, f2143W[29], Boolean.TRUE);
    }

    @Override // Bk.v
    public final void b() {
        this.f2149F.a(this, f2143W[30], Boolean.TRUE);
    }

    @Override // Bk.v
    public final void c() {
        this.f2184v.a(this, f2143W[20], Boolean.TRUE);
    }

    @Override // Bk.v
    public final void d() {
        this.f2171f.a(this, f2143W[4], Boolean.TRUE);
    }

    @Override // Bk.v
    public final Set e() {
        return (Set) this.f2154K.getValue(this, f2143W[35]);
    }

    @Override // Bk.v
    public final void f() {
        this.f2185w.a(this, f2143W[21], Boolean.TRUE);
    }

    @Override // Bk.v
    public final void g() {
        this.f2173h.a(this, f2143W[6], Boolean.TRUE);
    }

    @Override // Bk.v
    public final void h(Set set) {
        Intrinsics.d(set, "<set-?>");
        this.f2170e.a(this, f2143W[3], set);
    }

    @Override // Bk.v
    public final void i(LinkedHashSet linkedHashSet) {
        this.f2154K.a(this, f2143W[35], linkedHashSet);
    }

    @Override // Bk.v
    public final void j() {
        this.f2168c.a(this, f2143W[1], Boolean.FALSE);
    }

    @Override // Bk.v
    public final void k(D d7) {
        this.f2147D.a(this, f2143W[28], d7);
    }

    @Override // Bk.v
    public final void l() {
        this.f2146C.a(this, f2143W[27], H.f2092b);
    }

    @Override // Bk.v
    public final void m(InterfaceC0202c interfaceC0202c) {
        this.f2167b.a(this, f2143W[0], interfaceC0202c);
    }

    public final boolean n() {
        return ((Boolean) this.f2173h.getValue(this, f2143W[6])).booleanValue();
    }
}
