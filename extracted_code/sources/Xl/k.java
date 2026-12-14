package xl;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f57802a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f57803b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f57804c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f57805d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f57806e;

    /* renamed from: f, reason: collision with root package name */
    public final String f57807f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f57808g;

    /* renamed from: h, reason: collision with root package name */
    public final String f57809h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f57810i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f57811j;

    /* renamed from: k, reason: collision with root package name */
    public final EnumC5233a f57812k;

    public k(boolean z5, boolean z6, boolean z10, boolean z11, boolean z12, String prettyPrintIndent, boolean z13, String classDiscriminator, boolean z14, boolean z15, EnumC5233a classDiscriminatorMode) {
        Intrinsics.d(prettyPrintIndent, "prettyPrintIndent");
        Intrinsics.d(classDiscriminator, "classDiscriminator");
        Intrinsics.d(classDiscriminatorMode, "classDiscriminatorMode");
        this.f57802a = z5;
        this.f57803b = z6;
        this.f57804c = z10;
        this.f57805d = z11;
        this.f57806e = z12;
        this.f57807f = prettyPrintIndent;
        this.f57808g = z13;
        this.f57809h = classDiscriminator;
        this.f57810i = z14;
        this.f57811j = z15;
        this.f57812k = classDiscriminatorMode;
    }

    public final String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f57802a + ", ignoreUnknownKeys=" + this.f57803b + ", isLenient=" + this.f57804c + ", allowStructuredMapKeys=" + this.f57805d + ", prettyPrint=false, explicitNulls=" + this.f57806e + ", prettyPrintIndent='" + this.f57807f + "', coerceInputValues=" + this.f57808g + ", useArrayPolymorphism=false, classDiscriminator='" + this.f57809h + "', allowSpecialFloatingPointValues=" + this.f57810i + ", useAlternativeNames=" + this.f57811j + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + this.f57812k + ')';
    }
}
