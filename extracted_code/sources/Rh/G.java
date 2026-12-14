package Rh;

import B.V0;
import java.util.Locale;

/* loaded from: classes4.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14470a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14471b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14472c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14473d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14474e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14475f;

    /* renamed from: g, reason: collision with root package name */
    public final H f14476g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f14477h;

    /* renamed from: i, reason: collision with root package name */
    public final String f14478i;

    /* renamed from: j, reason: collision with root package name */
    public final V0 f14479j;

    /* renamed from: k, reason: collision with root package name */
    public final String[] f14480k;

    /* renamed from: l, reason: collision with root package name */
    public final G[] f14481l;
    public final Locale[] m;

    public G(boolean z5, boolean z6, boolean z10, boolean z11, boolean z12, int i10, H h6, Integer num, String str, V0 v02, String[] strArr, G[] gArr, Locale[] localeArr) {
        this.f14470a = z5;
        this.f14471b = z6;
        this.f14472c = z10;
        this.f14473d = z11;
        this.f14474e = z12;
        this.f14475f = i10;
        this.f14476g = h6;
        this.f14477h = num;
        this.f14478i = str;
        this.f14479j = v02;
        this.f14480k = strArr;
        this.f14481l = gArr;
        this.m = localeArr;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v1 Rh.G, still in use, count: 2, list:
          (r8v1 Rh.G) from 0x0220: PHI (r8v2 Rh.G) = (r8v1 Rh.G), (r8v4 Rh.G) binds: [B:68:0x0213, B:77:0x049b] A[DONT_GENERATE, DONT_INLINE]
          (r8v1 Rh.G) from 0x01ea: MOVE (r29v3 Rh.G) = (r8v1 Rh.G)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static Rh.G a(org.json.JSONObject r36) {
        /*
            Method dump skipped, instructions count: 1648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Rh.G.a(org.json.JSONObject):Rh.G");
    }
}
