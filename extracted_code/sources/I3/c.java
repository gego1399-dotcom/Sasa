package I3;

import C2.AbstractC0209b;
import C2.y;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class c extends j {

    /* renamed from: i, reason: collision with root package name */
    public final int f7405i;

    /* renamed from: j, reason: collision with root package name */
    public final int f7406j;

    /* renamed from: k, reason: collision with root package name */
    public final int f7407k;

    /* renamed from: o, reason: collision with root package name */
    public List f7409o;

    /* renamed from: p, reason: collision with root package name */
    public List f7410p;

    /* renamed from: q, reason: collision with root package name */
    public int f7411q;

    /* renamed from: r, reason: collision with root package name */
    public int f7412r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f7413s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7414t;
    public byte u;

    /* renamed from: v, reason: collision with root package name */
    public byte f7415v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f7417x;

    /* renamed from: y, reason: collision with root package name */
    public long f7418y;

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f7403z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: A, reason: collision with root package name */
    public static final int[] f7396A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f7397B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f7398C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, LocationRequest.PRIORITY_LOW_POWER, LocationRequest.PRIORITY_NO_POWER, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f7399D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f7400E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* renamed from: F, reason: collision with root package name */
    public static final int[] f7401F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, ModuleDescriptor.MODULE_VERSION, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: G, reason: collision with root package name */
    public static final boolean[] f7402G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: h, reason: collision with root package name */
    public final y f7404h = new y();
    public final ArrayList m = new ArrayList();
    public b n = new b(0, 4);

    /* renamed from: w, reason: collision with root package name */
    public int f7416w = 0;

    /* renamed from: l, reason: collision with root package name */
    public final long f7408l = 16000000;

    public c(String str, int i10) {
        this.f7405i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f7407k = 0;
            this.f7406j = 0;
        } else if (i10 == 2) {
            this.f7407k = 1;
            this.f7406j = 0;
        } else if (i10 == 3) {
            this.f7407k = 0;
            this.f7406j = 1;
        } else if (i10 != 4) {
            AbstractC0209b.g("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f7407k = 0;
            this.f7406j = 0;
        } else {
            this.f7407k = 1;
            this.f7406j = 1;
        }
        l(0);
        k();
        this.f7417x = true;
        this.f7418y = -9223372036854775807L;
    }

    @Override // I3.j
    public final k f() {
        List list = this.f7409o;
        this.f7410p = list;
        list.getClass();
        return new k(list);
    }

    @Override // I3.j, H2.c
    public final void flush() {
        super.flush();
        this.f7409o = null;
        this.f7410p = null;
        l(0);
        this.f7412r = 4;
        this.n.f7395h = 4;
        k();
        this.f7413s = false;
        this.f7414t = false;
        this.u = (byte) 0;
        this.f7415v = (byte) 0;
        this.f7416w = 0;
        this.f7417x = true;
        this.f7418y = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085 A[SYNTHETIC] */
    @Override // I3.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(I3.i r15) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I3.c.g(I3.i):void");
    }

    @Override // I3.j, H2.c
    /* renamed from: h */
    public final H3.d b() {
        H3.d dVar;
        H3.d b7 = super.b();
        if (b7 != null) {
            return b7;
        }
        long j10 = this.f7408l;
        if (j10 == -9223372036854775807L) {
            return null;
        }
        long j11 = this.f7418y;
        if (j11 == -9223372036854775807L || this.f7468e - j11 < j10 || (dVar = (H3.d) this.f7465b.pollFirst()) == null) {
            return null;
        }
        this.f7409o = Collections.EMPTY_LIST;
        this.f7418y = -9223372036854775807L;
        k f6 = f();
        long j12 = this.f7468e;
        dVar.f6109b = j12;
        dVar.f6132d = f6;
        dVar.f6133e = j12;
        return dVar;
    }

    @Override // I3.j
    public final boolean i() {
        return this.f7409o != this.f7410p;
    }

    public final ArrayList j() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i10 = 2;
        for (int i11 = 0; i11 < size; i11++) {
            B2.b c2 = ((b) arrayList.get(i11)).c(LinearLayoutManager.INVALID_OFFSET);
            arrayList2.add(c2);
            if (c2 != null) {
                i10 = Math.min(i10, c2.f1452i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            B2.b bVar = (B2.b) arrayList2.get(i12);
            if (bVar != null) {
                if (bVar.f1452i != i10) {
                    bVar = ((b) arrayList.get(i12)).c(i10);
                    bVar.getClass();
                }
                arrayList3.add(bVar);
            }
        }
        return arrayList3;
    }

    public final void k() {
        b bVar = this.n;
        bVar.f7394g = this.f7411q;
        bVar.f7388a.clear();
        bVar.f7389b.clear();
        bVar.f7390c.setLength(0);
        bVar.f7391d = 15;
        bVar.f7392e = 0;
        bVar.f7393f = 0;
        ArrayList arrayList = this.m;
        arrayList.clear();
        arrayList.add(this.n);
    }

    public final void l(int i10) {
        int i11 = this.f7411q;
        if (i11 == i10) {
            return;
        }
        this.f7411q = i10;
        if (i10 != 3) {
            k();
            if (i11 == 3 || i10 == 1 || i10 == 0) {
                this.f7409o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i12 >= arrayList.size()) {
                return;
            }
            ((b) arrayList.get(i12)).f7394g = i10;
            i12++;
        }
    }

    @Override // I3.j, H2.c
    public final void release() {
    }
}
