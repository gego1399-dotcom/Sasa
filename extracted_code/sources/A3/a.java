package A3;

import C2.y;
import Rh.C;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class a extends b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f624a;

    /* renamed from: b, reason: collision with root package name */
    public final long f625b;

    /* renamed from: c, reason: collision with root package name */
    public final long f626c;

    public a(int i10, long j10, long j11) {
        this.f624a = i10;
        switch (i10) {
            case 2:
                this.f625b = j10;
                this.f626c = j11;
                break;
            default:
                this.f625b = j11;
                this.f626c = j10;
                break;
        }
    }

    public static long d(long j10, y yVar) {
        long z5 = yVar.z();
        if ((128 & z5) != 0) {
            return 8589934591L & ((((z5 & 1) << 32) | yVar.B()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // A3.b
    public final String toString() {
        switch (this.f624a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb2.append(this.f625b);
                sb2.append(", identifier= ");
                return C.l(this.f626c, " }", sb2);
            case 1:
                StringBuilder sb3 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
                sb3.append(this.f625b);
                sb3.append(", programSplicePlaybackPositionUs= ");
                return C.l(this.f626c, " }", sb3);
            default:
                StringBuilder sb4 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb4.append(this.f625b);
                sb4.append(", playbackPositionUs= ");
                return C.l(this.f626c, " }", sb4);
        }
    }

    public a(List list, long j10, long j11) {
        this.f624a = 1;
        this.f625b = j10;
        this.f626c = j11;
        Collections.unmodifiableList(list);
    }
}
