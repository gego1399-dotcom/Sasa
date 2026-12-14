package He;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import wl.AbstractC5155i0;
import wl.y0;

@sl.g
/* loaded from: classes.dex */
public final class J {
    public static final I Companion = new I();

    /* renamed from: d, reason: collision with root package name */
    public static final KSerializer[] f6337d = {null, null, new wl.Q(y0.f57262a, A.f6321a)};

    /* renamed from: a, reason: collision with root package name */
    public final O f6338a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f6339b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f6340c;

    public /* synthetic */ J(int i10, O o3, i0 i0Var, Map map) {
        if (1 != (i10 & 1)) {
            AbstractC5155i0.j(i10, 1, H.f6336a.getDescriptor());
            throw null;
        }
        this.f6338a = o3;
        if ((i10 & 2) == 0) {
            this.f6339b = null;
        } else {
            this.f6339b = i0Var;
        }
        if ((i10 & 4) == 0) {
            this.f6340c = null;
        } else {
            this.f6340c = map;
        }
    }

    public static J a(J j10, O sessionDetails, i0 i0Var, Map map, int i10) {
        if ((i10 & 1) != 0) {
            sessionDetails = j10.f6338a;
        }
        if ((i10 & 2) != 0) {
            i0Var = j10.f6339b;
        }
        if ((i10 & 4) != 0) {
            map = j10.f6340c;
        }
        j10.getClass();
        Intrinsics.d(sessionDetails, "sessionDetails");
        return new J(sessionDetails, i0Var, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return Intrinsics.areEqual(this.f6338a, j10.f6338a) && Intrinsics.areEqual(this.f6339b, j10.f6339b) && Intrinsics.areEqual(this.f6340c, j10.f6340c);
    }

    public final int hashCode() {
        int hashCode = this.f6338a.hashCode() * 31;
        i0 i0Var = this.f6339b;
        int hashCode2 = (hashCode + (i0Var == null ? 0 : Long.hashCode(i0Var.f6467a))) * 31;
        Map map = this.f6340c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.f6338a + ", backgroundTime=" + this.f6339b + ", processDataMap=" + this.f6340c + ')';
    }

    public J(O sessionDetails, i0 i0Var, Map map) {
        Intrinsics.d(sessionDetails, "sessionDetails");
        this.f6338a = sessionDetails;
        this.f6339b = i0Var;
        this.f6340c = map;
    }
}
