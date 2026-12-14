package D;

import A0.C0064h;
import A0.C0070n;
import android.text.Layout;
import com.checkout.components.ui.model.CardScheme;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.C2830a;
import e1.C3168q;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import p0.C4557b;
import vi.C5066c;
import z0.C5365c;

/* renamed from: D.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0246t implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2999a = 2;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3000b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3001c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f3002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3003e;

    public /* synthetic */ C0246t(long j10, float[] fArr, kotlin.jvm.internal.u uVar, kotlin.jvm.internal.t tVar) {
        this.f3000b = j10;
        this.f3001c = fArr;
        this.f3002d = uVar;
        this.f3003e = tVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float[] fArr;
        long j10;
        C2830a c2830a;
        int i10;
        float a2;
        float a10;
        switch (this.f2999a) {
            case 0:
                C5365c c5365c = (C5365c) this.f3001c;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) this.f3002d;
                long j11 = this.f3000b;
                C0070n c0070n = (C0070n) this.f3003e;
                S0.M m = (S0.M) obj;
                m.a();
                float f6 = c5365c.f58660a;
                float f10 = c5365c.f58661b;
                C0.b bVar = m.f14674a;
                ((A.s0) bVar.f2201b.f28677b).L(f6, f10);
                try {
                    C0.d.w(m, (C0064h) objectRef.f50892a, j11, 0L, BitmapDescriptorFactory.HUE_RED, c0070n, 0, 890);
                    ((A.s0) bVar.f2201b.f28677b).L(-f6, -f10);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    ((A.s0) bVar.f2201b.f28677b).L(-f6, -f10);
                    throw th2;
                }
            case 1:
                Map map = (Map) this.f3001c;
                CardScheme cardScheme = (CardScheme) this.f3002d;
                Function1 function1 = (Function1) this.f3003e;
                K.h LazyRow = (K.h) obj;
                Intrinsics.d(LazyRow, "$this$LazyRow");
                List G02 = CollectionsKt.G0(map.entrySet());
                LazyRow.f8679a.b(G02.size(), new C5066c((Function1) null, new I7.d(0, G02), new C4557b(true, 802480018, new I7.e(G02, cardScheme, function1, this.f3000b))));
                return Unit.INSTANCE;
            default:
                float[] fArr2 = (float[]) this.f3001c;
                kotlin.jvm.internal.u uVar = (kotlin.jvm.internal.u) this.f3002d;
                kotlin.jvm.internal.t tVar = (kotlin.jvm.internal.t) this.f3003e;
                d1.p pVar = (d1.p) obj;
                int i11 = pVar.f41700b;
                C2830a c2830a2 = pVar.f41699a;
                int i12 = pVar.f41701c;
                long j12 = this.f3000b;
                int f11 = i11 > d1.L.f(j12) ? pVar.f41700b : d1.L.f(j12);
                if (i12 >= d1.L.e(j12)) {
                    i12 = d1.L.e(j12);
                }
                long b7 = d1.D.b(pVar.d(f11), pVar.d(i12));
                int i13 = uVar.f50900a;
                C3168q c3168q = c2830a2.f41657d;
                int f12 = d1.L.f(b7);
                int e10 = d1.L.e(b7);
                Layout layout = c3168q.f43892f;
                int length = layout.getText().length();
                if (f12 < 0) {
                    j1.a.a("startOffset must be > 0");
                }
                if (f12 >= length) {
                    j1.a.a("startOffset must be less than text length");
                }
                if (e10 <= f12) {
                    j1.a.a("endOffset must be greater than startOffset");
                }
                if (e10 > length) {
                    j1.a.a("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i13 < (e10 - f12) * 4) {
                    j1.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(f12);
                int lineForOffset2 = layout.getLineForOffset(e10 - 1);
                Z0.g gVar = new Z0.g(c3168q);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        fArr = fArr2;
                        int f13 = c3168q.f(lineForOffset);
                        int max = Math.max(f12, lineStart);
                        int min = Math.min(e10, f13);
                        float g8 = c3168q.g(lineForOffset);
                        float e11 = c3168q.e(lineForOffset);
                        j10 = b7;
                        c2830a = c2830a2;
                        boolean z5 = false;
                        boolean z6 = layout.getParagraphDirection(lineForOffset) == 1;
                        while (max < min) {
                            boolean isRtlCharAt = layout.isRtlCharAt(max);
                            if (!z6 || isRtlCharAt) {
                                if (z6 && isRtlCharAt) {
                                    z5 = false;
                                    float a11 = gVar.a(max, false, false, false);
                                    i10 = min;
                                    a2 = gVar.a(max + 1, true, true, false);
                                    a10 = a11;
                                } else {
                                    i10 = min;
                                    z5 = false;
                                    if (z6 || !isRtlCharAt) {
                                        a2 = gVar.a(max, false, false, false);
                                        a10 = gVar.a(max + 1, true, true, false);
                                    } else {
                                        a10 = gVar.a(max, false, false, true);
                                        a2 = gVar.a(max + 1, true, true, true);
                                    }
                                }
                                fArr[i13] = a2;
                                fArr[i13 + 1] = g8;
                                fArr[i13 + 2] = a10;
                                fArr[i13 + 3] = e11;
                                i13 += 4;
                                max++;
                                min = i10;
                            } else {
                                a2 = gVar.a(max, z5, z5, true);
                                i10 = min;
                                a10 = gVar.a(max + 1, true, true, true);
                            }
                            z5 = false;
                            fArr[i13] = a2;
                            fArr[i13 + 1] = g8;
                            fArr[i13 + 2] = a10;
                            fArr[i13 + 3] = e11;
                            i13 += 4;
                            max++;
                            min = i10;
                        }
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            c2830a2 = c2830a;
                            fArr2 = fArr;
                            b7 = j10;
                        }
                    }
                } else {
                    fArr = fArr2;
                    j10 = b7;
                    c2830a = c2830a2;
                }
                int d7 = (d1.L.d(j10) * 4) + uVar.f50900a;
                for (int i14 = uVar.f50900a; i14 < d7; i14 += 4) {
                    int i15 = i14 + 1;
                    float f14 = fArr[i15];
                    float f15 = tVar.f50899a;
                    fArr[i15] = f14 + f15;
                    int i16 = i14 + 3;
                    fArr[i16] = fArr[i16] + f15;
                }
                uVar.f50900a = d7;
                tVar.f50899a = c2830a.b() + tVar.f50899a;
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C0246t(Map map, CardScheme cardScheme, Function1 function1, long j10) {
        this.f3001c = map;
        this.f3002d = cardScheme;
        this.f3003e = function1;
        this.f3000b = j10;
    }

    public /* synthetic */ C0246t(C5365c c5365c, Ref.ObjectRef objectRef, long j10, C0070n c0070n) {
        this.f3001c = c5365c;
        this.f3002d = objectRef;
        this.f3000b = j10;
        this.f3003e = c0070n;
    }
}
