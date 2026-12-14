package q8;

import A0.C0070n;
import A0.C0076u;
import Gl.I;
import Gl.L;
import Ig.r;
import J9.k;
import Ol.d;
import Vl.InterfaceC1021l;
import com.checkout.components.card.operations.network.model.ErrorResponse;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import fk.C3318b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import ug.C4925A;
import ug.C4950w;
import xl.AbstractC5236d;
import yk.f;
import zk.C5431b;

/* renamed from: q8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4648a {
    public static final void a(int i10, String str, C0076u c0076u, InterfaceC3500o interfaceC3500o, int i11) {
        int i12;
        String str2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-190780255);
        if ((i11 & 6) == 0) {
            i12 = (c3507s.d(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c3507s.f(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c3507s.f(c0076u) ? 256 : 128;
        }
        if (c3507s.N(i12 & 1, (i12 & 147) != 146)) {
            str2 = str;
            K0.c.c(d.G(i10, c3507s, i12 & 14), str2, null, null, null, BitmapDescriptorFactory.HUE_RED, c0076u != null ? new C0070n(c0076u.f328a, 5) : null, c3507s, i12 & 112, 60);
        } else {
            str2 = str;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new k(i10, str2, c0076u, i11);
        }
    }

    public static final x7.c b(I i10, r rVar) {
        Object m66constructorimpl;
        InterfaceC1021l c2;
        try {
            Result.Companion companion = Result.INSTANCE;
            L l10 = i10.f5858g;
            m66constructorimpl = Result.m66constructorimpl((l10 == null || (c2 = l10.c()) == null) ? null : (ErrorResponse) rVar.fromJson(c2));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        return new x7.c((ErrorResponse) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl), i10.f5855d);
    }

    public static final fk.c c(C3318b c3318b, C5431b classId, f jvmMetadataVersion) {
        Intrinsics.d(c3318b, "<this>");
        Intrinsics.d(classId, "classId");
        Intrinsics.d(jvmMetadataVersion, "jvmMetadataVersion");
        C4479d a2 = c3318b.a(classId, jvmMetadataVersion);
        if (a2 != null) {
            return (fk.c) a2.f53358b;
        }
        return null;
    }

    public static C4925A d(List list) {
        return new C4925A((C4950w) list.get(0));
    }

    public static final Oa.b e(AbstractC5236d abstractC5236d) {
        Intrinsics.d(abstractC5236d, "<this>");
        return abstractC5236d.f57788c;
    }
}
