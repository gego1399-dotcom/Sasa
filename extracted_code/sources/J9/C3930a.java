package j9;

import c9.d;
import d1.C2836g;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import o1.C4475l;
import t0.InterfaceC4837r;

/* renamed from: j9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3930a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49950a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f49951b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f49952c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f49953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f49954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4475l f49955f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f49956g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f49957h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CharSequence f49958i;

    public /* synthetic */ C3930a(InterfaceC4837r interfaceC4837r, long j10, d dVar, CharSequence charSequence, int i10, C4475l c4475l, int i11, int i12, int i13) {
        this.f49950a = i13;
        this.f49951b = interfaceC4837r;
        this.f49952c = j10;
        this.f49953d = dVar;
        this.f49958i = charSequence;
        this.f49954e = i10;
        this.f49955f = c4475l;
        this.f49956g = i11;
        this.f49957h = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f49950a) {
            case 0:
                ((Integer) obj2).getClass();
                com.bumptech.glide.d.d(this.f49951b, this.f49952c, this.f49953d, (String) this.f49958i, this.f49954e, this.f49955f, (InterfaceC3500o) obj, C3474b.t(this.f49956g | 1), this.f49957h);
                break;
            default:
                ((Integer) obj2).getClass();
                com.bumptech.glide.d.c(this.f49951b, this.f49952c, this.f49953d, (C2836g) this.f49958i, this.f49954e, this.f49955f, (InterfaceC3500o) obj, C3474b.t(this.f49956g | 1), this.f49957h);
                break;
        }
        return Unit.INSTANCE;
    }
}
