package I3;

import K.o;
import L.O;
import Rd.G;
import Rd.x0;
import S0.F;
import V2.C0970b;
import W2.C1033j;
import W2.C1034k;
import androidx.compose.ui.node.LayoutNode;
import com.braze.models.cards.Card;
import com.braze.ui.contentcards.BrazeContentCardUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import f3.C3265f;
import f3.C3266g;
import f3.m;
import f3.p;
import f3.q;
import hd.AbstractC3592y;
import hd.C3590w;
import hd.k0;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7419a;

    public /* synthetic */ d(int i10) {
        this.f7419a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int defaultCardHandling$lambda$0;
        switch (this.f7419a) {
            case 0:
                return Integer.compare(((e) obj2).f7422b, ((e) obj).f7422b);
            case 1:
                return Intrinsics.e(((O) obj2).f9440a, ((O) obj).f9440a);
            case 2:
                return Intrinsics.e(((o) obj).f8724a, ((o) obj2).f8724a);
            case 3:
                M2.b bVar = (M2.b) obj;
                M2.b bVar2 = (M2.b) obj2;
                int compare = Integer.compare(bVar.f10061c, bVar2.f10061c);
                return compare != 0 ? compare : bVar.f10060b.compareTo(bVar2.f10060b);
            case 4:
                return ((G) ((x0) obj)).f13978a.compareTo(((G) ((x0) obj2)).f13978a);
            case 5:
                return Integer.compare(((Q3.d) obj).f12736a.f12739b, ((Q3.d) obj2).f12736a.f12739b);
            case 6:
                return Long.compare(((Q3.c) obj).f12733b, ((Q3.c) obj2).f12733b);
            case 7:
                return ((R2.d) obj).f13259a.compareTo(((R2.d) obj2).f13259a);
            case 8:
                LayoutNode layoutNode = (LayoutNode) obj;
                LayoutNode layoutNode2 = (LayoutNode) obj2;
                F f6 = LayoutNode.f20930Q;
                float f10 = layoutNode.f20939F.f14690p.f14755E;
                float f11 = layoutNode2.f20939F.f14690p.f14755E;
                return f10 == f11 ? Intrinsics.e(layoutNode.w(), layoutNode2.w()) : Float.compare(f10, f11);
            case 9:
                Ta.a aVar = (Ta.a) obj;
                Ta.a o22 = (Ta.a) obj2;
                Intrinsics.c(o22, "o2");
                aVar.getClass();
                Long l10 = aVar.f15721c;
                if (l10 == null) {
                    return -1;
                }
                long longValue = l10.longValue();
                Long l11 = o22.f15721c;
                if (l11 == null) {
                    return 1;
                }
                return Intrinsics.f(l11.longValue(), longValue);
            case 10:
                U3.f fVar = (U3.f) obj;
                U3.f fVar2 = (U3.f) obj2;
                int compare2 = Integer.compare(fVar2.f16032b, fVar.f16032b);
                if (compare2 != 0) {
                    return compare2;
                }
                int compareTo = fVar.f16033c.compareTo(fVar2.f16033c);
                return compareTo != 0 ? compareTo : fVar.f16034d.compareTo(fVar2.f16034d);
            case 11:
                U3.f fVar3 = (U3.f) obj;
                U3.f fVar4 = (U3.f) obj2;
                int compare3 = Integer.compare(fVar4.f16031a, fVar3.f16031a);
                if (compare3 != 0) {
                    return compare3;
                }
                int compareTo2 = fVar4.f16033c.compareTo(fVar3.f16033c);
                return compareTo2 != 0 ? compareTo2 : fVar4.f16034d.compareTo(fVar3.f16034d);
            case 12:
                String name = ((File) obj).getName();
                int i10 = Ud.a.f16212f;
                return name.substring(0, i10).compareTo(((File) obj2).getName().substring(0, i10));
            case 13:
                return Long.compare(((C0970b) obj).f16450c, ((C0970b) obj2).f16450c);
            case 14:
                return C1034k.b(((C1033j) obj).f17367a.f17363c, ((C1033j) obj2).f17367a.f17363c);
            case 15:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                return (((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue()) - (((Number) pair2.getSecond()).intValue() - ((Number) pair2.getFirst()).intValue());
            case 16:
                return ((androidx.media3.common.b) obj2).f21806j - ((androidx.media3.common.b) obj).f21806j;
            case 17:
                return Integer.compare(((C3266g) ((List) obj).get(0)).f44461f, ((C3266g) ((List) obj2).get(0)).f44461f);
            case 18:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i11 = 21;
                int i12 = 22;
                return C3590w.f(p.c((p) Collections.max(list, new d(i11)), (p) Collections.max(list2, new d(i11)))).a(list.size(), list2.size()).b((p) Collections.max(list, new d(i12)), (p) Collections.max(list2, new d(i12)), new d(i12)).e();
            case 19:
                return ((C3265f) Collections.max((List) obj)).compareTo((C3265f) Collections.max((List) obj2));
            case 20:
                return ((m) ((List) obj).get(0)).compareTo((m) ((List) obj2).get(0));
            case 21:
                return p.c((p) obj, (p) obj2);
            case 22:
                p pVar = (p) obj;
                p pVar2 = (p) obj2;
                boolean z5 = pVar.f44500e;
                int i13 = pVar.f44505j;
                k0 a2 = (z5 && pVar.f44503h) ? q.f44516k : q.f44516k.a();
                pVar.f44501f.getClass();
                return AbstractC3592y.f46357a.b(Integer.valueOf(pVar.f44506k), Integer.valueOf(pVar2.f44506k), a2).b(Integer.valueOf(i13), Integer.valueOf(pVar2.f44505j), a2).e();
            case 23:
                return Intrinsics.e(((h0.O) obj).f45753b, ((h0.O) obj2).f45753b);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return com.braze.triggers.utils.b.a((com.braze.triggers.actions.a) obj, (com.braze.triggers.actions.a) obj2);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return Float.compare((((io.sentry.android.core.anr.a) obj).f48307b + 1.0f) * r5.f48311f * r5.f48306a, (((io.sentry.android.core.anr.a) obj2).f48307b + 1.0f) * r6.f48311f * r6.f48306a);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            default:
                defaultCardHandling$lambda$0 = BrazeContentCardUtils.defaultCardHandling$lambda$0((Card) obj, (Card) obj2);
                return defaultCardHandling$lambda$0;
        }
    }
}
