package P;

import A0.InterfaceC0077v;
import d1.C2836g;
import h0.C3474b;
import h0.InterfaceC3500o;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* renamed from: P.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0672p implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11900a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f11901b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1.M f11902c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f11903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11904e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f11905f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11906g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11907h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f11908i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f11909j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CharSequence f11910k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f11911l;

    public /* synthetic */ C0672p(CharSequence charSequence, InterfaceC4837r interfaceC4837r, d1.M m, Function1 function1, int i10, boolean z5, int i11, int i12, Object obj, int i13, int i14, int i15) {
        this.f11900a = i15;
        this.f11910k = charSequence;
        this.f11901b = interfaceC4837r;
        this.f11902c = m;
        this.f11903d = function1;
        this.f11904e = i10;
        this.f11905f = z5;
        this.f11906g = i11;
        this.f11907h = i12;
        this.f11911l = obj;
        this.f11908i = i13;
        this.f11909j = i14;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11900a) {
            case 0:
                ((Integer) obj2).getClass();
                W.c((String) this.f11910k, this.f11901b, this.f11902c, this.f11903d, this.f11904e, this.f11905f, this.f11906g, this.f11907h, (InterfaceC0077v) this.f11911l, (InterfaceC3500o) obj, C3474b.t(this.f11908i | 1), this.f11909j);
                break;
            default:
                ((Integer) obj2).getClass();
                W.a((C2836g) this.f11910k, this.f11901b, this.f11902c, this.f11903d, this.f11904e, this.f11905f, this.f11906g, this.f11907h, (Map) this.f11911l, (InterfaceC3500o) obj, C3474b.t(this.f11908i | 1), this.f11909j);
                break;
        }
        return Unit.INSTANCE;
    }
}
