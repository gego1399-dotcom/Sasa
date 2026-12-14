package q3;

import A.B;
import C2.x;
import E3.g;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.Collections;
import ji.y;
import k3.AbstractC4010a;
import k3.F;
import z2.C5387m;
import z2.E;

/* renamed from: q3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4638a extends y {

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f54270f = {5512, 11025, 22050, 44100};

    /* renamed from: c, reason: collision with root package name */
    public boolean f54271c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f54272d;

    /* renamed from: e, reason: collision with root package name */
    public int f54273e;

    public C4638a(F f6) {
        super(f6);
    }

    public final boolean C(C2.y yVar) {
        F f6 = (F) this.f50144b;
        if (this.f54271c) {
            yVar.N(1);
            return true;
        }
        int z5 = yVar.z();
        int i10 = (z5 >> 4) & 15;
        this.f54273e = i10;
        if (i10 == 2) {
            int i11 = f54270f[(z5 >> 2) & 3];
            C5387m c5387m = new C5387m();
            c5387m.f58926l = E.p("video/x-flv");
            c5387m.m = E.p("audio/mpeg");
            c5387m.f58905E = 1;
            c5387m.f58906F = i11;
            B.A(c5387m, f6);
            this.f54272d = true;
        } else if (i10 == 7 || i10 == 8) {
            String str = i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
            C5387m c5387m2 = new C5387m();
            c5387m2.f58926l = E.p("video/x-flv");
            c5387m2.m = E.p(str);
            c5387m2.f58905E = 1;
            c5387m2.f58906F = JosStatusCodes.RTN_CODE_COMMON_ERROR;
            B.A(c5387m2, f6);
            this.f54272d = true;
        } else if (i10 != 10) {
            throw new C4641d("Audio format not supported: " + this.f54273e);
        }
        this.f54271c = true;
        return true;
    }

    public final boolean D(long j10, C2.y yVar) {
        F f6 = (F) this.f50144b;
        if (this.f54273e == 2) {
            int a2 = yVar.a();
            f6.c(a2, yVar);
            ((F) this.f50144b).d(j10, 1, a2, 0, null);
            return true;
        }
        int z5 = yVar.z();
        if (z5 != 0 || this.f54272d) {
            if (this.f54273e == 10 && z5 != 1) {
                return false;
            }
            int a10 = yVar.a();
            f6.c(a10, yVar);
            ((F) this.f50144b).d(j10, 1, a10, 0, null);
            return true;
        }
        int a11 = yVar.a();
        byte[] bArr = new byte[a11];
        yVar.k(0, a11, bArr);
        g f10 = AbstractC4010a.f(new x(a11, bArr), false);
        C5387m c5387m = new C5387m();
        c5387m.f58926l = E.p("video/x-flv");
        c5387m.m = E.p("audio/mp4a-latm");
        c5387m.f58924j = (String) f10.f3801c;
        c5387m.f58905E = f10.f3800b;
        c5387m.f58906F = f10.f3799a;
        c5387m.f58928p = Collections.singletonList(bArr);
        B.A(c5387m, f6);
        this.f54272d = true;
        return false;
    }
}
