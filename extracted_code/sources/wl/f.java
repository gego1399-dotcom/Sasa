package Wl;

import Vl.A;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final A f18113a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f18114b;

    /* renamed from: c, reason: collision with root package name */
    public final String f18115c;

    /* renamed from: d, reason: collision with root package name */
    public final long f18116d;

    /* renamed from: e, reason: collision with root package name */
    public final long f18117e;

    /* renamed from: f, reason: collision with root package name */
    public final long f18118f;

    /* renamed from: g, reason: collision with root package name */
    public final int f18119g;

    /* renamed from: h, reason: collision with root package name */
    public final long f18120h;

    /* renamed from: i, reason: collision with root package name */
    public final int f18121i;

    /* renamed from: j, reason: collision with root package name */
    public final int f18122j;

    /* renamed from: k, reason: collision with root package name */
    public final Long f18123k;

    /* renamed from: l, reason: collision with root package name */
    public final Long f18124l;
    public final Long m;
    public final Integer n;

    /* renamed from: o, reason: collision with root package name */
    public final Integer f18125o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f18126p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f18127q;

    public f(A canonicalPath, boolean z5, String comment, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3) {
        Intrinsics.d(canonicalPath, "canonicalPath");
        Intrinsics.d(comment, "comment");
        this.f18113a = canonicalPath;
        this.f18114b = z5;
        this.f18115c = comment;
        this.f18116d = j10;
        this.f18117e = j11;
        this.f18118f = j12;
        this.f18119g = i10;
        this.f18120h = j13;
        this.f18121i = i11;
        this.f18122j = i12;
        this.f18123k = l10;
        this.f18124l = l11;
        this.m = l12;
        this.n = num;
        this.f18125o = num2;
        this.f18126p = num3;
        this.f18127q = new ArrayList();
    }

    public /* synthetic */ f(A a2, boolean z5, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, int i13) {
        this(a2, z5, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? -1L : j10, (i13 & 16) != 0 ? -1L : j11, (i13 & 32) != 0 ? -1L : j12, (i13 & 64) != 0 ? -1 : i10, (i13 & 128) != 0 ? -1L : j13, (i13 & 256) != 0 ? -1 : i11, (i13 & 512) != 0 ? -1 : i12, (i13 & 1024) != 0 ? null : l10, (i13 & 2048) != 0 ? null : l11, (i13 & 4096) != 0 ? null : l12, null, null, null);
    }
}
