package R2;

import androidx.media3.common.DrmInitData;
import hd.F;
import hd.J;
import hd.l0;
import java.util.List;

/* loaded from: classes3.dex */
public final class i extends j {

    /* renamed from: l, reason: collision with root package name */
    public final String f13303l;
    public final J m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(long j10, long j11, String str, String str2, String str3) {
        this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j10, j11, false, l0.f46302e);
        F f6 = J.f46228b;
    }

    public i(String str, i iVar, String str2, long j10, int i10, long j11, DrmInitData drmInitData, String str3, String str4, long j12, long j13, boolean z5, List list) {
        super(str, iVar, j10, i10, j11, drmInitData, str3, str4, j12, j13, z5);
        this.f13303l = str2;
        this.m = J.D(list);
    }
}
